package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AmbientMusicEngine
import com.example.data.AppCopy
import com.example.data.AppStrings
import com.example.data.HomeyRepository
import com.example.data.OfflineAiGuide
import com.example.data.PreferencesRepository
import com.example.data.ResolvedResourcePin
import com.example.data.ResourceGeocoder
import com.example.data.SeedData
import com.example.data.UserPreferences
import com.example.data.local.AppDatabase
import com.example.model.AiMessage
import com.example.model.AmbientVibe
import com.example.model.AppLanguage
import com.example.model.AppTab
import com.example.model.CityId
import com.example.model.CityMetadata
import com.example.model.CommunityEvent
import com.example.model.HomeyProfile
import com.example.model.PeerChatMessage
import com.example.model.ResourceCategory
import com.example.model.ResourceSpot
import com.example.model.UpliftQuote
import com.example.model.VoteType
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeyUiState(
  val selectedCity: CityId = CityId.SF,
  val language: AppLanguage = AppLanguage.EN,
  val isDarkTheme: Boolean = true,
  val activeTab: AppTab = AppTab.RESOURCES,
  val selectedCategory: ResourceCategory = ResourceCategory.ALL,
  val searchQuery: String = "",
  val quoteIndex: Int = 0,
  val isWallpaperOpen: Boolean = false,
  val isMusicPlaying: Boolean = false,
  val ambientVibe: AmbientVibe = AmbientVibe.HORIZON,
  val musicVolume: Float = 0.4f,
  val filteredResources: List<ResourceSpot> = emptyList(),
  val mapPins: List<ResolvedResourcePin> = emptyList(),
  val selectedMapPinId: String? = null,
  val isMapExpanded: Boolean = false,
  val isMapMinimized: Boolean = false,
  val homeys: List<HomeyProfile> = emptyList(),
  val events: List<CommunityEvent> = emptyList(),
  val cityMetadata: CityMetadata = SeedData.cityMetadata.getValue(CityId.SF),
  val aiMessages: List<AiMessage> = emptyList(),
  val activeChatHomey: HomeyProfile? = null,
  val activeChatMessages: List<PeerChatMessage> = emptyList(),
  val showAddResourceSheet: Boolean = false,
  val showAddHomeySheet: Boolean = false,
  val showAddEventSheet: Boolean = false,
) {
  val copy: AppCopy
    get() = AppStrings.forLanguage(language)

  val currentQuote: UpliftQuote
    get() = SeedData.upliftQuotes[quoteIndex.coerceIn(0, SeedData.upliftQuotes.lastIndex)]
}

private data class LocalUiFlags(
  val activeTab: AppTab = AppTab.RESOURCES,
  val selectedCategory: ResourceCategory = ResourceCategory.ALL,
  val searchQuery: String = "",
  val isWallpaperOpen: Boolean = false,
  val isMusicPlaying: Boolean = false,
  val selectedMapPinId: String? = null,
  val isMapExpanded: Boolean = false,
  val isMapMinimized: Boolean = false,
  val activeChatHomey: HomeyProfile? = null,
  val showAddResourceSheet: Boolean = false,
  val showAddHomeySheet: Boolean = false,
  val showAddEventSheet: Boolean = false,
)

class HomeyViewModel(application: Application) : AndroidViewModel(application) {

  private val prefsRepo = PreferencesRepository(application)
  private val repository = HomeyRepository(AppDatabase.getInstance(application).homeyDao())
  private val musicEngine = AmbientMusicEngine()

  private val uiFlags = MutableStateFlow(LocalUiFlags())
  private val aiMessagesFlow = MutableStateFlow<List<AiMessage>?>(null)

  private var latestResourcesByCity: Map<CityId, List<ResourceSpot>> = emptyMap()
  private var latestPrefs: UserPreferences = UserPreferences()

  @OptIn(ExperimentalCoroutinesApi::class)
  private val activeChatFlow: StateFlow<List<PeerChatMessage>> =
    uiFlags
      .flatMapLatest { flags ->
        val homey = flags.activeChatHomey
        if (homey == null) flowOf(emptyList()) else repository.observeChatForHomey(homey.id)
      }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  @OptIn(ExperimentalCoroutinesApi::class)
  private val resolvedCoordinatesFlow: StateFlow<Map<String, ResolvedResourcePin>> =
    combine(prefsRepo.preferencesFlow, repository.allResourcesByCity) { prefs, byCity ->
        byCity[prefs.selectedCity].orEmpty()
      }
      .flatMapLatest { citySpots ->
        kotlinx.coroutines.flow.flow {
          emit(ResourceGeocoder.resolveCoordinates(getApplication(), citySpots))
        }
      }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

  val uiState: StateFlow<HomeyUiState> =
    combine(
        prefsRepo.preferencesFlow,
        repository.allResourcesByCity,
        repository.allHomeysByCity,
        repository.allEventsByCity,
        uiFlags,
        aiMessagesFlow,
        activeChatFlow,
        resolvedCoordinatesFlow,
      ) { args ->
        val prefs = args[0] as UserPreferences
        @Suppress("UNCHECKED_CAST")
        val resourcesByCity = args[1] as Map<CityId, List<ResourceSpot>>
        @Suppress("UNCHECKED_CAST")
        val homeysByCity = args[2] as Map<CityId, List<HomeyProfile>>
        @Suppress("UNCHECKED_CAST")
        val eventsByCity = args[3] as Map<CityId, List<CommunityEvent>>
        val flags = args[4] as LocalUiFlags
        @Suppress("UNCHECKED_CAST")
        val customAiMessages = args[5] as List<AiMessage>?
        @Suppress("UNCHECKED_CAST")
        val chatMessages = args[6] as List<PeerChatMessage>
        @Suppress("UNCHECKED_CAST")
        val resolvedCoords = args[7] as Map<String, ResolvedResourcePin>

        latestPrefs = prefs
        latestResourcesByCity = resourcesByCity

        val cityResources = resourcesByCity[prefs.selectedCity].orEmpty()
        val query = flags.searchQuery.trim().lowercase()
        val filtered =
          cityResources.filter { spot ->
            val catMatch =
              flags.selectedCategory == ResourceCategory.ALL ||
                spot.categories.contains(flags.selectedCategory)
            val termMatch =
              query.isEmpty() ||
                "${spot.name} ${spot.address} ${spot.hoursAndInfo} ${spot.tags.joinToString(" ")}"
                  .lowercase()
                  .contains(query)
            catMatch && termMatch
          }

        val pins =
          filtered.map { spot ->
            resolvedCoords[spot.id]
              ?: ResolvedResourcePin(spot = spot, point = ResourceGeocoder.deriveAddressPoint(spot))
          }
        val activePinId =
          flags.selectedMapPinId?.takeIf { selId -> pins.any { it.spot.id == selId } }

        val resolvedAiMessages =
          customAiMessages
            ?: listOf(OfflineAiGuide.greetingMessage(prefs.selectedCity, prefs.language))

        HomeyUiState(
          selectedCity = prefs.selectedCity,
          language = prefs.language,
          isDarkTheme = prefs.isDarkTheme,
          activeTab = flags.activeTab,
          selectedCategory = flags.selectedCategory,
          searchQuery = flags.searchQuery,
          quoteIndex = prefs.quoteIndex,
          isWallpaperOpen = flags.isWallpaperOpen,
          isMusicPlaying = flags.isMusicPlaying,
          ambientVibe = prefs.ambientVibe,
          musicVolume = prefs.musicVolume,
          filteredResources = filtered,
          mapPins = pins,
          selectedMapPinId = activePinId,
          isMapExpanded = flags.isMapExpanded,
          isMapMinimized = flags.isMapMinimized,
          homeys = homeysByCity[prefs.selectedCity].orEmpty(),
          events = eventsByCity[prefs.selectedCity].orEmpty(),
          cityMetadata = SeedData.cityMetadata.getValue(prefs.selectedCity),
          aiMessages = resolvedAiMessages,
          activeChatHomey = flags.activeChatHomey,
          activeChatMessages = chatMessages,
          showAddResourceSheet = flags.showAddResourceSheet,
          showAddHomeySheet = flags.showAddHomeySheet,
          showAddEventSheet = flags.showAddEventSheet,
        )
      }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeyUiState())

  fun selectCity(city: CityId) {
    uiFlags.update { it.copy(selectedMapPinId = null) }
    viewModelScope.launch { prefsRepo.setCity(city) }
  }

  fun selectMapPin(spotId: String?) {
    uiFlags.update {
      it.copy(
        selectedMapPinId = if (it.selectedMapPinId == spotId) null else spotId,
        isMapMinimized = false,
      )
    }
  }

  fun toggleMapExpanded() {
    uiFlags.update { it.copy(isMapExpanded = !it.isMapExpanded, isMapMinimized = false) }
  }

  fun toggleMapMinimized() {
    uiFlags.update { it.copy(isMapMinimized = !it.isMapMinimized, isMapExpanded = false) }
  }

  fun toggleLanguage() {
    val next = if (latestPrefs.language == AppLanguage.EN) AppLanguage.ES else AppLanguage.EN
    viewModelScope.launch {
      prefsRepo.setLanguage(next)
      aiMessagesFlow.value = listOf(OfflineAiGuide.greetingMessage(latestPrefs.selectedCity, next))
    }
  }

  fun toggleTheme() {
    viewModelScope.launch { prefsRepo.setDarkTheme(!latestPrefs.isDarkTheme) }
  }

  fun selectTab(tab: AppTab) {
    uiFlags.update { it.copy(activeTab = tab) }
  }

  fun selectCategory(category: ResourceCategory) {
    uiFlags.update { it.copy(selectedCategory = category) }
  }

  fun updateSearchQuery(query: String) {
    uiFlags.update { it.copy(searchQuery = query) }
  }

  fun nextQuote() {
    val nextIdx = (latestPrefs.quoteIndex + 1) % SeedData.upliftQuotes.size
    viewModelScope.launch { prefsRepo.setQuoteIndex(nextIdx) }
  }

  fun setWallpaperOpen(open: Boolean) {
    uiFlags.update { it.copy(isWallpaperOpen = open) }
  }

  fun toggleMusic() {
    val nextPlaying = !uiFlags.value.isMusicPlaying
    if (nextPlaying) {
      musicEngine.start(latestPrefs.ambientVibe, latestPrefs.musicVolume)
    } else {
      musicEngine.stop()
    }
    uiFlags.update { it.copy(isMusicPlaying = nextPlaying) }
  }

  fun selectVibe(vibe: AmbientVibe) {
    viewModelScope.launch { prefsRepo.setAmbientVibe(vibe) }
    musicEngine.setVibe(vibe)
  }

  fun updateMusicVolume(volume: Float) {
    val clamped = volume.coerceIn(0.05f, 1.0f)
    musicEngine.setVolume(clamped)
    viewModelScope.launch { prefsRepo.setMusicVolume(clamped) }
  }

  fun voteResource(spot: ResourceSpot, targetVote: VoteType) {
    viewModelScope.launch { repository.voteResource(spot.id, spot.userVote, targetVote) }
  }

  fun toggleEventRsvp(event: CommunityEvent) {
    viewModelScope.launch { repository.toggleEventRsvp(event.id, event.isGoing) }
  }

  fun sendAiQuery(queryText: String) {
    val trimmed = queryText.trim()
    if (trimmed.isEmpty()) return

    val currentList =
      aiMessagesFlow.value
        ?: listOf(OfflineAiGuide.greetingMessage(latestPrefs.selectedCity, latestPrefs.language))
    val userMsg = AiMessage(id = "ai_user_${System.nanoTime()}", isFromUser = true, text = trimmed)
    aiMessagesFlow.value = currentList + userMsg

    viewModelScope.launch {
      delay(160)
      val eval =
        OfflineAiGuide.evaluate(
          query = trimmed,
          currentCity = latestPrefs.selectedCity,
          currentLang = latestPrefs.language,
          allResourcesForAllCities = latestResourcesByCity,
        )
      if (eval.detectedCity != latestPrefs.selectedCity) {
        prefsRepo.setCity(eval.detectedCity)
      }
      aiMessagesFlow.update { existing -> (existing ?: currentList) + eval.replyMessage }
    }
  }

  fun openChat(homey: HomeyProfile) {
    uiFlags.update { it.copy(activeChatHomey = homey) }
    viewModelScope.launch { repository.ensureChatGreeting(homey, latestPrefs.language) }
  }

  fun closeChat() {
    uiFlags.update { it.copy(activeChatHomey = null) }
  }

  fun sendPeerMessage(text: String) {
    val homey = uiFlags.value.activeChatHomey ?: return
    val trimmed = text.trim()
    if (trimmed.isEmpty()) return
    viewModelScope.launch { repository.sendPeerMessage(homey, trimmed) }
  }

  fun setAddResourceOpen(open: Boolean) {
    uiFlags.update { it.copy(showAddResourceSheet = open) }
  }

  fun setAddHomeyOpen(open: Boolean) {
    uiFlags.update { it.copy(showAddHomeySheet = open) }
  }

  fun setAddEventOpen(open: Boolean) {
    uiFlags.update { it.copy(showAddEventSheet = open) }
  }

  fun addResource(
    name: String,
    category: ResourceCategory,
    address: String,
    hoursAndInfo: String,
    phone: String,
  ) {
    viewModelScope.launch {
      repository.addResource(latestPrefs.selectedCity, name, category, address, hoursAndInfo, phone)
      uiFlags.update { it.copy(showAddResourceSheet = false) }
    }
  }

  fun addHomey(name: String, skillsCsv: String, quote: String) {
    viewModelScope.launch {
      repository.addHomey(latestPrefs.selectedCity, name, skillsCsv, quote, latestPrefs.language)
      uiFlags.update { it.copy(showAddHomeySheet = false) }
    }
  }

  fun addEvent(title: String, whenAndWhere: String, details: String) {
    viewModelScope.launch {
      repository.addEvent(latestPrefs.selectedCity, title, whenAndWhere, details)
      uiFlags.update { it.copy(showAddEventSheet = false) }
    }
  }

  override fun onCleared() {
    super.onCleared()
    musicEngine.release()
  }
}
