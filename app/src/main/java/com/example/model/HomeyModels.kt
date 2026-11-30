package com.example.model

enum class CityId(
  val code: String,
  val labelEn: String,
  val labelEs: String,
  val dropdownLabel: String,
) {
  SF("sf", "San Francisco", "San Francisco", "San Francisco, CA"),
  LA("la", "Los Angeles", "Los Angeles", "Los Angeles, CA"),
  LV("lv", "Las Vegas", "Las Vegas", "Las Vegas, NV"),
  SEA("sea", "Seattle", "Seattle", "Seattle, WA"),
  DEN("den", "Denver", "Denver", "Denver, CO"),
  CHI("chi", "Chicago", "Chicago", "Chicago, IL"),
  HOU("hou", "Houston", "Houston", "Houston, TX"),
  ATL("atl", "Atlanta", "Atlanta", "Atlanta, GA"),
  MIA("mia", "Miami", "Miami", "Miami, FL"),
  NYC("nyc", "New York City", "Nueva York", "New York City, NY");

  fun displayLabel(lang: AppLanguage): String = if (lang == AppLanguage.ES) labelEs else labelEn

  companion object {
    fun fromCode(code: String?): CityId = entries.firstOrNull { it.code == code } ?: SF
  }
}

enum class ResourceCategory(val key: String) {
  ALL("all"),
  FOOD("Food"),
  SHELTER("Shelter"),
  TRANS_LGBTQ("TransLGBTQ"),
  HYGIENE("Hygiene"),
  PAPERWORK("Paperwork"),
  PETS("Pets"),
  WOMEN_YOUTH("WomenYouth");

  companion object {
    fun fromKey(key: String): ResourceCategory = entries.firstOrNull { it.key == key } ?: ALL
  }
}

enum class AppLanguage(val code: String) {
  EN("en"),
  ES("es");

  companion object {
    fun fromCode(code: String?): AppLanguage = entries.firstOrNull { it.code == code } ?: EN
  }
}

enum class AppTab {
  RESOURCES,
  ASK_AI,
  HOMEYS,
  COMMUNITY,
  LIFELINES,
}

enum class AmbientVibe(val key: String) {
  HORIZON("horizon"),
  PEACE("peace"),
  SUNRISE("sunrise");

  companion object {
    fun fromKey(key: String?): AmbientVibe = entries.firstOrNull { it.key == key } ?: HORIZON
  }
}

enum class VoteType(val value: Int) {
  NONE(0),
  UP(1),
  DOWN(-1);

  companion object {
    fun fromInt(v: Int): VoteType = entries.firstOrNull { it.value == v } ?: NONE
  }
}

data class ResourceSpot(
  val id: String,
  val cityId: CityId,
  val name: String,
  val categories: List<ResourceCategory>,
  val address: String,
  val phone: String,
  val hoursAndInfo: String,
  val tags: List<String>,
  val baseUpvotes: Int,
  val baseDownvotes: Int,
  val userVote: VoteType = VoteType.NONE,
  val isUserAdded: Boolean = false,
) {
  val upvotes: Int
    get() = baseUpvotes + if (userVote == VoteType.UP) 1 else 0

  val downvotes: Int
    get() = baseDownvotes + if (userVote == VoteType.DOWN) 1 else 0
}

data class HomeyProfile(
  val id: String,
  val cityId: CityId,
  val name: String,
  val colorHex: Long,
  val initials: String,
  val badge: String,
  val neighborhood: String,
  val skills: List<String>,
  val quote: String,
  val replies: List<String>,
  val isUserAdded: Boolean = false,
)

data class CommunityEvent(
  val id: String,
  val cityId: CityId,
  val title: String,
  val whenAndWhere: String,
  val details: String,
  val baseGoing: Int,
  val isGoing: Boolean = false,
  val isUserAdded: Boolean = false,
) {
  val goingCount: Int
    get() = baseGoing + if (isGoing) 1 else 0
}

data class LocalLifeline(
  val name: String,
  val phone: String,
  val description: String,
)

data class CityMetadata(
  val cityId: CityId,
  val sosPromptEn: String,
  val sosPromptEs: String,
  val sosNumber: String,
  val sosActionEn: String,
  val sosActionEs: String,
  val localLifelines: List<LocalLifeline>,
)

data class UpliftQuote(
  val textEn: String,
  val authorEn: String,
  val textEs: String,
  val authorEs: String,
)

data class PeerChatMessage(
  val id: Long = 0,
  val homeyId: String,
  val isFromUser: Boolean,
  val text: String,
  val timestampMs: Long = System.currentTimeMillis(),
)

data class AiActionButton(
  val label: String,
  val phone: String? = null,
  val isCrisis: Boolean = false,
  val navigateTab: AppTab? = null,
)

data class AiMessage(
  val id: String,
  val isFromUser: Boolean,
  val text: String,
  val matchedResources: List<ResourceSpot> = emptyList(),
  val actionButtons: List<AiActionButton> = emptyList(),
)

data class AiQuickPrompt(
  val chipLabel: String,
  val queryText: String,
)
