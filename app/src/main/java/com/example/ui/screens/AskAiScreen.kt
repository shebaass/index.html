package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.data.AppCopy
import com.example.model.AiActionButton
import com.example.model.AiMessage
import com.example.model.AppTab
import com.example.model.ResourceSpot
import com.example.ui.components.launchMapsSearch
import com.example.ui.components.launchPhoneDialer
import com.example.ui.theme.HomeyTheme

@Composable
fun AskAiSection(
  messages: List<AiMessage>,
  copy: AppCopy,
  onSendQuery: (String) -> Unit,
  onNavigateTab: (AppTab) -> Unit,
) {
  val colors = HomeyTheme.colors
  var inputText by remember { mutableStateOf("") }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(
        imageVector = Icons.Filled.SmartToy,
        contentDescription = null,
        tint = colors.primary,
        modifier = Modifier.size(22.dp),
      )
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = copy.aiHeader,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        color = colors.text,
      )
    }

    InfoBanner(
      title = copy.aiBannerTitle,
      body = copy.aiBannerBody,
      background = colors.infoBg,
      border = colors.infoBorder,
      textColor = colors.infoText,
    )

    Surface(
      shape = RoundedCornerShape(16.dp),
      color = colors.card,
      border = BorderStroke(1.dp, colors.border),
      tonalElevation = 2.dp,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        messages.forEach { msg ->
          AiBubble(msg = msg, copy = copy, onNavigateTab = onNavigateTab)
        }

        LazyRow(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          contentPadding = PaddingValues(end = 6.dp),
        ) {
          items(copy.aiPrompts, key = { it.chipLabel }) { prompt ->
            Surface(
              onClick = { onSendQuery(prompt.queryText) },
              shape = CircleShape,
              color = colors.elevated,
              border = BorderStroke(1.dp, colors.border),
              modifier = Modifier.testTag("ai_prompt_${prompt.chipLabel}"),
            ) {
              Text(
                text = prompt.chipLabel,
                style = MaterialTheme.typography.labelMedium,
                color = colors.text,
                modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
              )
            }
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            placeholder = {
              Text(
                text = copy.aiInputHint,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.muted,
                maxLines = 1,
              )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions =
              KeyboardActions(
                onSend = {
                  if (inputText.isNotBlank()) {
                    onSendQuery(inputText)
                    inputText = ""
                  }
                }
              ),
            shape = RoundedCornerShape(10.dp),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.elevated,
                unfocusedContainerColor = colors.elevated,
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.border,
                focusedTextColor = colors.text,
                unfocusedTextColor = colors.text,
              ),
            modifier = Modifier.weight(1f).testTag("ai_query_input"),
          )

          Button(
            onClick = {
              if (inputText.isNotBlank()) {
                onSendQuery(inputText)
                inputText = ""
              }
            },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp),
            modifier = Modifier.testTag("ai_send_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.Send,
              contentDescription = copy.aiSendLabel,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AiBubble(
  msg: AiMessage,
  copy: AppCopy,
  onNavigateTab: (AppTab) -> Unit,
) {
  val colors = HomeyTheme.colors
  val context = LocalContext.current

  Box(
    modifier = Modifier.fillMaxWidth(),
    contentAlignment = if (msg.isFromUser) Alignment.CenterEnd else Alignment.CenterStart,
  ) {
    Surface(
      shape =
        RoundedCornerShape(
          topStart = 14.dp,
          topEnd = 14.dp,
          bottomStart = if (msg.isFromUser) 14.dp else 4.dp,
          bottomEnd = if (msg.isFromUser) 4.dp else 14.dp,
        ),
      color = if (msg.isFromUser) colors.primary else colors.elevated,
      border = if (msg.isFromUser) null else BorderStroke(1.dp, colors.border),
      modifier = Modifier.fillMaxWidth(0.94f),
    ) {
      Column(modifier = Modifier.padding(11.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
          text = msg.text,
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = if (msg.isFromUser) FontWeight.SemiBold else FontWeight.Normal,
          color = if (msg.isFromUser) Color.White else colors.text,
        )

        msg.matchedResources.forEach { spot ->
          AiMiniResourceCard(spot = spot, copy = copy)
        }

        if (msg.actionButtons.isNotEmpty()) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            msg.actionButtons.forEach { btn ->
              AiActionChip(
                button = btn,
                onClick = {
                  if (btn.phone != null) {
                    launchPhoneDialer(context, btn.phone)
                  } else if (btn.navigateTab != null) {
                    onNavigateTab(btn.navigateTab)
                  }
                },
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun AiMiniResourceCard(spot: ResourceSpot, copy: AppCopy) {
  val colors = HomeyTheme.colors
  val context = LocalContext.current

  Surface(
    shape = RoundedCornerShape(10.dp),
    color = colors.card,
    border = BorderStroke(1.dp, colors.border),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.padding(10.dp)) {
      Text(
        text = spot.name,
        style = MaterialTheme.typography.titleSmall,
        color = colors.text,
      )
      Spacer(modifier = Modifier.height(3.dp))
      Text(
        text = "${spot.address}\n${spot.hoursAndInfo}",
        style = MaterialTheme.typography.bodySmall,
        color = colors.muted,
      )
      Spacer(modifier = Modifier.height(8.dp))
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        if (spot.phone.isNotBlank()) {
          Surface(
            onClick = { launchPhoneDialer(context, spot.phone) },
            shape = RoundedCornerShape(7.dp),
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
                text = spot.phone,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
              )
            }
          }
        }
        Surface(
          onClick = { launchMapsSearch(context, spot.address) },
          shape = RoundedCornerShape(7.dp),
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
      }
    }
  }
}

@Composable
private fun AiActionChip(button: AiActionButton, onClick: () -> Unit) {
  val colors = HomeyTheme.colors
  val isPhone = button.phone != null
  val bgColor =
    when {
      button.isCrisis -> colors.crisis
      isPhone -> colors.primary
      else -> colors.card
    }
  val contentColor = if (button.isCrisis || isPhone) Color.White else colors.text

  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(8.dp),
    color = bgColor,
    border = if (button.isCrisis || isPhone) null else BorderStroke(1.dp, colors.border),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      if (isPhone) {
        Icon(
          imageVector = Icons.Filled.Phone,
          contentDescription = null,
          tint = contentColor,
          modifier = Modifier.size(13.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
      }
      Text(
        text = button.label,
        style = MaterialTheme.typography.labelMedium,
        color = contentColor,
      )
    }
  }
}

@Composable
fun InfoBanner(
  title: String,
  body: String,
  background: Color,
  border: Color,
  textColor: Color,
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = background,
    border = BorderStroke(1.dp, border),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Text(
      text = "$title $body",
      style = MaterialTheme.typography.bodySmall,
      color = textColor,
      modifier = Modifier.padding(12.dp),
    )
  }
}
