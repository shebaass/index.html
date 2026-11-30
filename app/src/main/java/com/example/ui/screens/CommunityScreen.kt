package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.FrontHand
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppCopy
import com.example.model.AppLanguage
import com.example.model.CityId
import com.example.model.CommunityEvent
import com.example.ui.theme.HomeyTheme

@Composable
fun CommunitySection(
  selectedCity: CityId,
  language: AppLanguage,
  events: List<CommunityEvent>,
  copy: AppCopy,
  onToggleRsvp: (CommunityEvent) -> Unit,
  onOpenPostEvent: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val cityLabel = selectedCity.displayLabel(language)

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    InfoBanner(
      title = copy.communityBannerTitle,
      body = copy.communityBannerBody,
      background = colors.communityBg,
      border = colors.communityBorder,
      textColor = colors.communityText,
    )

    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Text(
        text = "${copy.communityPrefix} — $cityLabel",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        color = colors.text,
        modifier = Modifier.weight(1f),
      )
      Surface(
        onClick = onOpenPostEvent,
        shape = RoundedCornerShape(8.dp),
        color = colors.primarySoftBg,
        border = BorderStroke(1.dp, colors.primary.copy(alpha = 0.35f)),
        modifier = Modifier.testTag("post_event_button"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = copy.postEventBtn,
            tint = colors.primarySoftText,
            modifier = Modifier.size(14.dp),
          )
          Spacer(modifier = Modifier.width(3.dp))
          Text(
            text = copy.postEventBtn.removePrefix("+ "),
            style = MaterialTheme.typography.labelMedium,
            color = colors.primarySoftText,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }

    events.forEach { event ->
      CommunityEventCard(event = event, copy = copy, onToggleRsvp = { onToggleRsvp(event) })
    }
  }
}

@Composable
private fun CommunityEventCard(
  event: CommunityEvent,
  copy: AppCopy,
  onToggleRsvp: () -> Unit,
) {
  val colors = HomeyTheme.colors

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.card,
    border = BorderStroke(1.dp, colors.border),
    tonalElevation = 2.dp,
    modifier = Modifier.fillMaxWidth().testTag("event_card_${event.id}"),
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Text(
          text = event.title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.ExtraBold,
          color = colors.text,
          modifier = Modifier.weight(1f),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Surface(
          shape = CircleShape,
          color = colors.primarySoftBg,
        ) {
          Text(
            text = copy.publicEventPill,
            style = MaterialTheme.typography.labelSmall,
            color = colors.primarySoftText,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))
      Row(verticalAlignment = Alignment.Top) {
        Icon(
          imageVector = Icons.Filled.LocationOn,
          contentDescription = null,
          tint = colors.primary,
          modifier = Modifier.size(16.dp).padding(top = 2.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = event.whenAndWhere,
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.SemiBold,
          color = colors.text,
        )
      }
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = event.details,
        style = MaterialTheme.typography.bodyMedium,
        color = colors.muted,
      )

      Spacer(modifier = Modifier.height(12.dp))
      if (event.isGoing) {
        Button(
          onClick = onToggleRsvp,
          shape = RoundedCornerShape(10.dp),
          colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
          modifier = Modifier.fillMaxWidth().testTag("rsvp_event_${event.id}"),
        ) {
          Icon(
            imageVector = Icons.Filled.Check,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "${copy.goingLabel} (${event.goingCount})",
            style = MaterialTheme.typography.labelLarge,
          )
        }
      } else {
        OutlinedButton(
          onClick = onToggleRsvp,
          shape = RoundedCornerShape(10.dp),
          border = BorderStroke(1.dp, colors.border),
          modifier = Modifier.fillMaxWidth().testTag("rsvp_event_${event.id}"),
        ) {
          Icon(
            imageVector = Icons.Filled.FrontHand,
            contentDescription = null,
            tint = colors.text,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "${copy.countMeIn} (${event.goingCount})",
            style = MaterialTheme.typography.labelLarge,
            color = colors.text,
          )
        }
      }
    }
  }
}
