package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Diversity1
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shower
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AppCopy
import com.example.model.AppLanguage
import com.example.model.CityId
import com.example.model.ResourceCategory
import com.example.model.ResourceSpot
import com.example.model.VoteType
import com.example.ui.components.launchMapsSearch
import com.example.ui.components.launchPhoneDialer
import com.example.ui.theme.HomeyTheme

@Composable
fun ResourcesControlsHeader(
  selectedCity: CityId,
  language: AppLanguage,
  selectedCategory: ResourceCategory,
  searchQuery: String,
  copy: AppCopy,
  onSearchChange: (String) -> Unit,
  onSelectCategory: (ResourceCategory) -> Unit,
  onOpenAddSpot: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val cityLabel = selectedCity.displayLabel(language)

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    OutlinedTextField(
      value = searchQuery,
      onValueChange = onSearchChange,
      placeholder = {
        Text(
          text = copy.searchHint,
          style = MaterialTheme.typography.bodyMedium,
          color = colors.muted,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      },
      leadingIcon = {
        Icon(
          imageVector = Icons.Filled.Search,
          contentDescription = "Search resources",
          tint = colors.muted,
        )
      },
      trailingIcon = {
        if (searchQuery.isNotEmpty()) {
          IconButton(onClick = { onSearchChange("") }) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = "Clear search",
              tint = colors.muted,
            )
          }
        }
      },
      singleLine = true,
      shape = RoundedCornerShape(12.dp),
      colors =
        OutlinedTextFieldDefaults.colors(
          focusedContainerColor = colors.card,
          unfocusedContainerColor = colors.card,
          focusedBorderColor = colors.primary,
          unfocusedBorderColor = colors.border,
          focusedTextColor = colors.text,
          unfocusedTextColor = colors.text,
        ),
      modifier = Modifier.fillMaxWidth().testTag("resource_search_input"),
    )

    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      contentPadding = PaddingValues(end = 8.dp),
    ) {
      items(ResourceCategory.entries, key = { it.key }) { category ->
        val active = category == selectedCategory
        Surface(
          onClick = { onSelectCategory(category) },
          shape = CircleShape,
          color = if (active) colors.primary else colors.card,
          border = BorderStroke(1.dp, if (active) colors.primary else colors.border),
          modifier = Modifier.testTag("filter_chip_${category.key}"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            categoryIcon(category)?.let { icon ->
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (active) Color.White else colors.muted,
                modifier = Modifier.size(14.dp),
              )
              Spacer(modifier = Modifier.width(5.dp))
            }
            Text(
              text = categoryChipTitle(category, copy),
              style = MaterialTheme.typography.labelMedium,
              color = if (active) Color.White else colors.muted,
              fontWeight = FontWeight.SemiBold,
            )
          }
        }
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Text(
        text =
          if (language == AppLanguage.ES) "${copy.resourcesSuffix} en $cityLabel"
          else "$cityLabel ${copy.resourcesSuffix}",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        color = colors.text,
        modifier = Modifier.weight(1f),
      )
      Surface(
        onClick = onOpenAddSpot,
        shape = RoundedCornerShape(8.dp),
        color = colors.primarySoftBg,
        border = BorderStroke(1.dp, colors.primary.copy(alpha = 0.35f)),
        modifier = Modifier.testTag("add_spot_button"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = copy.addSpotBtn,
            tint = colors.primarySoftText,
            modifier = Modifier.size(14.dp),
          )
          Spacer(modifier = Modifier.width(3.dp))
          Text(
            text = copy.addSpotBtn.removePrefix("+ "),
            style = MaterialTheme.typography.labelMedium,
            color = colors.primarySoftText,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
fun ResourceEmptyCard(
  cityLabel: String,
  copy: AppCopy,
  onResetFilters: () -> Unit,
) {
  val colors = HomeyTheme.colors
  val context = LocalContext.current
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.card,
    border = BorderStroke(1.dp, colors.border),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Icon(
        imageVector = Icons.Filled.Search,
        contentDescription = null,
        tint = colors.muted,
        modifier = Modifier.size(32.dp),
      )
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = copy.emptyResourcesHint(cityLabel),
        style = MaterialTheme.typography.bodyMedium,
        color = colors.muted,
        textAlign = TextAlign.Center,
      )
      Spacer(modifier = Modifier.height(12.dp))
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
          onClick = onResetFilters,
          shape = RoundedCornerShape(10.dp),
        ) {
          Text(copy.filterAll)
        }
        Button(
          onClick = { launchPhoneDialer(context, "211") },
          shape = RoundedCornerShape(10.dp),
          colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
        ) {
          Text("211")
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResourceSpotCard(
  spot: ResourceSpot,
  copy: AppCopy,
  isHighlighted: Boolean = false,
  onVote: (ResourceSpot, VoteType) -> Unit,
) {
  val colors = HomeyTheme.colors
  val context = LocalContext.current
  val primaryCategory = spot.categories.firstOrNull() ?: ResourceCategory.FOOD

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.card,
    border =
      BorderStroke(
        width = if (isHighlighted) 2.dp else 1.dp,
        color = if (isHighlighted) colors.primary else colors.border,
      ),
    tonalElevation = if (isHighlighted) 6.dp else 2.dp,
    modifier = Modifier.fillMaxWidth().testTag("resource_card_${spot.id}"),
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Text(
          text = spot.name,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.ExtraBold,
          color = colors.text,
          modifier = Modifier.weight(1f),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Surface(
          shape = CircleShape,
          color = colors.tealSoftBg,
        ) {
          Text(
            text = copy.categoryLabel(primaryCategory),
            style = MaterialTheme.typography.labelSmall,
            color = colors.tealSoftText,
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
          text = spot.address,
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.SemiBold,
          color = colors.text,
        )
      }

      Spacer(modifier = Modifier.height(4.dp))

      Row(verticalAlignment = Alignment.Top) {
        Icon(
          imageVector = Icons.Filled.Schedule,
          contentDescription = null,
          tint = colors.muted,
          modifier = Modifier.size(16.dp).padding(top = 2.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = spot.hoursAndInfo,
          style = MaterialTheme.typography.bodyMedium,
          color = colors.muted,
        )
      }

      if (spot.tags.isNotEmpty()) {
        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          spot.tags.forEachIndexed { index, tag ->
            val highlight = index == 0
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = if (highlight) colors.greenSoftBg else colors.elevated,
              border =
                BorderStroke(
                  1.dp,
                  if (highlight) colors.greenSoftText.copy(alpha = 0.25f) else colors.border,
                ),
            ) {
              Text(
                text = tag,
                style = MaterialTheme.typography.labelSmall,
                color = if (highlight) colors.greenSoftText else colors.muted,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        if (spot.phone.isNotBlank()) {
          Button(
            onClick = { launchPhoneDialer(context, spot.phone) },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
            modifier = Modifier.weight(1f).testTag("call_resource_${spot.id}"),
          ) {
            Icon(
              imageVector = Icons.Filled.Phone,
              contentDescription = null,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
              text = "${copy.callLabel} ${spot.phone}",
              style = MaterialTheme.typography.labelMedium,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        } else {
          OutlinedButton(
            onClick = {},
            enabled = false,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.weight(1f),
          ) {
            Text(copy.noPhoneLabel, style = MaterialTheme.typography.labelMedium)
          }
        }

        OutlinedButton(
          onClick = { launchMapsSearch(context, spot.address) },
          shape = RoundedCornerShape(10.dp),
          border = BorderStroke(1.dp, colors.border),
          contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
          modifier = Modifier.weight(1f).testTag("directions_resource_${spot.id}"),
        ) {
          Icon(
            imageVector = Icons.Filled.Directions,
            contentDescription = null,
            tint = colors.text,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(5.dp))
          Text(
            text = copy.directionsLabel,
            style = MaterialTheme.typography.labelMedium,
            color = colors.text,
            maxLines = 1,
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))
      HorizontalDivider(color = colors.border.copy(alpha = 0.6f))
      Spacer(modifier = Modifier.height(8.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = copy.stillOpenLabel,
          style = MaterialTheme.typography.bodySmall,
          color = colors.muted,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          VoteButton(
            icon = Icons.Filled.ThumbUp,
            count = spot.upvotes,
            isSelected = spot.userVote == VoteType.UP,
            contentDescription = "Confirm open",
            testTag = "vote_up_${spot.id}",
            onClick = { onVote(spot, VoteType.UP) },
          )
          VoteButton(
            icon = Icons.Filled.ThumbDown,
            count = spot.downvotes,
            isSelected = spot.userVote == VoteType.DOWN,
            contentDescription = "Report closed",
            testTag = "vote_down_${spot.id}",
            onClick = { onVote(spot, VoteType.DOWN) },
          )
        }
      }
    }
  }
}

@Composable
private fun VoteButton(
  icon: ImageVector,
  count: Int,
  isSelected: Boolean,
  contentDescription: String,
  testTag: String,
  onClick: () -> Unit,
) {
  val colors = HomeyTheme.colors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(8.dp),
    color = if (isSelected) colors.primarySoftBg else colors.elevated,
    border = BorderStroke(1.dp, if (isSelected) colors.primary else colors.border),
    modifier = Modifier.testTag(testTag),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = contentDescription,
        tint = if (isSelected) colors.primarySoftText else colors.muted,
        modifier = Modifier.size(14.dp),
      )
      Spacer(modifier = Modifier.width(5.dp))
      Text(
        text = count.toString(),
        style = MaterialTheme.typography.labelMedium,
        color = if (isSelected) colors.primarySoftText else colors.text,
      )
    }
  }
}

private fun categoryChipTitle(category: ResourceCategory, copy: AppCopy): String =
  when (category) {
    ResourceCategory.ALL -> copy.filterAll
    ResourceCategory.FOOD -> copy.filterFood
    ResourceCategory.SHELTER -> copy.filterShelter
    ResourceCategory.TRANS_LGBTQ -> copy.filterTrans
    ResourceCategory.HYGIENE -> copy.filterHygiene
    ResourceCategory.PAPERWORK -> copy.filterPaperwork
    ResourceCategory.PETS -> copy.filterPets
    ResourceCategory.WOMEN_YOUTH -> copy.filterWomenYouth
  }

private fun categoryIcon(category: ResourceCategory): ImageVector? =
  when (category) {
    ResourceCategory.ALL -> null
    ResourceCategory.FOOD -> Icons.Filled.Restaurant
    ResourceCategory.SHELTER -> Icons.Filled.Hotel
    ResourceCategory.TRANS_LGBTQ -> Icons.Filled.Favorite
    ResourceCategory.HYGIENE -> Icons.Filled.Shower
    ResourceCategory.PAPERWORK -> Icons.Filled.Badge
    ResourceCategory.PETS -> Icons.Filled.Pets
    ResourceCategory.WOMEN_YOUTH -> Icons.Filled.Diversity1
  }
