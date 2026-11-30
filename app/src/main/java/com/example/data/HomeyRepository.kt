package com.example.data

import com.example.data.local.EventRsvpEntity
import com.example.data.local.HomeyDao
import com.example.data.local.PeerChatMessageEntity
import com.example.data.local.ResourceVoteEntity
import com.example.data.local.UserEventEntity
import com.example.data.local.UserHomeyEntity
import com.example.data.local.UserResourceEntity
import com.example.model.AppLanguage
import com.example.model.CityId
import com.example.model.CommunityEvent
import com.example.model.HomeyProfile
import com.example.model.PeerChatMessage
import com.example.model.ResourceCategory
import com.example.model.ResourceSpot
import com.example.model.VoteType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class HomeyRepository(private val dao: HomeyDao) {

  val allResourcesByCity: Flow<Map<CityId, List<ResourceSpot>>> =
    combine(dao.observeUserResources(), dao.observeVotes()) { userEntities, voteEntities ->
      val voteMap = voteEntities.associate { it.resourceId to VoteType.fromInt(it.voteValue) }
      val userSpots =
        userEntities.map { e ->
          ResourceSpot(
            id = e.id,
            cityId = CityId.fromCode(e.cityCode),
            name = e.name,
            categories = listOf(ResourceCategory.fromKey(e.categoryKey)),
            address = e.address,
            phone = e.phone,
            hoursAndInfo = e.hoursAndInfo,
            tags = listOf("Community Added"),
            baseUpvotes = 1,
            baseDownvotes = 0,
            userVote = voteMap[e.id] ?: VoteType.NONE,
            isUserAdded = true,
          )
        }
      val seededWithVotes =
        SeedData.resources.map { spot ->
          spot.copy(userVote = voteMap[spot.id] ?: VoteType.NONE)
        }
      (userSpots + seededWithVotes).groupBy { it.cityId }
    }

  val allHomeysByCity: Flow<Map<CityId, List<HomeyProfile>>> =
    dao.observeUserHomeys().map { userEntities ->
      val userHomeys =
        userEntities.map { e ->
          val initials =
            e.name
              .trim()
              .split(" ")
              .filter { it.isNotBlank() }
              .take(2)
              .joinToString("") { it.first().uppercaseChar().toString() }
              .ifEmpty { "HM" }
          HomeyProfile(
            id = e.id,
            cityId = CityId.fromCode(e.cityCode),
            name = e.name,
            colorHex = 0xFFEA580C,
            initials = initials,
            badge = "Peer Mentor (Demo)",
            neighborhood = e.neighborhood,
            skills = e.skillsCsv.split(",").map { it.trim() }.filter { it.isNotEmpty() },
            quote = e.quote,
            replies = listOf("Thanks for reaching out! Happy to share what helped me."),
            isUserAdded = true,
          )
        }
      (userHomeys + SeedData.homeys).groupBy { it.cityId }
    }

  val allEventsByCity: Flow<Map<CityId, List<CommunityEvent>>> =
    combine(dao.observeUserEvents(), dao.observeEventRsvps()) { userEvents, rsvps ->
      val rsvpMap = rsvps.associate { it.eventId to it.isGoing }
      val userMapped =
        userEvents.map { e ->
          CommunityEvent(
            id = e.id,
            cityId = CityId.fromCode(e.cityCode),
            title = e.title,
            whenAndWhere = e.whenAndWhere,
            details = e.details,
            baseGoing = 1,
            isGoing = rsvpMap[e.id] ?: false,
            isUserAdded = true,
          )
        }
      val seededWithRsvp =
        SeedData.communityEvents.map { ev ->
          ev.copy(isGoing = rsvpMap[ev.id] ?: false)
        }
      (userMapped + seededWithRsvp).groupBy { it.cityId }
    }

  fun observeChatForHomey(homeyId: String): Flow<List<PeerChatMessage>> =
    dao.observeChatForHomey(homeyId).map { list ->
      list.map { e ->
        PeerChatMessage(
          id = e.id,
          homeyId = e.homeyId,
          isFromUser = e.isFromUser,
          text = e.text,
          timestampMs = e.timestampMs,
        )
      }
    }

  suspend fun voteResource(resourceId: String, currentVote: VoteType, targetVote: VoteType) {
    val next = if (currentVote == targetVote) VoteType.NONE else targetVote
    dao.upsertVote(ResourceVoteEntity(resourceId = resourceId, voteValue = next.value))
  }

  suspend fun toggleEventRsvp(eventId: String, currentlyGoing: Boolean) {
    dao.upsertEventRsvp(EventRsvpEntity(eventId = eventId, isGoing = !currentlyGoing))
  }

  suspend fun addResource(
    cityId: CityId,
    name: String,
    category: ResourceCategory,
    address: String,
    hoursAndInfo: String,
    phone: String,
  ) {
    dao.insertUserResource(
      UserResourceEntity(
        id = "u_res_${System.currentTimeMillis()}",
        cityCode = cityId.code,
        name = name.trim(),
        categoryKey = category.key,
        address = address.trim(),
        hoursAndInfo = hoursAndInfo.trim(),
        phone = phone.trim(),
      )
    )
  }

  suspend fun addHomey(
    cityId: CityId,
    name: String,
    skillsCsv: String,
    quote: String,
    lang: AppLanguage,
  ) {
    dao.insertUserHomey(
      UserHomeyEntity(
        id = "u_hom_${System.currentTimeMillis()}",
        cityCode = cityId.code,
        name = name.trim(),
        skillsCsv = skillsCsv.trim(),
        quote = quote.trim(),
        neighborhood = cityId.displayLabel(lang),
      )
    )
  }

  suspend fun addEvent(cityId: CityId, title: String, whenAndWhere: String, details: String) {
    dao.insertUserEvent(
      UserEventEntity(
        id = "u_evt_${System.currentTimeMillis()}",
        cityCode = cityId.code,
        title = title.trim(),
        whenAndWhere = whenAndWhere.trim(),
        details = details.trim(),
      )
    )
  }

  suspend fun ensureChatGreeting(homey: HomeyProfile, lang: AppLanguage) {
    if (dao.countMessagesForHomey(homey.id) == 0) {
      val firstName = homey.name.substringBefore(" ")
      val cityName = homey.cityId.displayLabel(lang)
      val greet =
        if (lang == AppLanguage.ES) {
          "¡Hola! Soy $firstName. También pasé por la falta de vivienda en $cityName. ¿Cómo te ayudo hoy?"
        } else {
          "Hey! I'm $firstName. I've been through homelessness in $cityName too. How can I help today?"
        }
      dao.insertChatMessage(
        PeerChatMessageEntity(homeyId = homey.id, isFromUser = false, text = greet)
      )
    }
  }

  suspend fun sendPeerMessage(homey: HomeyProfile, text: String) {
    dao.insertChatMessage(
      PeerChatMessageEntity(
        homeyId = homey.id,
        isFromUser = true,
        text = text.trim(),
      )
    )
    val replies = homey.replies
    if (replies.isNotEmpty()) {
      val botCount = dao.countBotMessagesForHomey(homey.id)
      val replyText = replies[botCount % replies.size]
      dao.insertChatMessage(
        PeerChatMessageEntity(
          homeyId = homey.id,
          isFromUser = false,
          text = replyText,
          timestampMs = System.currentTimeMillis() + 10L,
        )
      )
    }
  }
}
