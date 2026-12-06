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

class ProductosViewModel_mp : ViewModel() {

    private val _empleados = MutableStateFlow<List<Empleado>>(emptyList())
    val empleados: StateFlow<List<Empleado>> = _empleados.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    private var todosLosEmpleados: List<Empleado> = emptyList()

    init {
        cargarEmpleados()
    }

    private fun cargarEmpleados() {
        viewModelScope.launch {
            _cargando.value = true
            delay(800)
            todosLosEmpleados = empleadosDeMuestra
            _empleados.value = todosLosEmpleados
            _cargando.value = false
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        _empleados.value = if (query.isBlank()) {
            todosLosEmpleados
        } else {
            todosLosEmpleados.filter {
                it.nombre.contains(query, ignoreCase = true) ||
                        it.departamento.contains(query, ignoreCase = true)
            }
        }
    }

    fun recargar() { cargarEmpleados() }
}