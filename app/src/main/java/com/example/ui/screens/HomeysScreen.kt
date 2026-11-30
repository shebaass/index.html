package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppCopy
import com.example.model.AppLanguage
import com.example.model.CityId
import com.example.model.HomeyProfile
import com.example.ui.theme.HomeyTheme

@Composable
fun HomeysSection(
  selectedCity: CityId,
  language: AppLanguage,
  homeys: List<HomeyProfile>,
  copy: AppCopy,
  onOpenChat: (HomeyProfile) -> Unit,
  onOpenBecomeHomey: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val cityLabel = selectedCity.displayLabel(language)

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    InfoBanner(
      title = copy.homeyBannerTitle,
      body = copy.homeyBannerBody,
      background = colors.infoBg,
      border = colors.infoBorder,
      textColor = colors.infoText,
    )

    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Text(
        text =
          if (language == AppLanguage.ES) "${copy.homeysSuffix} en $cityLabel"
          else "$cityLabel ${copy.homeysSuffix}",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        color = colors.text,
        modifier = Modifier.weight(1f),
      )
      Surface(
        onClick = onOpenBecomeHomey,
        shape = RoundedCornerShape(8.dp),
        color = colors.primarySoftBg,
        border = BorderStroke(1.dp, colors.primary.copy(alpha = 0.35f)),
        modifier = Modifier.testTag("become_homey_button"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = copy.becomeHomeyBtn,
            tint = colors.primarySoftText,
            modifier = Modifier.size(14.dp),
          )
          Spacer(modifier = Modifier.width(3.dp))
          Text(
            text = copy.becomeHomeyBtn.removePrefix("+ "),
            style = MaterialTheme.typography.labelMedium,
            color = colors.primarySoftText,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }

    homeys.forEach { homey ->
      HomeyProfileCard(homey = homey, copy = copy, onMessageClick = { onOpenChat(homey) })
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HomeyProfileCard(
  homey: HomeyProfile,
  copy: AppCopy,
  onMessageClick: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val firstName = homey.name.substringBefore(" ")

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.card,
    border = BorderStroke(1.dp, colors.border),
    tonalElevation = 2.dp,
    modifier = Modifier.fillMaxWidth().testTag("homey_card_${homey.id}"),
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier =
            Modifier.size(48.dp)
              .clip(RoundedCornerShape(14.dp))
              .background(Color(homey.colorHex)),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = homey.initials,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
          )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "${homey.name} • ${homey.neighborhood}",
            style = MaterialTheme.typography.titleSmall,
            color = colors.text,
          )
          Spacer(modifier = Modifier.height(4.dp))
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = colors.tealSoftBg,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.Verified,
                contentDescription = null,
                tint = colors.tealSoftText,
                modifier = Modifier.size(12.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = homey.badge,
                style = MaterialTheme.typography.labelSmall,
                color = colors.tealSoftText,
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp))
            .background(colors.elevated)
      ) {
        Box(
          modifier =
            Modifier.width(3.dp)
              .height(48.dp)
              .background(colors.primary)
        )
        Text(
          text = "\"${homey.quote}\"",
          style = MaterialTheme.typography.bodyMedium,
          color = colors.text,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
        )
      }

      if (homey.skills.isNotEmpty()) {
        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          homey.skills.forEach { skill ->
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = colors.elevated,
              border = BorderStroke(1.dp, colors.border),
            ) {
              Text(
                text = skill,
                style = MaterialTheme.typography.labelSmall,
                color = colors.muted,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Button(
        onClick = onMessageClick,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colors.teal),
        modifier = Modifier.fillMaxWidth().testTag("message_homey_${homey.id}"),
      ) {
        Icon(
          imageVector = Icons.Filled.ChatBubble,
          contentDescription = null,
          modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "${copy.messageHomeyPrefix} $firstName",
          style = MaterialTheme.typography.labelLarge,
        )
      }
    }
  }
}
