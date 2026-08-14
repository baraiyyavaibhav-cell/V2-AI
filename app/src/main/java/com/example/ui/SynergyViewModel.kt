package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.AiPersonaState
import com.example.data.model.OrchestrationResult
import com.example.data.model.PersonaMode
import com.example.data.network.GeminiOrchestratorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

sealed interface SynergyUiState {
    object Idle : SynergyUiState
    object Loading : SynergyUiState
    data class Success(val result: OrchestrationResult) : SynergyUiState
    data class Error(val message: String) : SynergyUiState
}

class SynergyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GeminiOrchestratorRepository(application)

    private val _uiState = MutableStateFlow<SynergyUiState>(SynergyUiState.Idle)
    val uiState: StateFlow<SynergyUiState> = _uiState.asStateFlow()

    private val _personas = MutableStateFlow<List<AiPersonaState>>(
        PersonaMode.values().map { mode ->
            AiPersonaState(mode = mode, isActive = true)
        }
    )
    val personas: StateFlow<List<AiPersonaState>> = _personas.asStateFlow()

    private val _history = MutableStateFlow<List<OrchestrationResult>>(emptyList())
    val history: StateFlow<List<OrchestrationResult>> = _history.asStateFlow()

    private val _favorites = MutableStateFlow<List<OrchestrationResult>>(emptyList())
    val favorites: StateFlow<List<OrchestrationResult>> = _favorites.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedTab = MutableStateFlow(0) // 0: Orchestrate Studio, 1: AI Personas, 2: Prompt Lab, 3: History
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    init {
        loadPersonaConfigs()
        loadHistory()
        loadFavorites()
    }

    private fun loadPersonaConfigs() {
        viewModelScope.launch {
            repository.getAllPersonaConfigs().collectLatest { savedConfigs ->
                if (savedConfigs.isNotEmpty()) {
                    val configMap = savedConfigs.associateBy { it.modeKey }
                    _personas.value = PersonaMode.values().map { mode ->
                        val saved = configMap[mode.key]
                        if (saved != null) {
                            AiPersonaState(
                                mode = mode,
                                isActive = saved.isActive,
                                temperature = saved.temperature,
                                customPrompt = saved.customPrompt
                            )
                        } else {
                            AiPersonaState(mode = mode, isActive = true)
                        }
                    }
                }
            }
        }
    }

    private fun savePersonaConfigToDb(persona: AiPersonaState) {
        viewModelScope.launch {
            repository.savePersonaConfig(
                com.example.data.db.PersonaConfigEntity(
                    modeKey = persona.mode.key,
                    isActive = persona.isActive,
                    temperature = persona.temperature,
                    customPrompt = persona.customPrompt
                )
            )
        }
    }

    fun setSelectedTab(tabIndex: Int) {
        _selectedTab.value = tabIndex
    }

    fun togglePersona(modeKey: String) {
        val updated = _personas.value.map { persona ->
            if (persona.mode.key == modeKey) {
                val newPersona = persona.copy(isActive = !persona.isActive)
                savePersonaConfigToDb(newPersona)
                newPersona
            } else {
                persona
            }
        }
        _personas.value = updated
    }

    fun updatePersonaTemperature(modeKey: String, temp: Float) {
        val updated = _personas.value.map { persona ->
            if (persona.mode.key == modeKey) {
                val newPersona = persona.copy(temperature = temp)
                savePersonaConfigToDb(newPersona)
                newPersona
            } else {
                persona
            }
        }
        _personas.value = updated
    }

    fun updatePersonaCustomPrompt(modeKey: String, prompt: String) {
        val updated = _personas.value.map { persona ->
            if (persona.mode.key == modeKey) {
                val newPersona = persona.copy(customPrompt = prompt)
                savePersonaConfigToDb(newPersona)
                newPersona
            } else {
                persona
            }
        }
        _personas.value = updated
    }

    fun orchestrate(queryText: String) {
        if (queryText.isBlank()) return

        val activeModes = _personas.value.filter { it.isActive }.map { it.mode }
        val modesToUse = if (activeModes.isEmpty()) PersonaMode.values().toList() else activeModes

        viewModelScope.launch {
            _uiState.value = SynergyUiState.Loading
            try {
                val result = repository.orchestrateQuery(queryText, modesToUse)
                repository.saveConversationThread(
                    title = queryText.take(30),
                    initialQuery = queryText,
                    activePersonaKeys = modesToUse.map { it.key }
                )
                _uiState.value = SynergyUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = SynergyUiState.Error(e.message ?: "Orchestration failed")
            }
        }
    }

    fun toggleFavorite(result: OrchestrationResult) {
        viewModelScope.launch {
            repository.toggleFavorite(result)
            // If current result matches, update state
            if (_uiState.value is SynergyUiState.Success) {
                val current = (_uiState.value as SynergyUiState.Success).result
                if (current.id == result.id) {
                    _uiState.value = SynergyUiState.Success(current.copy(isFavorite = !current.isFavorite))
                }
            }
        }
    }

    fun deleteHistoryItem(result: OrchestrationResult) {
        viewModelScope.launch {
            repository.deleteOrchestration(result)
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            if (query.isBlank()) {
                loadHistory()
            } else {
                repository.searchOrchestrations(query).collectLatest { results ->
                    _history.value = results
                }
            }
        }
    }

    private fun loadHistory() {
        viewModelScope.launch {
            repository.getAllOrchestrations().collectLatest { list ->
                _history.value = list
            }
        }
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            repository.getFavoriteOrchestrations().collectLatest { list ->
                _favorites.value = list
            }
        }
    }
}
