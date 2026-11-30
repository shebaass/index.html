package com.example

import com.example.data.AppStrings
import com.example.data.OfflineAiGuide
import com.example.data.SeedData
import com.example.model.AppLanguage
import com.example.model.CityId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun allTenCitiesHaveCompleteData() {
    val resByCity = SeedData.resources.groupBy { it.cityId }
    val homeysByCity = SeedData.homeys.groupBy { it.cityId }
    val eventsByCity = SeedData.communityEvents.groupBy { it.cityId }

    CityId.entries.forEach { city ->
      assertTrue("Missing resources for $city", resByCity[city].orEmpty().isNotEmpty())
      assertTrue("Missing homeys for $city", homeysByCity[city].orEmpty().isNotEmpty())
      assertTrue("Missing events for $city", eventsByCity[city].orEmpty().isNotEmpty())
      assertTrue(
        "Missing local lifelines for $city",
        SeedData.cityMetadata[city]?.localLifelines.orEmpty().isNotEmpty(),
      )
    }
  }

  @Test
  fun offlineAiDetectsCitySwitchAndPetShelterIntent() {
    val resByCity = SeedData.resources.groupBy { it.cityId }
    val result =
      OfflineAiGuide.evaluate(
        query = "I have a dog and need shelter in Vegas",
        currentCity = CityId.SF,
        currentLang = AppLanguage.EN,
        allResourcesForAllCities = resByCity,
      )

    assertEquals(CityId.LV, result.detectedCity)
    assertTrue(result.replyMessage.matchedResources.isNotEmpty())
  }

  @Test
  fun offlineAiPrioritizesCrisisLifelinesForTransUser() {
    val resByCity = SeedData.resources.groupBy { it.cityId }
    val result =
      OfflineAiGuide.evaluate(
        query = "I am trans and feel hopeless",
        currentCity = CityId.SF,
        currentLang = AppLanguage.EN,
        allResourcesForAllCities = resByCity,
      )

    val phones = result.replyMessage.actionButtons.mapNotNull { it.phone }
    assertTrue(phones.contains("988"))
    assertTrue(phones.contains("877-565-8860"))
  }

  @Test
  fun spanishCopyAndAiRespondInSpanish() {
    val resByCity = SeedData.resources.groupBy { it.cityId }
    val esCopy = AppStrings.forLanguage(AppLanguage.ES)
    assertEquals("Recursos", esCopy.navResources)

    val result =
      OfflineAiGuide.evaluate(
        query = "Tengo hambre y necesito comida hoy",
        currentCity = CityId.LA,
        currentLang = AppLanguage.ES,
        allResourcesForAllCities = resByCity,
      )
    assertTrue(result.replyMessage.matchedResources.isNotEmpty())
    assertTrue(result.replyMessage.text.contains("Los Angeles"))
  }

  @Test
  fun geocoderCoversAllCitiesAndPlacesUserAddressesNearCityCenter() {
    CityId.entries.forEach { city ->
      val backdrop = com.example.data.ResourceGeocoder.cityBackdrops[city]
      assertTrue("Missing map backdrop for $city", backdrop != null)
      val userSpot =
        com.example.model.ResourceSpot(
          id = "u_test_${city.code}",
          cityId = city,
          name = "Community Kitchen",
          categories = listOf(com.example.model.ResourceCategory.FOOD),
          address = "250 N Main St",
          phone = "",
          hoursAndInfo = "Daily",
          tags = emptyList(),
          baseUpvotes = 1,
          baseDownvotes = 0,
        )
      val pt = com.example.data.ResourceGeocoder.deriveAddressPoint(userSpot)
      val maxDelta = backdrop!!.defaultSpanDeg
      assertTrue(kotlin.math.abs(pt.lat - backdrop.center.lat) <= maxDelta)
      assertTrue(kotlin.math.abs(pt.lng - backdrop.center.lng) <= maxDelta * 2.0)
    }
  }
}
