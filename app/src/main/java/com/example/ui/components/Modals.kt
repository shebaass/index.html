package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppCopy
import com.example.model.AppLanguage
import com.example.model.HomeyProfile
import com.example.model.PeerChatMessage
import com.example.model.ResourceCategory
import com.example.model.UpliftQuote
import com.example.ui.theme.HomeyTheme
import com.example.ui.theme.OrangeSoftTextDark

@Composable
fun FullscreenWallpaperOverlay(
  quote: UpliftQuote,
  language: AppLanguage,
  isMusicPlaying: Boolean,
  copy: AppCopy,
  onNextQuote: () -> Unit,
  onToggleMusic: () -> Unit,
  onClose: () -> Unit,
) {
  BackHandler(onBack = onClose)

  val quoteText = if (language == AppLanguage.ES) quote.textEs else quote.textEn
  val authorText = if (language == AppLanguage.ES) quote.authorEs else quote.authorEn

  Box(modifier = Modifier.fillMaxSize()) {
    Image(
      painter = painterResource(id = R.drawable.img_uplift_bg),
      contentDescription = "Fullscreen uplift artwork",
      contentScale = ContentScale.Crop,
      modifier = Modifier.fillMaxSize(),
    )
    Box(
      modifier =
        Modifier.fillMaxSize()
          .background(
            Brush.verticalGradient(
              listOf(Color(0xB8050814), Color(0xCC090D16), Color(0xE0050814))
            )
          )
    )

    Column(
      modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = copy.wallpaperTopLabel.uppercase(),
          style = MaterialTheme.typography.labelSmall,
          color = OrangeSoftTextDark,
          fontWeight = FontWeight.ExtraBold,
        )
        Surface(
          onClick = onClose,
          shape = CircleShape,
          color = Color(0x24FFFFFF),
          border = BorderStroke(1.dp, Color(0x3DFFFFFF)),
          modifier = Modifier.testTag("wallpaper_back_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = copy.wallpaperBack,
              tint = Color.White,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = copy.wallpaperBack,
              style = MaterialTheme.typography.labelMedium,
              color = Color.White,
            )
          }
        }
      }

      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Text(
          text = "\"$quoteText\"",
          style = MaterialTheme.typography.displaySmall,
          fontWeight = FontWeight.ExtraBold,
          color = Color.White,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
          text = authorText,
          style = MaterialTheme.typography.titleMedium,
          fontStyle = FontStyle.Italic,
          color = Color(0xFFCBD5E1),
          textAlign = TextAlign.Center,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          onClick = onNextQuote,
          shape = CircleShape,
          color = Color(0x24FFFFFF),
          border = BorderStroke(1.dp, Color(0x3DFFFFFF)),
          modifier = Modifier.testTag("wallpaper_next_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.Refresh,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = copy.wallpaperNextQuote,
              style = MaterialTheme.typography.labelLarge,
              color = Color.White,
            )
          }
        }

        Spacer(modifier = Modifier.width(10.dp))

        Surface(
          onClick = onToggleMusic,
          shape = CircleShape,
          color = Color(0x24FFFFFF),
          border = BorderStroke(1.dp, Color(0x3DFFFFFF)),
          modifier = Modifier.testTag("wallpaper_music_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = if (isMusicPlaying) Icons.Filled.Pause else Icons.Filled.MusicNote,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isMusicPlaying) copy.musicWpPause else copy.musicWpPlay,
              style = MaterialTheme.typography.labelLarge,
              color = Color.White,
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeerChatBottomSheet(
  homey: HomeyProfile,
  messages: List<PeerChatMessage>,
  copy: AppCopy,
  onSendMessage: (String) -> Unit,
  onDismiss: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var input by remember { mutableStateOf("") }
  val listState = rememberLazyListState()

  LaunchedEffect(messages.size) {
    if (messages.isNotEmpty()) {
      listState.animateScrollToItem(messages.lastIndex)
    }
  }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = colors.surface,
    contentColor = colors.text,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).navigationBarsPadding(),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = "Chat • ${homey.name}",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.ExtraBold,
          color = colors.text,
        )
        IconButton(onClick = onDismiss, modifier = Modifier.testTag("close_chat_button")) {
          Icon(
            imageVector = Icons.Filled.Close,
            contentDescription = "Close chat",
            tint = colors.muted,
          )
        }
      }

      Surface(
        shape = RoundedCornerShape(10.dp),
        color = colors.warningBg,
        border = BorderStroke(1.dp, colors.warningBorder),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(10.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Shield,
            contentDescription = null,
            tint = colors.warningText,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = copy.chatSafetyNotice,
            style = MaterialTheme.typography.bodySmall,
            color = colors.warningText,
          )
        }
      }

      LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxWidth().heightIn(min = 160.dp, max = 260.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        items(messages, key = { it.id }) { msg ->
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
              modifier = Modifier.fillMaxWidth(0.84f),
            ) {
              Text(
                text = msg.text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (msg.isFromUser) Color.White else colors.text,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
              )
            }
          }
        }
      }

      LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        items(copy.chatQuickPrompts, key = { it.first }) { (label, prompt) ->
          Surface(
            onClick = { onSendMessage(prompt) },
            shape = CircleShape,
            color = colors.elevated,
            border = BorderStroke(1.dp, colors.border),
          ) {
            Text(
              text = label,
              style = MaterialTheme.typography.labelMedium,
              color = colors.text,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        OutlinedTextField(
          value = input,
          onValueChange = { input = it },
          placeholder = { Text(copy.chatInputHint, color = colors.muted) },
          singleLine = true,
          keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
          keyboardActions =
            KeyboardActions(
              onSend = {
                if (input.isNotBlank()) {
                  onSendMessage(input)
                  input = ""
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
          modifier = Modifier.weight(1f).testTag("peer_chat_input"),
        )

        Button(
          onClick = {
            if (input.isNotBlank()) {
              onSendMessage(input)
              input = ""
            }
          },
          shape = RoundedCornerShape(10.dp),
          colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
          contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp),
          modifier = Modifier.testTag("peer_chat_send"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.Send,
            contentDescription = copy.sendLabel,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddResourceBottomSheet(
  copy: AppCopy,
  onSubmit: (String, ResourceCategory, String, String, String) -> Unit,
  onDismiss: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var name by remember { mutableStateOf("") }
  var category by remember { mutableStateOf(ResourceCategory.FOOD) }
  var categoryMenuOpen by remember { mutableStateOf(false) }
  var address by remember { mutableStateOf("") }
  var hours by remember { mutableStateOf("") }
  var phone by remember { mutableStateOf("") }

  val categoryOptions =
    listOf(
      ResourceCategory.FOOD,
      ResourceCategory.SHELTER,
      ResourceCategory.TRANS_LGBTQ,
      ResourceCategory.HYGIENE,
      ResourceCategory.PAPERWORK,
      ResourceCategory.PETS,
      ResourceCategory.WOMEN_YOUTH,
    )

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = colors.surface,
    contentColor = colors.text,
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 16.dp)
          .padding(bottom = 20.dp)
          .navigationBarsPadding(),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      SheetHeader(title = copy.addResourceTitle, onDismiss = onDismiss)

      OutlinedTextField(
        value = name,
        onValueChange = { name = it },
        label = { Text(copy.labelName) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_res_name"),
      )

      Box(modifier = Modifier.fillMaxWidth()) {
        Surface(
          onClick = { categoryMenuOpen = true },
          shape = RoundedCornerShape(10.dp),
          color = colors.elevated,
          border = BorderStroke(1.dp, colors.border),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = "${copy.labelCategory}: ${copy.categoryLabel(category)}",
              style = MaterialTheme.typography.bodyMedium,
              color = colors.text,
            )
            Icon(
              imageVector = Icons.Filled.ArrowDropDown,
              contentDescription = null,
              tint = colors.muted,
            )
          }
        }
        DropdownMenu(
          expanded = categoryMenuOpen,
          onDismissRequest = { categoryMenuOpen = false },
        ) {
          categoryOptions.forEach { cat ->
            DropdownMenuItem(
              text = { Text(copy.categoryLabel(cat)) },
              onClick = {
                category = cat
                categoryMenuOpen = false
              },
            )
          }
        }
      }

      OutlinedTextField(
        value = address,
        onValueChange = { address = it },
        label = { Text(copy.labelAddress) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_res_address"),
      )

      OutlinedTextField(
        value = hours,
        onValueChange = { hours = it },
        label = { Text(copy.labelHours) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_res_hours"),
      )

      OutlinedTextField(
        value = phone,
        onValueChange = { phone = it },
        label = { Text(copy.labelPhoneOptional) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_res_phone"),
      )

      Button(
        onClick = {
          if (name.isNotBlank() && address.isNotBlank() && hours.isNotBlank()) {
            onSubmit(name, category, address, hours, phone)
          }
        },
        enabled = name.isNotBlank() && address.isNotBlank() && hours.isNotBlank(),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
        modifier = Modifier.fillMaxWidth().testTag("submit_add_res"),
      ) {
        Text(copy.saveSpotLabel, style = MaterialTheme.typography.labelLarge)
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BecomeHomeyBottomSheet(
  copy: AppCopy,
  onSubmit: (String, String, String) -> Unit,
  onDismiss: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var name by remember { mutableStateOf("") }
  var skills by remember { mutableStateOf("") }
  var quote by remember { mutableStateOf("") }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = colors.surface,
    contentColor = colors.text,
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 16.dp)
          .padding(bottom = 20.dp)
          .navigationBarsPadding(),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      SheetHeader(title = copy.addHomeyTitle, onDismiss = onDismiss)

      OutlinedTextField(
        value = name,
        onValueChange = { name = it },
        label = { Text(copy.labelNickname) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_homey_name"),
      )
      OutlinedTextField(
        value = skills,
        onValueChange = { skills = it },
        label = { Text(copy.labelSkills) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_homey_skills"),
      )
      OutlinedTextField(
        value = quote,
        onValueChange = { quote = it },
        label = { Text(copy.labelNote) },
        minLines = 2,
        maxLines = 4,
        modifier = Modifier.fillMaxWidth().testTag("add_homey_quote"),
      )

      Button(
        onClick = {
          if (name.isNotBlank() && skills.isNotBlank() && quote.isNotBlank()) {
            onSubmit(name, skills, quote)
          }
        },
        enabled = name.isNotBlank() && skills.isNotBlank() && quote.isNotBlank(),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colors.teal),
        modifier = Modifier.fillMaxWidth().testTag("submit_add_homey"),
      ) {
        Text(copy.joinPeersLabel, style = MaterialTheme.typography.labelLarge)
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostEventBottomSheet(
  copy: AppCopy,
  onSubmit: (String, String, String) -> Unit,
  onDismiss: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var title by remember { mutableStateOf("") }
  var whenAndWhere by remember { mutableStateOf("") }
  var details by remember { mutableStateOf("") }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = colors.surface,
    contentColor = colors.text,
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 16.dp)
          .padding(bottom = 20.dp)
          .navigationBarsPadding(),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      SheetHeader(title = copy.addEventTitle, onDismiss = onDismiss)

      OutlinedTextField(
        value = title,
        onValueChange = { title = it },
        label = { Text(copy.labelEventTitle) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_event_title"),
      )
      OutlinedTextField(
        value = whenAndWhere,
        onValueChange = { whenAndWhere = it },
        label = { Text(copy.labelWhenWhere) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("add_event_where"),
      )
      OutlinedTextField(
        value = details,
        onValueChange = { details = it },
        label = { Text(copy.labelDetails) },
        minLines = 2,
        maxLines = 4,
        modifier = Modifier.fillMaxWidth().testTag("add_event_details"),
      )

      Button(
        onClick = {
          if (title.isNotBlank() && whenAndWhere.isNotBlank() && details.isNotBlank()) {
            onSubmit(title, whenAndWhere, details)
          }
        },
        enabled = title.isNotBlank() && whenAndWhere.isNotBlank() && details.isNotBlank(),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
        modifier = Modifier.fillMaxWidth().testTag("submit_add_event"),
      ) {
        Text(copy.postEventSubmitLabel, style = MaterialTheme.typography.labelLarge)
      }
    }
  }
}

@Composable
private fun SheetHeader(title: String, onDismiss: () -> Unit) {
  val colors = HomeyTheme.colors
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.ExtraBold,
      color = colors.text,
    )
    IconButton(onClick = onDismiss) {
      Icon(
        imageVector = Icons.Filled.Close,
        contentDescription = "Close",
        tint = colors.muted,
      )
    }
  }
}
