package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Diversity1
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.OpenInFull
import androidx.compose.material.icons.filled.CloseFullscreen
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Shower
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.data.AppCopy
import com.example.data.GeoPoint
import com.example.data.ResolvedResourcePin
import com.example.data.ResourceGeocoder
import com.example.model.AppLanguage
import com.example.model.CityId
import com.example.model.ResourceCategory
import com.example.ui.theme.HomeyTheme
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.roundToInt

private data class MapProjection(
  val centerLat: Double,
  val centerLng: Double,
  val latSpan: Double,
  val lngSpan: Double,
  val widthPx: Float,
  val heightPx: Float,
) {
  fun toScreen(point: GeoPoint): Offset {
    val xNorm = (point.lng - centerLng) / lngSpan + 0.5
    val yNorm = 0.5 - (point.lat - centerLat) / latSpan
    return Offset(
      x = (xNorm * widthPx).toFloat(),
      y = (yNorm * heightPx).toFloat(),
    )
  }
}

@Composable
fun ResourceMiniMapCard(
  selectedCity: CityId,
  language: AppLanguage,
  pins: List<ResolvedResourcePin>,
  selectedPinId: String?,
  isExpanded: Boolean,
  isMinimized: Boolean,
  copy: AppCopy,
  onSelectPin: (String?) -> Unit,
  onToggleExpanded: () -> Unit,
  onToggleMinimized: () -> Unit,
  onJumpToResourceCard: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = HomeyTheme.colors
  val backdrop = remember(selectedCity) { ResourceGeocoder.cityBackdrops.getValue(selectedCity) }
  val cityLabel = selectedCity.displayLabel(language)

  var zoomLevel by remember { mutableFloatStateOf(1f) }
  var panOffsetXPx by remember { mutableFloatStateOf(0f) }
  var panOffsetYPx by remember { mutableFloatStateOf(0f) }

  LaunchedEffect(selectedCity) {
    zoomLevel = 1f
    panOffsetXPx = 0f
    panOffsetYPx = 0f
  }

  val targetMapHeight by
    animateDpAsState(
      targetValue =
        when {
          isMinimized -> 0.dp
          isExpanded -> 300.dp
          else -> 198.dp
        },
      animationSpec = spring(),
      label = "miniMapHeight",
    )

  val selectedPin = remember(pins, selectedPinId) { pins.firstOrNull { it.spot.id == selectedPinId } }

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.card,
    border = BorderStroke(1.dp, colors.border),
    tonalElevation = 4.dp,
    modifier = modifier.fillMaxWidth().testTag("persistent_mini_map"),
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      // Compact persistent map bar header
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .background(colors.elevated.copy(alpha = 0.72f))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f),
        ) {
          Box(
            modifier =
              Modifier.size(26.dp)
                .clip(CircleShape)
                .background(colors.primarySoftBg),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.LocationOn,
              contentDescription = null,
              tint = colors.primary,
              modifier = Modifier.size(16.dp),
            )
          }
          Spacer(modifier = Modifier.width(8.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "$cityLabel ${copy.mapTitleSuffix}",
              style = MaterialTheme.typography.titleSmall,
              color = colors.text,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = copy.pinsCountLabel(pins.size),
              style = MaterialTheme.typography.labelSmall,
              color = colors.tealSoftText,
              maxLines = 1,
            )
          }
        }

        Row(
          horizontalArrangement = Arrangement.spacedBy(4.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          if (!isMinimized) {
            MapBarIconButton(
              icon = Icons.Filled.MyLocation,
              contentDescription = copy.recenterMapDesc,
              testTag = "map_recenter_button",
              onClick = {
                zoomLevel = 1f
                panOffsetXPx = 0f
                panOffsetYPx = 0f
                onSelectPin(null)
              },
            )
            MapBarIconButton(
              icon = if (isExpanded) Icons.Filled.CloseFullscreen else Icons.Filled.OpenInFull,
              contentDescription = if (isExpanded) copy.collapseMapDesc else copy.expandMapDesc,
              testTag = "map_expand_button",
              onClick = onToggleExpanded,
            )
          }
          MapBarIconButton(
            icon = if (isMinimized) Icons.Filled.ExpandMore else Icons.Filled.ExpandLess,
            contentDescription = if (isMinimized) copy.expandMapDesc else copy.collapseMapDesc,
            testTag = "map_minimize_button",
            onClick = onToggleMinimized,
          )
        }
      }

      AnimatedVisibility(visible = !isMinimized) {
        BoxWithConstraints(
          modifier =
            Modifier.fillMaxWidth()
              .height(targetMapHeight)
              .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
              .background(if (colors.isDark) Color(0xFF0C1424) else Color(0xFFEAF0F7))
              .pointerInput(selectedCity, zoomLevel) {
                detectDragGestures { change, dragAmount ->
                  change.consume()
                  panOffsetXPx = (panOffsetXPx + dragAmount.x).coerceIn(-360f, 360f)
                  panOffsetYPx = (panOffsetYPx + dragAmount.y).coerceIn(-260f, 260f)
                }
              }
        ) {
          val density = LocalDensity.current
          val widthPx = with(density) { maxWidth.toPx() }
          val heightPx = with(density) { maxHeight.toPx() }

          val cosLat = cos(Math.toRadians(backdrop.center.lat)).coerceAtLeast(0.45)
          val baseLatSpan =
            computeCitySpan(
              center = backdrop.center,
              defaultSpan = backdrop.defaultSpanDeg,
              pins = pins,
            ) / zoomLevel
          val aspect = if (heightPx > 0f) (widthPx / heightPx).toDouble() else 1.8
          val baseLngSpan = (baseLatSpan * aspect) / cosLat

          val shiftedCenterLat = backdrop.center.lat + (panOffsetYPx / heightPx) * baseLatSpan
          val shiftedCenterLng = backdrop.center.lng - (panOffsetXPx / widthPx) * baseLngSpan

          val projection =
            MapProjection(
              centerLat = shiftedCenterLat,
              centerLng = shiftedCenterLng,
              latSpan = baseLatSpan,
              lngSpan = baseLngSpan,
              widthPx = widthPx,
              heightPx = heightPx,
            )

          val waterColor = if (colors.isDark) Color(0xFF132946) else Color(0xFFBFDBFE)
          val gridColor = if (colors.isDark) Color(0x14FFFFFF) else Color(0x180F172A)
          val roadColor = if (colors.isDark) Color(0xFF283754) else Color(0xFFCBD5E1)
          val roadHighlight = if (colors.isDark) Color(0xFF34476B) else Color(0xFF94A3B8)

          // Cartographic Vector Canvas
          Canvas(modifier = Modifier.fillMaxSize()) {
            // Subtle city street grid
            val step = 36.dp.toPx()
            var x = (panOffsetXPx % step)
            while (x < size.width) {
              drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1.dp.toPx())
              x += step
            }
            var y = (panOffsetYPx % step)
            while (y < size.height) {
              drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.dp.toPx())
              y += step
            }

            // Waterways / Bays / Rivers
            backdrop.waterPolygons.forEach { poly ->
              if (poly.size >= 3) {
                val path = Path()
                poly.forEachIndexed { idx, pt ->
                  val p = projection.toScreen(pt)
                  if (idx == 0) path.moveTo(p.x, p.y) else path.lineTo(p.x, p.y)
                }
                path.close()
                drawPath(path = path, color = waterColor)
              }
            }

            // Major arterial corridors
            backdrop.arterialLines.forEachIndexed { idx, line ->
              if (line.size >= 2) {
                val p1 = projection.toScreen(line.first())
                val p2 = projection.toScreen(line.last())
                drawLine(
                  color = if (idx == 0) roadHighlight else roadColor,
                  start = p1,
                  end = p2,
                  strokeWidth = if (idx == 0) 3.dp.toPx() else 2.dp.toPx(),
                  cap = StrokeCap.Round,
                )
              }
            }

            // City center anchor pulse ring
            val cityOrigin = projection.toScreen(backdrop.center)
            drawCircle(
              color = colors.teal.copy(alpha = 0.22f),
              radius = 16.dp.toPx(),
              center = cityOrigin,
            )
            drawCircle(
              color = colors.teal,
              radius = 5.dp.toPx(),
              center = cityOrigin,
              style = Stroke(width = 2.dp.toPx()),
            )
          }

          // Neighborhood Labels
          backdrop.neighborhoods.forEach { (name, pt) ->
            val pos = projection.toScreen(pt)
            if (pos.x in 24f..(widthPx - 64f) && pos.y in 18f..(heightPx - 28f)) {
              Text(
                text = name.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = if (colors.isDark) Color(0x8894A3B8) else Color(0x99475569),
                fontWeight = FontWeight.Bold,
                modifier =
                  Modifier.offset {
                    IntOffset((pos.x - 28f).roundToInt(), (pos.y - 8f).roundToInt())
                  },
              )
            }
          }

          // Plotted Resource Pin Markers
          pins.forEachIndexed { index, resolved ->
            val rawOffset = projection.toScreen(resolved.point)
            val isSelected = resolved.spot.id == selectedPinId
            val pinSizePx = with(density) { 38.dp.toPx() }
            // Deterministic slight fan-out if two spots share nearly identical coords
            val jitterX = ((index % 3) - 1) * 4f
            val jitterY = ((index / 3) % 2) * 4f
            val clampedX =
              (rawOffset.x + jitterX - pinSizePx / 2f).coerceIn(4f, max(4f, widthPx - pinSizePx - 4f))
            val clampedY =
              (rawOffset.y + jitterY - pinSizePx).coerceIn(4f, max(4f, heightPx - pinSizePx - 4f))

            val primaryCat = resolved.spot.categories.firstOrNull() ?: ResourceCategory.FOOD
            val pinColor = categoryPinColor(primaryCat)

            Box(
              modifier =
                Modifier.offset { IntOffset(clampedX.roundToInt(), clampedY.roundToInt()) }
                  .zIndex(if (isSelected) 10f else 1f)
                  .size(38.dp)
                  .clickable { onSelectPin(resolved.spot.id) }
                  .testTag("map_pin_${resolved.spot.id}"),
              contentAlignment = Alignment.Center,
            ) {
              if (isSelected) {
                Box(
                  modifier =
                    Modifier.size(38.dp)
                      .clip(CircleShape)
                      .background(pinColor.copy(alpha = 0.28f))
                      .border(2.dp, Color.White, CircleShape)
                )
              }
              Box(
                modifier =
                  Modifier.size(if (isSelected) 30.dp else 26.dp)
                    .shadow(4.dp, CircleShape)
                    .clip(CircleShape)
                    .background(pinColor)
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = categoryPinIcon(primaryCat),
                  contentDescription = "${resolved.spot.name}, ${resolved.spot.address}",
                  tint = Color.White,
                  modifier = Modifier.size(if (isSelected) 16.dp else 14.dp),
                )
              }
            }
          }

          // Top-right Zoom Controls
          Column(
            modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).zIndex(12f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            MapZoomButton(
              icon = Icons.Filled.Add,
              contentDescription = copy.zoomInDesc,
              testTag = "map_zoom_in",
              onClick = { zoomLevel = (zoomLevel * 1.35f).coerceAtMost(3.2f) },
            )
            MapZoomButton(
              icon = Icons.Filled.Remove,
              contentDescription = copy.zoomOutDesc,
              testTag = "map_zoom_out",
              onClick = { zoomLevel = (zoomLevel / 1.35f).coerceAtLeast(0.65f) },
            )
          }

          // Bottom Callout Card or Hint Pill
          Box(
            modifier =
              Modifier.align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(8.dp)
                .zIndex(15f)
          ) {
            if (selectedPin != null) {
              SelectedMapPinCallout(
                resolved = selectedPin,
                copy = copy,
                onDismiss = { onSelectPin(null) },
                onJumpToCard = { onJumpToResourceCard(selectedPin.spot.id) },
              )
            } else {
              Surface(
                shape = CircleShape,
                color = colors.surface.copy(alpha = 0.88f),
                border = BorderStroke(1.dp, colors.border),
              ) {
                Text(
                  text = copy.tapPinHint,
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.muted,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun SelectedMapPinCallout(
  resolved: ResolvedResourcePin,
  copy: AppCopy,
  onDismiss: () -> Unit,
  onJumpToCard: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val context = LocalContext.current
  val spot = resolved.spot
  val primaryCat = spot.categories.firstOrNull() ?: ResourceCategory.FOOD

  Surface(
    shape = RoundedCornerShape(12.dp),
    color = colors.surface.copy(alpha = 0.96f),
    border = BorderStroke(1.dp, colors.primary.copy(alpha = 0.55f)),
    tonalElevation = 6.dp,
    modifier = Modifier.fillMaxWidth().testTag("map_callout_card"),
  ) {
    Column(modifier = Modifier.padding(10.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = spot.name,
            style = MaterialTheme.typography.titleSmall,
            color = colors.text,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = "${copy.categoryLabel(primaryCat)} • ${spot.address}",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        Box(
          modifier =
            Modifier.size(28.dp)
              .clip(CircleShape)
              .background(colors.elevated)
              .clickable(onClick = onDismiss),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Close,
            contentDescription = "Dismiss pin preview",
            tint = colors.muted,
            modifier = Modifier.size(15.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(7.dp))

      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        if (spot.phone.isNotBlank()) {
          Surface(
            onClick = { launchPhoneDialer(context, spot.phone) },
            shape = RoundedCornerShape(8.dp),
            color = colors.primary,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.Phone,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(13.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = copy.callLabel,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
              )
            }
          }
        }
        Surface(
          onClick = { launchMapsSearch(context, spot.address) },
          shape = RoundedCornerShape(8.dp),
          color = colors.elevated,
          border = BorderStroke(1.dp, colors.border),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.Directions,
              contentDescription = null,
              tint = colors.text,
              modifier = Modifier.size(13.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = copy.directionsLabel,
              style = MaterialTheme.typography.labelSmall,
              color = colors.text,
            )
          }
        }
        Surface(
          onClick = onJumpToCard,
          shape = RoundedCornerShape(8.dp),
          color = colors.tealSoftBg,
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.ArrowDownward,
              contentDescription = null,
              tint = colors.tealSoftText,
              modifier = Modifier.size(13.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = copy.viewCardLabel,
              style = MaterialTheme.typography.labelSmall,
              color = colors.tealSoftText,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun MapBarIconButton(
  icon: ImageVector,
  contentDescription: String,
  testTag: String,
  onClick: () -> Unit,
) {
  val colors = HomeyTheme.colors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(8.dp),
    color = colors.card,
    border = BorderStroke(1.dp, colors.border),
    modifier = Modifier.size(30.dp).testTag(testTag),
  ) {
    Box(contentAlignment = Alignment.Center) {
      Icon(
        imageVector = icon,
        contentDescription = contentDescription,
        tint = colors.text,
        modifier = Modifier.size(16.dp),
      )
    }
  }
}

@Composable
private fun MapZoomButton(
  icon: ImageVector,
  contentDescription: String,
  testTag: String,
  onClick: () -> Unit,
) {
  val colors = HomeyTheme.colors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(8.dp),
    color = colors.surface.copy(alpha = 0.90f),
    border = BorderStroke(1.dp, colors.border),
    modifier = Modifier.size(30.dp).testTag(testTag),
  ) {
    Box(contentAlignment = Alignment.Center) {
      Icon(
        imageVector = icon,
        contentDescription = contentDescription,
        tint = colors.text,
        modifier = Modifier.size(16.dp),
      )
    }
  }
}

private fun computeCitySpan(
  center: GeoPoint,
  defaultSpan: Double,
  pins: List<ResolvedResourcePin>,
): Double {
  if (pins.isEmpty()) return defaultSpan
  var maxLatDelta = defaultSpan * 0.42
  pins.forEach { pin ->
    val dLat = kotlin.math.abs(pin.point.lat - center.lat)
    val dLng =
      kotlin.math.abs(pin.point.lng - center.lng) *
        cos(Math.toRadians(center.lat)).coerceAtLeast(0.45) *
        0.55
    maxLatDelta = max(maxLatDelta, max(dLat, dLng))
  }
  return (maxLatDelta * 2.45).coerceAtLeast(defaultSpan * 0.85)
}

private fun categoryPinColor(category: ResourceCategory): Color =
  when (category) {
    ResourceCategory.FOOD -> Color(0xFFF97316)
    ResourceCategory.SHELTER -> Color(0xFF14B8A6)
    ResourceCategory.TRANS_LGBTQ -> Color(0xFFEC4899)
    ResourceCategory.HYGIENE -> Color(0xFF0EA5E9)
    ResourceCategory.PAPERWORK -> Color(0xFFF59E0B)
    ResourceCategory.PETS -> Color(0xFF10B981)
    ResourceCategory.WOMEN_YOUTH -> Color(0xFFA855F7)
    ResourceCategory.ALL -> Color(0xFFF97316)
  }

private fun categoryPinIcon(category: ResourceCategory): ImageVector =
  when (category) {
    ResourceCategory.FOOD -> Icons.Filled.Restaurant
    ResourceCategory.SHELTER -> Icons.Filled.Hotel
    ResourceCategory.TRANS_LGBTQ -> Icons.Filled.Favorite
    ResourceCategory.HYGIENE -> Icons.Filled.Shower
    ResourceCategory.PAPERWORK -> Icons.Filled.Badge
    ResourceCategory.PETS -> Icons.Filled.Pets
    ResourceCategory.WOMEN_YOUTH -> Icons.Filled.Diversity1
    ResourceCategory.ALL -> Icons.Filled.LocationOn
  }
