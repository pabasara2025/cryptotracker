package com.example.cryptotracker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cryptotracker.domain.model.Crypto
import com.example.cryptotracker.domain.usecase.GetCryptosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CryptoViewModel @Inject constructor(
    private val getCryptosUseCase: GetCryptosUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CryptoUiState>(CryptoUiState.Loading)
    val uiState: StateFlow<CryptoUiState> = _uiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        loadCryptos()
        refreshCryptos()
    }

    private fun loadCryptos() {
        viewModelScope.launch {
            getCryptosUseCase().collect { cryptos ->
                if (cryptos.isEmpty()) {
                    if (_uiState.value !is CryptoUiState.Error) {
                        _uiState.value = CryptoUiState.Empty
                    }
                } else {
                    _uiState.value = CryptoUiState.Success(cryptos)
                }
            }
        }
    }

    fun refreshCryptos() {
        viewModelScope.launch {
            _isRefreshing.value = true
            getCryptosUseCase.refresh()
                .onSuccess {
                    // Data will be automatically updated via Flow
                }
                .onFailure { error ->
                    // Check if we have cached data
                    if (_uiState.value is CryptoUiState.Empty) {
                        _uiState.value = CryptoUiState.Error(
                            error.message ?: "Failed to load data"
                        )
                    }
                }
            _isRefreshing.value = false
        }
    }
}

sealed class CryptoUiState {
    object Loading : CryptoUiState()
    object Empty : CryptoUiState()
    data class Success(val cryptos: List<Crypto>) : CryptoUiState()
    data class Error(val message: String) : CryptoUiState()
}