package com.example.data

import com.example.model.AiActionButton
import com.example.model.AiMessage
import com.example.model.AppLanguage
import com.example.model.AppTab
import com.example.model.CityId
import com.example.model.ResourceCategory
import com.example.model.ResourceSpot

object OfflineAiGuide {

  private val cityAliases: List<Pair<CityId, Regex>> =
    listOf(
      CityId.SF to Regex("\\b(sf|san francisco|bay area|tenderloin)\\b", RegexOption.IGNORE_CASE),
      CityId.LA to Regex("\\b(la|los angeles|skid row|hollywood)\\b", RegexOption.IGNORE_CASE),
      CityId.LV to Regex("\\b(lv|las vegas|vegas)\\b", RegexOption.IGNORE_CASE),
      CityId.SEA to Regex("\\b(seattle|king county)\\b", RegexOption.IGNORE_CASE),
      CityId.DEN to Regex("\\b(denver|colorado)\\b", RegexOption.IGNORE_CASE),
      CityId.CHI to Regex("\\b(chicago|chi)\\b", RegexOption.IGNORE_CASE),
      CityId.HOU to Regex("\\b(houston|htx)\\b", RegexOption.IGNORE_CASE),
      CityId.ATL to Regex("\\b(atlanta|atl)\\b", RegexOption.IGNORE_CASE),
      CityId.MIA to Regex("\\b(miami|miami beach|overtown)\\b", RegexOption.IGNORE_CASE),
      CityId.NYC to
        Regex("\\b(nyc|new york|nueva york|manhattan|harlem|brooklyn)\\b", RegexOption.IGNORE_CASE),
    )

  private val intents: List<Pair<ResourceCategory, Regex>> =
    listOf(
      ResourceCategory.FOOD to
        Regex(
          "\\b(food|hungry|eat|meal|breakfast|lunch|dinner|pantry|comida|hambre|comer|desayuno|almuerzo|cena)\\b",
          RegexOption.IGNORE_CASE,
        ),
      ResourceCategory.SHELTER to
        Regex(
          "\\b(shelter|bed|sleep|tonight|cold|heat|cooling|warming|housing|refugio|cama|dormir|noche|fr[ií]o|calor)\\b",
          RegexOption.IGNORE_CASE,
        ),
      ResourceCategory.TRANS_LGBTQ to
        Regex(
          "\\b(trans|lgbt|lgbtq|queer|nonbinary|gay|hrt|gender|tgijp|transthrive|g[eé]nero|no binario)\\b",
          RegexOption.IGNORE_CASE,
        ),
      ResourceCategory.HYGIENE to
        Regex(
          "\\b(shower|bath|laundry|wash|clothes|clean|sock|charge|phone|wifi|ducha|ba[nñ]o|ropa|lavar|cargar|tel[eé]fono)\\b",
          RegexOption.IGNORE_CASE,
        ),
      ResourceCategory.PAPERWORK to
        Regex(
          "\\b(id|dmv|birth certificate|benefits|snap|ebt|mail|legal|identificaci[oó]n|beneficios|correo)\\b",
          RegexOption.IGNORE_CASE,
        ),
      ResourceCategory.PETS to
        Regex("\\b(pet|dog|cat|animal|mascota|perro|gato)\\b", RegexOption.IGNORE_CASE),
      ResourceCategory.WOMEN_YOUTH to
        Regex(
          "\\b(woman|women|mom|family|kids|pregnant|youth|teen|young|mujer|mujeres|familia|ni[nñ]os|j[oó]venes|joven)\\b",
          RegexOption.IGNORE_CASE,
        ),
    )

  private val spanishDetectRegex =
    Regex(
      "\\b(hola|tengo|necesito|ayuda|comida|hambre|refugio|ducha|mascota|perro|d[oó]nde|c[oó]mo|abrumad)\\b",
      RegexOption.IGNORE_CASE,
    )

  private val crisisRegex =
    Regex(
      "\\b(suicide|kill myself|end it|die|hurt myself|hopeless|unsafe|abuse|domestic|suicidio|matarme|morir|sin esperanza|peligro|abuso)\\b",
      RegexOption.IGNORE_CASE,
    )

  private val transRegex =
    Regex("\\b(trans|lgbt|queer|g[eé]nero)\\b", RegexOption.IGNORE_CASE)

  private val peerRegex =
    Regex(
      "\\b(lonely|talk|friend|overwhelmed|sad|homey|peer|advice|hablar|amigo|sol[oa]|abrumad|consejo)\\b",
      RegexOption.IGNORE_CASE,
    )

  data class AiEvaluation(
    val detectedCity: CityId,
    val replyMessage: AiMessage,
  )

  fun greetingMessage(city: CityId, lang: AppLanguage): AiMessage {
    val cityLabel = city.displayLabel(lang)
    val text =
      if (lang == AppLanguage.ES) {
        "¡Hola! Soy Homey IA. Funciono sin gastar datos en $cityLabel.\n\nCuéntame qué necesitas (comida, refugio, ducha, ID, mascotas, apoyo trans) o toca un botón abajo."
      } else {
        "Hey! I'm Homey AI. I work privately offline for $cityLabel.\n\nTell me what you need (food, a bed tonight, showers, pets, ID help, trans support) or tap a quick button below."
      }
    return AiMessage(id = "ai_greeting_${city.code}_${lang.code}", isFromUser = false, text = text)
  }

  fun evaluate(
    query: String,
    currentCity: CityId,
    currentLang: AppLanguage,
    allResourcesForAllCities: Map<CityId, List<ResourceSpot>>,
  ): AiEvaluation {
    val isEs = currentLang == AppLanguage.ES || spanishDetectRegex.containsMatchIn(query)
    val replyLang = if (isEs) AppLanguage.ES else AppLanguage.EN
    val copy = AppStrings.forLanguage(replyLang)

    val targetCity =
      cityAliases.firstOrNull { (_, regex) -> regex.containsMatchIn(query) }?.first ?: currentCity
    val cityMeta = SeedData.cityMetadata.getValue(targetCity)
    val cityName = targetCity.displayLabel(replyLang)

    if (crisisRegex.containsMatchIn(query)) {
      val isTrans = transRegex.containsMatchIn(query)
      val buttons = buildList {
        if (isTrans) {
          add(
            AiActionButton(
              label =
                if (isEs) "Trans Lifeline (877-565-8860)" else "Trans Lifeline (877-565-8860)",
              phone = "877-565-8860",
              isCrisis = true,
            )
          )
        }
        add(
          AiActionButton(
            label = if (isEs) "Llamar 988 (24/7)" else "Call 988 (24/7)",
            phone = "988",
            isCrisis = true,
          )
        )
        add(
          AiActionButton(
            label = if (isEs) "Llamar 211" else "Call 211",
            phone = "211",
            isCrisis = false,
          )
        )
      }
      val text =
        if (isEs) {
          "No estás solo/a. Comunícate gratis y confidencialmente ahora mismo:"
        } else {
          "You are not alone. Reach out for free, confidential support right now:"
        }
      return AiEvaluation(
        detectedCity = targetCity,
        replyMessage =
          AiMessage(
            id = "ai_bot_${System.nanoTime()}",
            isFromUser = false,
            text = text,
            actionButtons = buttons,
          ),
      )
    }

    val wantsPeer = peerRegex.containsMatchIn(query)
    val matchedCats = intents.filter { (_, regex) -> regex.containsMatchIn(query) }.map { it.first }
    val words = query.lowercase().split(Regex("\\W+")).filter { it.length > 2 }

    val cityResources = allResourcesForAllCities[targetCity].orEmpty()
    val scored =
      cityResources
        .map { spot ->
          var score = 0
          matchedCats.forEach { cat -> if (spot.categories.contains(cat)) score += 5 }
          val blob =
            "${spot.name} ${spot.address} ${spot.hoursAndInfo} ${spot.tags.joinToString(" ")}"
              .lowercase()
          words.forEach { w -> if (blob.contains(w)) score += 2 }
          spot to score
        }
        .filter { it.second > 0 }
        .sortedByDescending { it.second }
        .take(3)
        .map { it.first }

    val intro =
      when {
        wantsPeer && scored.isEmpty() ->
          if (isEs) {
            "Es válido sentirte así. En $cityName puedes hablar con un Homey con experiencia real, o llamar gratis al 988."
          } else {
            "It makes sense to feel worn out. In $cityName, message a Homey who's been there—or call 988 anytime."
          }
        scored.isNotEmpty() -> {
          val catNames = matchedCats.joinToString(", ") { copy.categoryLabel(it) }
          val catSuffix = if (catNames.isNotEmpty()) " ($catNames)" else ""
          if (isEs) {
            "Lugares verificados en $cityName$catSuffix:"
          } else {
            "Verified matches in $cityName$catSuffix:"
          }
        }
        else ->
          if (isEs) {
            "No hallé coincidencia exacta en $cityName, llama al ${cityMeta.sosNumber} o al 211 las 24/7:"
          } else {
            "No exact match in $cityName—call ${cityMeta.sosNumber} or 211 24/7:"
          }
      }

    val footerButtons =
      listOf(
        AiActionButton(
          label = if (isEs) "Llamar ${cityMeta.sosNumber}" else "Call ${cityMeta.sosNumber}",
          phone = cityMeta.sosNumber,
        ),
        if (wantsPeer) {
          AiActionButton(
            label = if (isEs) "Ver Homeys" else "Meet Homeys",
            navigateTab = AppTab.HOMEYS,
          )
        } else {
          AiActionButton(
            label = if (isEs) "Ver Todos" else "See All",
            navigateTab = AppTab.RESOURCES,
          )
        },
      )

    return AiEvaluation(
      detectedCity = targetCity,
      replyMessage =
        AiMessage(
          id = "ai_bot_${System.nanoTime()}",
          isFromUser = false,
          text = intro,
          matchedResources = scored,
          actionButtons = footerButtons,
        ),
    )
  }
}
