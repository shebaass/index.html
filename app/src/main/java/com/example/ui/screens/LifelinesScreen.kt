package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppCopy
import com.example.model.AppLanguage
import com.example.model.CityId
import com.example.model.CityMetadata
import com.example.ui.components.launchPhoneDialer
import com.example.ui.theme.CrisisRedDeep
import com.example.ui.theme.CrisisRedLight
import com.example.ui.theme.HomeyTheme
import com.example.ui.theme.OrangeDeep
import com.example.ui.theme.OrangePrimaryLight
import com.example.ui.theme.VioletEnd
import com.example.ui.theme.VioletStart

@Composable
fun LifelinesSection(
  selectedCity: CityId,
  language: AppLanguage,
  cityMetadata: CityMetadata,
  copy: AppCopy,
) {
  val colors = HomeyTheme.colors
  val context = LocalContext.current
  val cityLabel = selectedCity.displayLabel(language)

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    Text(
      text = "${copy.lifelinesPrefix} — $cityLabel",
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.ExtraBold,
      color = colors.text,
    )

    cityMetadata.localLifelines.forEachIndexed { index, lifeline ->
      val gradient =
        if (index == 0) Brush.linearGradient(listOf(OrangePrimaryLight, OrangeDeep))
        else Brush.linearGradient(listOf(colors.tealDeep, Color(0xFF115E59)))

      BigLifelineButton(
        title = lifeline.name,
        subtitle = lifeline.description,
        phone = lifeline.phone,
        brush = gradient,
        testTag = "local_lifeline_$index",
        onClick = { launchPhoneDialer(context, lifeline.phone) },
      )
    }

    Spacer(modifier = Modifier.height(2.dp))

    Surface(
      shape = RoundedCornerShape(16.dp),
      color = colors.card,
      border = BorderStroke(1.dp, colors.border),
      tonalElevation = 2.dp,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = copy.nationwideHeader,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.ExtraBold,
          color = colors.text,
        )

        BigLifelineButton(
          title = copy.n211Title,
          subtitle = copy.n211Desc,
          phone = "211",
          brush = Brush.linearGradient(listOf(Color(0xFF0D9488), Color(0xFF115E59))),
          testTag = "lifeline_211",
          onClick = { launchPhoneDialer(context, "211") },
        )

        BigLifelineButton(
          title = copy.transLifelineTitle,
          subtitle = copy.transLifelineDesc,
          phone = "877-565-8860",
          brush = Brush.linearGradient(listOf(VioletStart, VioletEnd)),
          testTag = "lifeline_trans",
          onClick = { launchPhoneDialer(context, "877-565-8860") },
        )

        BigLifelineButton(
          title = copy.n988Title,
          subtitle = copy.n988Desc,
          phone = "988",
          brush = Brush.linearGradient(listOf(CrisisRedLight, CrisisRedDeep)),
          testTag = "lifeline_988",
          onClick = { launchPhoneDialer(context, "988") },
        )
      }
    }
  }
}

@Composable
private fun BigLifelineButton(
  title: String,
  subtitle: String,
  phone: String,
  brush: Brush,
  testTag: String,
  onClick: () -> Unit,
) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(14.dp))
        .background(brush)
        .clickable(onClick = onClick)
        .padding(horizontal = 16.dp, vertical = 14.dp)
        .testTag(testTag),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.ExtraBold,
        color = Color.White,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = Color(0xEBFFFFFF),
      )
    }
    Spacer(modifier = Modifier.width(10.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(
        imageVector = Icons.Filled.Phone,
        contentDescription = "Call $phone",
        tint = Color.White,
        modifier = Modifier.size(16.dp),
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = phone,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.ExtraBold,
        color = Color.White,
      )
    }
  }
}
