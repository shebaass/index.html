package com.example.data

import android.content.Context
import android.location.Geocoder
import android.os.Build
import com.example.model.CityId
import com.example.model.ResourceSpot
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.resume
import kotlin.math.abs
import kotlin.math.cos
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

data class GeoPoint(
  val lat: Double,
  val lng: Double,
)

data class CityMapBackdrop(
  val center: GeoPoint,
  val defaultSpanDeg: Double,
  val waterPolygons: List<List<GeoPoint>>,
  val arterialLines: List<List<GeoPoint>>,
  val neighborhoods: List<Pair<String, GeoPoint>>,
)

data class ResolvedResourcePin(
  val spot: ResourceSpot,
  val point: GeoPoint,
  val resolvedFromLiveGeocoder: Boolean = false,
)

object ResourceGeocoder {

  private val liveGeocodeCache = ConcurrentHashMap<String, GeoPoint>()

  private val seededCoordinates: Map<String, GeoPoint> =
    mapOf(
      // San Francisco
      "sf-tg" to GeoPoint(37.7758, -122.4209), // 131 Franklin St
      "sf-tt" to GeoPoint(37.7897, -122.4199), // 1460 Pine St
      "sf-1" to GeoPoint(37.7848, -122.4117), // 330 Ellis St
      "sf-2" to GeoPoint(37.7819, -122.4131), // 121 Golden Gate Ave
      "sf-3" to GeoPoint(37.7789, -122.4085), // 1049 Howard St
      "sf-4" to GeoPoint(37.7793, -122.4192), // Citywide Access / Civic Center
      // Los Angeles
      "la-lg" to GeoPoint(34.0914, -118.3379), // 1118 N McCadden Pl
      "la-1" to GeoPoint(34.0422, -118.2454), // 601 S San Pedro St
      "la-2" to GeoPoint(34.0453, -118.2431), // 442 S San Pedro St
      "la-3" to GeoPoint(34.0522, -118.2488), // Countywide Access / DTLA
      // Las Vegas
      "lv-c" to GeoPoint(36.1666, -115.1370), // 401 S Maryland Pkwy
      "lv-1" to GeoPoint(36.1782, -115.1404), // 314 Foremaster Ln
      "lv-2" to GeoPoint(36.1886, -115.1445), // 1 W Owens Ave
      "lv-3" to GeoPoint(36.0989, -115.1342), // 4981 Shirley St
      // Seattle
      "sea-1" to GeoPoint(47.6019, -122.3318), // 515 Third Ave
      "sea-2" to GeoPoint(47.6149, -122.3352), // 1830 9th Ave
      "sea-3" to GeoPoint(47.6141, -122.3204), // 911 E Pike St
      "sea-4" to GeoPoint(47.6177, -122.3125), // 1818 15th Ave
      // Denver
      "den-1" to GeoPoint(39.7549, -104.9855), // 2323 Curtis St
      "den-2" to GeoPoint(39.6871, -104.9893), // 1630 S Acoma St
      "den-3" to GeoPoint(39.7401, -104.9712), // 1301 E Colfax Ave
      "den-4" to GeoPoint(39.7372, -105.0342), // 1299 N Knox Ct
      // Chicago
      "chi-1" to GeoPoint(41.9545, -87.6562), // 1023 W Irving Park Rd
      "chi-2" to GeoPoint(41.8624, -87.6391), // 1458 S Canal St
      "chi-3" to GeoPoint(41.9019, -87.6626), // 1110 N Noble St
      "chi-4" to GeoPoint(41.8832, -87.6324), // Citywide / Loop
      // Houston
      "hou-1" to GeoPoint(29.7574, -95.3586), // 1212 Prairie St
      "hou-2" to GeoPoint(29.7443, -95.3863), // 401 Branard St
      "hou-3" to GeoPoint(29.6561, -95.3867), // 2575 Reed Rd
      "hou-4" to GeoPoint(29.7666, -95.3522), // 1811 Ruiz St
      // Atlanta
      "atl-1" to GeoPoint(33.7475, -84.3935), // 275 Pryor St SW
      "atl-2" to GeoPoint(33.8244, -84.3519), // 2585 Chantilly Dr NE
      "atl-3" to GeoPoint(33.7518, -84.3741), // 424 Decatur St SE
      // Miami
      "mia-1" to GeoPoint(25.7905, -80.2071), // 1603 NW 7th Ave
      "mia-2" to GeoPoint(25.7824, -80.1322), // 1130 Washington Ave
      "mia-3" to GeoPoint(25.7892, -80.1991), // 217 NW 15th St
      // New York City
      "nyc-1" to GeoPoint(40.7222, -73.9939), // 227 Bowery
      "nyc-2" to GeoPoint(40.7547, -73.9922), // 307 W 38th St
      "nyc-3" to GeoPoint(40.7099, -74.0058), // 129 Fulton St
      "nyc-4" to GeoPoint(40.7412, -73.9746), // 400 E 30th St
    )

  val cityBackdrops: Map<CityId, CityMapBackdrop> =
    mapOf(
      CityId.SF to
        CityMapBackdrop(
          center = GeoPoint(37.7815, -122.4150),
          defaultSpanDeg = 0.028,
          waterPolygons =
            listOf(
              listOf(
                GeoPoint(37.810, -122.390),
                GeoPoint(37.810, -122.375),
                GeoPoint(37.760, -122.375),
                GeoPoint(37.760, -122.388),
                GeoPoint(37.785, -122.387),
                GeoPoint(37.802, -122.398),
              )
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(37.765, -122.435), GeoPoint(37.795, -122.392)), // Market St
              listOf(GeoPoint(37.765, -122.421), GeoPoint(37.805, -122.421)), // Van Ness Ave
              listOf(GeoPoint(37.789, -122.435), GeoPoint(37.789, -122.395)), // Pine St
              listOf(GeoPoint(37.775, -122.432), GeoPoint(37.785, -122.398)), // Howard St
            ),
          neighborhoods =
            listOf(
              "Tenderloin" to GeoPoint(37.7845, -122.4145),
              "Civic Center" to GeoPoint(37.7785, -122.4195),
              "Nob Hill" to GeoPoint(37.7920, -122.4150),
              "SoMa" to GeoPoint(37.7775, -122.4045),
            ),
        ),
      CityId.LA to
        CityMapBackdrop(
          center = GeoPoint(34.0620, -118.2820),
          defaultSpanDeg = 0.115,
          waterPolygons =
            listOf(
              listOf(
                GeoPoint(34.100, -118.227),
                GeoPoint(34.100, -118.223),
                GeoPoint(34.020, -118.224),
                GeoPoint(34.020, -118.228),
              )
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(34.115, -118.355), GeoPoint(34.035, -118.220)), // US-101
              listOf(GeoPoint(34.036, -118.355), GeoPoint(34.042, -118.210)), // I-10
              listOf(GeoPoint(34.095, -118.360), GeoPoint(34.095, -118.250)), // Sunset Blvd
              listOf(GeoPoint(34.095, -118.248), GeoPoint(34.025, -118.248)), // San Pedro St
            ),
          neighborhoods =
            listOf(
              "Hollywood" to GeoPoint(34.097, -118.332),
              "Echo Park" to GeoPoint(34.078, -118.260),
              "DTLA" to GeoPoint(34.051, -118.253),
              "Skid Row" to GeoPoint(34.043, -118.241),
            ),
        ),
      CityId.LV to
        CityMapBackdrop(
          center = GeoPoint(36.1550, -115.1390),
          defaultSpanDeg = 0.115,
          waterPolygons = emptyList(),
          arterialLines =
            listOf(
              listOf(GeoPoint(36.210, -115.160), GeoPoint(36.085, -115.172)), // I-15
              listOf(GeoPoint(36.174, -115.200), GeoPoint(36.174, -115.080)), // US-95 / Owens
              listOf(GeoPoint(36.205, -115.137), GeoPoint(36.085, -115.137)), // Maryland Pkwy
              listOf(GeoPoint(36.166, -115.190), GeoPoint(36.166, -115.090)), // Charleston Blvd
            ),
          neighborhoods =
            listOf(
              "North Vegas" to GeoPoint(36.196, -115.145),
              "Foremaster" to GeoPoint(36.179, -115.138),
              "Downtown" to GeoPoint(36.167, -115.142),
              "UNLV / Midtown" to GeoPoint(36.108, -115.139),
            ),
        ),
      CityId.SEA to
        CityMapBackdrop(
          center = GeoPoint(47.6115, -122.3265),
          defaultSpanDeg = 0.036,
          waterPolygons =
            listOf(
              listOf(
                GeoPoint(47.628, -122.355),
                GeoPoint(47.628, -122.340),
                GeoPoint(47.595, -122.338),
                GeoPoint(47.595, -122.355),
              )
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(47.628, -122.329), GeoPoint(47.595, -122.322)), // I-5
              listOf(GeoPoint(47.625, -122.339), GeoPoint(47.596, -122.331)), // 3rd Ave
              listOf(GeoPoint(47.614, -122.342), GeoPoint(47.614, -122.305)), // Pike St
            ),
          neighborhoods =
            listOf(
              "Belltown" to GeoPoint(47.616, -122.341),
              "Capitol Hill" to GeoPoint(47.620, -122.318),
              "Downtown" to GeoPoint(47.608, -122.334),
              "Pioneer Sq" to GeoPoint(47.600, -122.332),
            ),
        ),
      CityId.DEN to
        CityMapBackdrop(
          center = GeoPoint(39.7320, -104.9940),
          defaultSpanDeg = 0.095,
          waterPolygons =
            listOf(
              listOf(
                GeoPoint(39.770, -105.008),
                GeoPoint(39.770, -105.003),
                GeoPoint(39.680, -105.005),
                GeoPoint(39.680, -105.010),
              )
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(39.775, -105.015), GeoPoint(39.680, -104.992)), // I-25
              listOf(GeoPoint(39.740, -105.055), GeoPoint(39.740, -104.940)), // Colfax Ave
              listOf(GeoPoint(39.765, -104.975), GeoPoint(39.745, -104.995)), // Curtis St
            ),
          neighborhoods =
            listOf(
              "Five Points" to GeoPoint(39.757, -104.982),
              "Cap Hill" to GeoPoint(39.736, -104.976),
              "West Colfax" to GeoPoint(39.740, -105.035),
              "S. Broadway" to GeoPoint(39.692, -104.987),
            ),
        ),
      CityId.CHI to
        CityMapBackdrop(
          center = GeoPoint(41.9060, -87.6480),
          defaultSpanDeg = 0.115,
          waterPolygons =
            listOf(
              listOf(
                GeoPoint(41.970, -87.642),
                GeoPoint(41.970, -87.590),
                GeoPoint(41.850, -87.590),
                GeoPoint(41.850, -87.615),
                GeoPoint(41.910, -87.624),
              )
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(41.968, -87.655), GeoPoint(41.850, -87.630)), // I-90 / Red Line
              listOf(GeoPoint(41.954, -87.700), GeoPoint(41.954, -87.642)), // Irving Park Rd
              listOf(GeoPoint(41.882, -87.700), GeoPoint(41.882, -87.620)), // Madison / Loop
            ),
          neighborhoods =
            listOf(
              "Uptown" to GeoPoint(41.961, -87.658),
              "Wicker Park" to GeoPoint(41.908, -87.674),
              "The Loop" to GeoPoint(41.883, -87.630),
              "Pilsen / Canal" to GeoPoint(41.859, -87.644),
            ),
        ),
      CityId.HOU to
        CityMapBackdrop(
          center = GeoPoint(29.7320, -95.3720),
          defaultSpanDeg = 0.135,
          waterPolygons =
            listOf(
              listOf(
                GeoPoint(29.766, -95.420),
                GeoPoint(29.764, -95.340),
                GeoPoint(29.760, -95.340),
                GeoPoint(29.762, -95.420),
              )
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(29.800, -95.372), GeoPoint(29.650, -95.360)), // I-45 / I-69
              listOf(GeoPoint(29.748, -95.430), GeoPoint(29.752, -95.310)), // I-10 / Westheimer
              listOf(GeoPoint(29.744, -95.410), GeoPoint(29.744, -95.340)), // Montrose / Elgin
            ),
          neighborhoods =
            listOf(
              "Downtown" to GeoPoint(29.761, -95.362),
              "Montrose" to GeoPoint(29.744, -95.392),
              "Midtown" to GeoPoint(29.738, -95.376),
              "South Central" to GeoPoint(29.664, -95.384),
            ),
        ),
      CityId.ATL to
        CityMapBackdrop(
          center = GeoPoint(33.7790, -84.3750),
          defaultSpanDeg = 0.105,
          waterPolygons = emptyList(),
          arterialLines =
            listOf(
              listOf(GeoPoint(33.835, -84.388), GeoPoint(33.720, -84.392)), // I-75/85 Connector
              listOf(GeoPoint(33.753, -84.430), GeoPoint(33.753, -84.320)), // I-20 / Decatur St
              listOf(GeoPoint(33.830, -84.345), GeoPoint(33.755, -84.385)), // Cheshire / Piedmont
            ),
          neighborhoods =
            listOf(
              "Cheshire Br" to GeoPoint(33.822, -84.355),
              "Midtown" to GeoPoint(33.784, -84.383),
              "Downtown" to GeoPoint(33.754, -84.391),
              "Sweet Auburn" to GeoPoint(33.754, -84.371),
            ),
        ),
      CityId.MIA to
        CityMapBackdrop(
          center = GeoPoint(25.7860, -80.1740),
          defaultSpanDeg = 0.095,
          waterPolygons =
            listOf(
              listOf(
                GeoPoint(25.825, -80.184),
                GeoPoint(25.825, -80.140),
                GeoPoint(25.755, -80.144),
                GeoPoint(25.755, -80.188),
              ),
              listOf(
                GeoPoint(25.825, -80.128),
                GeoPoint(25.825, -80.100),
                GeoPoint(25.755, -80.100),
                GeoPoint(25.755, -80.128),
              ),
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(25.825, -80.205), GeoPoint(25.755, -80.205)), // I-95 / NW 7th
              listOf(GeoPoint(25.784, -80.220), GeoPoint(25.780, -80.132)), // MacArthur Causeway
              listOf(GeoPoint(25.815, -80.132), GeoPoint(25.765, -80.132)), // Washington Ave
            ),
          neighborhoods =
            listOf(
              "Overtown" to GeoPoint(25.788, -80.203),
              "Downtown" to GeoPoint(25.774, -80.191),
              "Miami Beach" to GeoPoint(25.786, -80.133),
            ),
        ),
      CityId.NYC to
        CityMapBackdrop(
          center = GeoPoint(40.7330, -73.9920),
          defaultSpanDeg = 0.068,
          waterPolygons =
            listOf(
              // Hudson River
              listOf(
                GeoPoint(40.770, -74.025),
                GeoPoint(40.770, -74.008),
                GeoPoint(40.695, -74.018),
                GeoPoint(40.695, -74.028),
              ),
              // East River
              listOf(
                GeoPoint(40.770, -73.968),
                GeoPoint(40.770, -73.952),
                GeoPoint(40.695, -73.980),
                GeoPoint(40.695, -74.000),
              ),
            ),
          arterialLines =
            listOf(
              listOf(GeoPoint(40.765, -73.984), GeoPoint(40.703, -74.013)), // Broadway
              listOf(GeoPoint(40.762, -73.972), GeoPoint(40.714, -73.996)), // Bowery / 3rd Ave
              listOf(GeoPoint(40.752, -74.006), GeoPoint(40.746, -73.971)), // 34th / 38th St
            ),
          neighborhoods =
            listOf(
              "Midtown" to GeoPoint(40.754, -73.986),
              "Kips Bay" to GeoPoint(40.742, -73.978),
              "LES / Bowery" to GeoPoint(40.720, -73.991),
              "FiDi" to GeoPoint(40.708, -74.007),
            ),
        ),
    )

  suspend fun resolveCoordinates(
    context: Context,
    spots: List<ResourceSpot>,
  ): Map<String, ResolvedResourcePin> =
    withContext(Dispatchers.IO) {
      val results = LinkedHashMap<String, ResolvedResourcePin>(spots.size)
      for (spot in spots) {
        val seeded = seededCoordinates[spot.id]
        if (seeded != null) {
          results[spot.id] = ResolvedResourcePin(spot = spot, point = seeded)
          continue
        }

        val cacheKey = "${spot.cityId.code}:${spot.address.trim().lowercase(Locale.US)}"
        val cached = liveGeocodeCache[cacheKey]
        if (cached != null) {
          results[spot.id] =
            ResolvedResourcePin(spot = spot, point = cached, resolvedFromLiveGeocoder = true)
          continue
        }

        val livePoint = tryLiveGeocode(context, spot)
        if (livePoint != null) {
          liveGeocodeCache[cacheKey] = livePoint
          results[spot.id] =
            ResolvedResourcePin(spot = spot, point = livePoint, resolvedFromLiveGeocoder = true)
        } else {
          results[spot.id] =
            ResolvedResourcePin(spot = spot, point = deriveAddressPoint(spot))
        }
      }
      results
    }

  private suspend fun tryLiveGeocode(context: Context, spot: ResourceSpot): GeoPoint? {
    if (!Geocoder.isPresent()) return null
    val backdrop = cityBackdrops.getValue(spot.cityId)
    val query =
      if (spot.address.contains(spot.cityId.labelEn, ignoreCase = true)) spot.address
      else "${spot.address}, ${spot.cityId.dropdownLabel}"

    return withTimeoutOrNull(1800L) {
      try {
        val geocoder = Geocoder(context, Locale.US)
        val addressResult =
          if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            suspendCancellableCoroutine { cont ->
              geocoder.getFromLocationName(query, 1) { addresses ->
                if (cont.isActive) cont.resume(addresses.firstOrNull())
              }
            }
          } else {
            @Suppress("DEPRECATION")
            geocoder.getFromLocationName(query, 1)?.firstOrNull()
          }

        if (addressResult != null && addressResult.hasLatitude() && addressResult.hasLongitude()) {
          val lat = addressResult.latitude
          val lng = addressResult.longitude
          val maxDrift = maxOf(backdrop.defaultSpanDeg * 2.2, 0.20)
          if (
            abs(lat - backdrop.center.lat) <= maxDrift &&
              abs(lng - backdrop.center.lng) <= maxDrift
          ) {
            GeoPoint(lat, lng)
          } else {
            null
          }
        } else {
          null
        }
      } catch (_: Throwable) {
        null
      }
    }
  }

  /**
   * Offline deterministic address-to-coordinate placement bounded around the selected city center,
   * using directional street cues (N/S/E/W) and street numbers from the resource address.
   */
  fun deriveAddressPoint(spot: ResourceSpot): GeoPoint {
    val backdrop = cityBackdrops.getValue(spot.cityId)
    val span = backdrop.defaultSpanDeg * 0.34
    val addr = spot.address.uppercase(Locale.US)
    val hash = abs(spot.address.hashCode())

    val northBias =
      when {
        Regex("\\b(N|NE|NW|NORTH)\\b").containsMatchIn(addr) -> 0.45
        Regex("\\b(S|SE|SW|SOUTH)\\b").containsMatchIn(addr) -> -0.45
        else -> ((hash % 100) / 100.0 - 0.5) * 0.9
      }

    val eastBias =
      when {
        Regex("\\b(E|NE|SE|EAST)\\b").containsMatchIn(addr) -> 0.45
        Regex("\\b(W|NW|SW|WEST)\\b").containsMatchIn(addr) -> -0.45
        else -> (((hash / 100) % 100) / 100.0 - 0.5) * 0.9
      }

    val lngScale = cos(Math.toRadians(backdrop.center.lat)).coerceAtLeast(0.45)
    return GeoPoint(
      lat = backdrop.center.lat + northBias * span,
      lng = backdrop.center.lng + (eastBias * span) / lngScale,
    )
  }
}
