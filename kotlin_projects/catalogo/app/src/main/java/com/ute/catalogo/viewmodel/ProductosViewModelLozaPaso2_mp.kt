package com.ute.catalogo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.Empleado
import com.ute.catalogo.model.empleadosDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState_mp<out T> {
    object Loading : UiState_mp<Nothing>()
    data class Success<T>(val data: T) : UiState_mp<T>()
    data class Error(val message: String) : UiState_mp<Nothing>()
}

class ProductosViewModelLozaPaso2_mp : ViewModel() {

    private val _uiState = MutableStateFlow<UiState_mp<List<Empleado>>>(UiState_mp.Loading)
    val uiState: StateFlow<UiState_mp<List<Empleado>>> = _uiState.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private var todosLosEmpleados: List<Empleado> = emptyList()

    init { cargarEmpleados() }

    fun cargarEmpleados(simularError: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = UiState_mp.Loading
            delay(800)

            if (simularError) {
                _uiState.value = UiState_mp.Error("Error de conexión (simulado)")
                return@launch
            }

            try {
                todosLosEmpleados = empleadosDeMuestra
                _uiState.value = UiState_mp.Success(todosLosEmpleados)
            } catch (e: Exception) {
                _uiState.value = UiState_mp.Error(e.message ?: "Error desconocido")
            }
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        val actual = _uiState.value
        if (actual is UiState_mp.Success) {
            _uiState.value = UiState_mp.Success(
                if (query.isBlank()) todosLosEmpleados
                else todosLosEmpleados.filter {
                    it.nombre.contains(query, ignoreCase = true) ||
                            it.departamento.contains(query, ignoreCase = true)
                }
            )
        }
    }

    fun recargar() { cargarEmpleados() }
}