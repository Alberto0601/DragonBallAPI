package es.pmdm.apidragonball.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.pmdm.apidragonball.data.model.Character
import es.pmdm.apidragonball.data.repository.CharacterRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Los tres estados posibles de la pantalla
sealed interface DragonBallUiState {
    data object Cargando : DragonBallUiState
    data class Exito(val personajes: List<Character>) : DragonBallUiState
    data class Error(val mensaje: String) : DragonBallUiState
}

class DragonBallViewModel : ViewModel() {

    private val repository = CharacterRepository()

    private val _uiState = MutableStateFlow<DragonBallUiState>(DragonBallUiState.Cargando)
    val uiState: StateFlow<DragonBallUiState> = _uiState.asStateFlow()

    init {
        cargarPersonajes()
    }

    fun cargarPersonajes() {
        viewModelScope.launch {
            _uiState.value = DragonBallUiState.Cargando
            _uiState.value = try {
                DragonBallUiState.Exito(repository.getPosts().items)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DragonBallUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}
