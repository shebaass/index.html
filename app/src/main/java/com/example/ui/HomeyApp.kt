package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Support
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Handshake
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material.icons.outlined.Support
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppCopy
import com.example.model.AppTab
import com.example.ui.components.AddResourceBottomSheet
import com.example.ui.components.AmbientMusicBar
import com.example.ui.components.BecomeHomeyBottomSheet
import com.example.ui.components.DailyUpliftCard
import com.example.ui.components.FullscreenWallpaperOverlay
import com.example.ui.components.HomeyTopHeader
import com.example.ui.components.PeerChatBottomSheet
import com.example.ui.components.PostEventBottomSheet
import com.example.ui.components.ResourceMiniMapCard
import com.example.ui.components.SosQuickBar
import com.example.ui.screens.AskAiSection
import com.example.ui.screens.CommunitySection
import com.example.ui.screens.HomeysSection
import com.example.ui.screens.LifelinesSection
import com.example.ui.screens.ResourceEmptyCard
import com.example.ui.screens.ResourceSpotCard
import com.example.ui.screens.ResourcesControlsHeader
import com.example.ui.theme.HomeyTheme
import com.example.ui.theme.HookMeUpHomeyTheme
import kotlinx.coroutines.launch

private data class NavTabItem(
  val tab: AppTab,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeyApp(viewModel: HomeyViewModel = viewModel()) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  val lazyListState = rememberLazyListState()
  val coroutineScope = rememberCoroutineScope()

  HookMeUpHomeyTheme(darkTheme = state.isDarkTheme) {
    val colors = HomeyTheme.colors
    val copy = state.copy

    if (state.activeTab != AppTab.RESOURCES && !state.isWallpaperOpen) {
      BackHandler { viewModel.selectTab(AppTab.RESOURCES) }
    }

    val navItems =
      listOf(
        NavTabItem(
          tab = AppTab.RESOURCES,
          label = copy.navResources,
          selectedIcon = Icons.Filled.LocationOn,
          unselectedIcon = Icons.Outlined.LocationOn,
        ),
        NavTabItem(
          tab = AppTab.ASK_AI,
          label = copy.navAskAi,
          selectedIcon = Icons.Filled.SmartToy,
          unselectedIcon = Icons.Outlined.SmartToy,
        ),
        NavTabItem(
          tab = AppTab.HOMEYS,
          label = copy.navHomeys,
          selectedIcon = Icons.Filled.Handshake,
          unselectedIcon = Icons.Outlined.Handshake,
        ),
        NavTabItem(
          tab = AppTab.COMMUNITY,
          label = copy.navCommunity,
          selectedIcon = Icons.Filled.Campaign,
          unselectedIcon = Icons.Outlined.Campaign,
        ),
        NavTabItem(
          tab = AppTab.LIFELINES,
          label = copy.navLifelines,
          selectedIcon = Icons.Filled.Support,
          unselectedIcon = Icons.Outlined.Support,
        ),
      )

    BoxWithConstraints(
      modifier = Modifier.fillMaxSize().background(colors.background)
    ) {
      val useNavigationRail = maxWidth >= 600.dp

      Row(modifier = Modifier.fillMaxSize()) {
        if (useNavigationRail) {
          HomeyNavigationRail(
            navItems = navItems,
            activeTab = state.activeTab,
            onSelectTab = viewModel::selectTab,
          )
        }

        Scaffold(
          containerColor = Color.Transparent,
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          bottomBar = {
            if (!useNavigationRail) {
              HomeyBottomNavBar(
                navItems = navItems,
                activeTab = state.activeTab,
                onSelectTab = viewModel::selectTab,
              )
            }
          },
          modifier = Modifier.weight(1f),
        ) { innerPadding ->
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.radialGradient(
                    colors =
                      listOf(
                        colors.primary.copy(alpha = if (colors.isDark) 0.10f else 0.05f),
                        Color.Transparent,
                      ),
                    radius = 900f,
                  )
                )
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
          ) {
            Column(
              modifier = Modifier.fillMaxSize().widthIn(max = 620.dp)
            ) {
              HomeyTopHeader(
                selectedCity = state.selectedCity,
                language = state.language,
                isDarkTheme = state.isDarkTheme,
                copy = copy,
                onSelectCity = viewModel::selectCity,
                onToggleLanguage = viewModel::toggleLanguage,
                onToggleTheme = viewModel::toggleTheme,
              )

              LazyColumn(
                state = lazyListState,
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                item(key = "uplift_card") {
                  DailyUpliftCard(
                    quote = state.currentQuote,
                    language = state.language,
                    copy = copy,
                    onNextQuote = viewModel::nextQuote,
                    onOpenFullscreen = { viewModel.setWallpaperOpen(true) },
                  )
                }

                item(key = "music_bar") {
                  AmbientMusicBar(
                    isPlaying = state.isMusicPlaying,
                    vibe = state.ambientVibe,
                    volume = state.musicVolume,
                    copy = copy,
                    onTogglePlay = viewModel::toggleMusic,
                    onSelectVibe = viewModel::selectVibe,
                    onVolumeChange = viewModel::updateMusicVolume,
                  )
                }

                item(key = "sos_bar") {
                  SosQuickBar(cityMetadata = state.cityMetadata, language = state.language)
                }

                if (state.activeTab == AppTab.RESOURCES) {
                  stickyHeader(key = "persistent_mini_map") {
                    Box(
                      modifier =
                        Modifier.fillMaxWidth()
                          .background(colors.background)
                          .padding(bottom = 4.dp)
                    ) {
                      ResourceMiniMapCard(
                        selectedCity = state.selectedCity,
                        language = state.language,
                        pins = state.mapPins,
                        selectedPinId = state.selectedMapPinId,
                        isExpanded = state.isMapExpanded,
                        isMinimized = state.isMapMinimized,
                        copy = copy,
                        onSelectPin = viewModel::selectMapPin,
                        onToggleExpanded = viewModel::toggleMapExpanded,
                        onToggleMinimized = viewModel::toggleMapMinimized,
                        onJumpToResourceCard = { spotId ->
                          val idxInResources =
                            state.filteredResources.indexOfFirst { it.id == spotId }
                          if (idxInResources >= 0) {
                            // 0=uplift, 1=music, 2=sos, 3=stickyHeader, 4=controlsHeader, 5+=cards
                            val targetListIndex = 5 + idxInResources
                            coroutineScope.launch {
                              lazyListState.animateScrollToItem(targetListIndex)
                            }
                          }
                        },
                      )
                    }
                  }

                  item(key = "resources_controls") {
                    ResourcesControlsHeader(
                      selectedCity = state.selectedCity,
                      language = state.language,
                      selectedCategory = state.selectedCategory,
                      searchQuery = state.searchQuery,
                      copy = copy,
                      onSearchChange = viewModel::updateSearchQuery,
                      onSelectCategory = viewModel::selectCategory,
                      onOpenAddSpot = { viewModel.setAddResourceOpen(true) },
                    )
                  }

                  if (state.filteredResources.isEmpty()) {
                    item(key = "resources_empty") {
                      ResourceEmptyCard(
                        cityLabel = state.selectedCity.displayLabel(state.language),
                        copy = copy,
                        onResetFilters = {
                          viewModel.selectCategory(com.example.model.ResourceCategory.ALL)
                          viewModel.updateSearchQuery("")
                        },
                      )
                    }
                  } else {
                    items(state.filteredResources, key = { it.id }) { spot ->
                      ResourceSpotCard(
                        spot = spot,
                        copy = copy,
                        isHighlighted = spot.id == state.selectedMapPinId,
                        onVote = viewModel::voteResource,
                      )
                    }
                  }

                  item(key = "resources_bottom_spacer") {
                    Spacer(modifier = Modifier.height(16.dp))
                  }
                } else {
                  item(key = "active_tab_content") {
                    Crossfade(targetState = state.activeTab, label = "tabCrossfade") { tab ->
                      when (tab) {
                        AppTab.RESOURCES -> Unit

                        AppTab.ASK_AI ->
                          AskAiSection(
                            messages = state.aiMessages,
                            copy = copy,
                            onSendQuery = viewModel::sendAiQuery,
                            onNavigateTab = viewModel::selectTab,
                          )

                        AppTab.HOMEYS ->
                          HomeysSection(
                            selectedCity = state.selectedCity,
                            language = state.language,
                            homeys = state.homeys,
                            copy = copy,
                            onOpenChat = viewModel::openChat,
                            onOpenBecomeHomey = { viewModel.setAddHomeyOpen(true) },
                          )

                        AppTab.COMMUNITY ->
                          CommunitySection(
                            selectedCity = state.selectedCity,
                            language = state.language,
                            events = state.events,
                            copy = copy,
                            onToggleRsvp = viewModel::toggleEventRsvp,
                            onOpenPostEvent = { viewModel.setAddEventOpen(true) },
                          )

                        AppTab.LIFELINES ->
                          LifelinesSection(
                            selectedCity = state.selectedCity,
                            language = state.language,
                            cityMetadata = state.cityMetadata,
                            copy = copy,
                          )
                      }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                  }
                }
              }
            }
          }
        }
      }

      if (state.isWallpaperOpen) {
        FullscreenWallpaperOverlay(
          quote = state.currentQuote,
          language = state.language,
          isMusicPlaying = state.isMusicPlaying,
          copy = copy,
          onNextQuote = viewModel::nextQuote,
          onToggleMusic = viewModel::toggleMusic,
          onClose = { viewModel.setWallpaperOpen(false) },
        )
      }

      state.activeChatHomey?.let { homey ->
        PeerChatBottomSheet(
          homey = homey,
          messages = state.activeChatMessages,
          copy = copy,
          onSendMessage = viewModel::sendPeerMessage,
          onDismiss = viewModel::closeChat,
        )
      }

      if (state.showAddResourceSheet) {
        AddResourceBottomSheet(
          copy = copy,
          onSubmit = viewModel::addResource,
          onDismiss = { viewModel.setAddResourceOpen(false) },
        )
      }

      if (state.showAddHomeySheet) {
        BecomeHomeyBottomSheet(
          copy = copy,
          onSubmit = viewModel::addHomey,
          onDismiss = { viewModel.setAddHomeyOpen(false) },
        )
      }

      if (state.showAddEventSheet) {
        PostEventBottomSheet(
          copy = copy,
          onSubmit = viewModel::addEvent,
          onDismiss = { viewModel.setAddEventOpen(false) },
        )
      }
    }
  }
}

@Composable
private fun HomeyBottomNavBar(
  navItems: List<NavTabItem>,
  activeTab: AppTab,
  onSelectTab: (AppTab) -> Unit,
) {
  val colors = HomeyTheme.colors
  NavigationBar(
    containerColor = colors.navBackground,
    contentColor = colors.text,
    windowInsets = WindowInsets.navigationBars,
  ) {
    navItems.forEach { item ->
      val selected = item.tab == activeTab
      NavigationBarItem(
        selected = selected,
        onClick = { onSelectTab(item.tab) },
        icon = {
          Icon(
            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
            contentDescription = item.label,
          )
        },
        label = {
          Text(
            text = item.label,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        },
        colors =
          NavigationBarItemDefaults.colors(
            selectedIconColor = colors.primary,
            selectedTextColor = colors.primary,
            indicatorColor = colors.primarySoftBg,
            unselectedIconColor = colors.muted,
            unselectedTextColor = colors.muted,
          ),
        modifier = Modifier.testTag("nav_tab_${item.tab.name.lowercase()}"),
      )
    }
  }
}

@Composable
private fun HomeyNavigationRail(
  navItems: List<NavTabItem>,
  activeTab: AppTab,
  onSelectTab: (AppTab) -> Unit,
) {
  val colors = HomeyTheme.colors
  NavigationRail(
    containerColor = colors.navBackground,
    contentColor = colors.text,
    modifier = Modifier.fillMaxHeight().statusBarsPadding(),
  ) {
    Spacer(modifier = Modifier.height(12.dp))
    navItems.forEach { item ->
      val selected = item.tab == activeTab
      NavigationRailItem(
        selected = selected,
        onClick = { onSelectTab(item.tab) },
        icon = {
          Icon(
            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
            contentDescription = item.label,
          )
        },
        label = {
          Text(
            text = item.label,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        },
        colors =
          NavigationRailItemDefaults.colors(
            selectedIconColor = colors.primary,
            selectedTextColor = colors.primary,
            indicatorColor = colors.primarySoftBg,
            unselectedIconColor = colors.muted,
            unselectedTextColor = colors.muted,
          ),
        modifier = Modifier.testTag("rail_tab_${item.tab.name.lowercase()}"),
      )
    }
  }
}
