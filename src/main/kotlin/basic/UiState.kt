package org.sabekur2017.basic

sealed class UiState {
    object Loading : UiState()
    data class Success(val user: User) : UiState()
    data class Error(val error: String) : UiState()
}