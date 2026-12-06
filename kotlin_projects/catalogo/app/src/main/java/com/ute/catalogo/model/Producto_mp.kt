package com.ute.catalogo.model

data class Empleado(
    val id: Int,
    val nombre: String,
    val salario: Double,
    val departamento: String,
    val diasVacaciones: Int,
    val activo: Boolean = true
)

data class EmpleadoApi(
    val id: Int,
    val full_name: String,
    val slug: String,
    val salary: String,
    val vacation_days: Int,
    val is_active: Boolean,
    val url_photo: String,
    val department_name: String
)

data class PaginatedResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<EmpleadoApi>
)

val empleadosDeMuestra = listOf(
    Empleado(1, "Ana Pérez", 1200.00, "Sistemas", 15),
    Empleado(2, "Luis Mora", 950.50, "Contabilidad", 8),
    Empleado(3, "Carla Vega", 800.00, "Recepción", 22, activo = false),
    Empleado(4, "Diego Salazar", 1500.00, "Sistemas", 10),
    Empleado(5, "María Andrade", 1100.75, "Talento Humano", 12),
    Empleado(6, "Pablo Cedeño", 700.00, "Logística", 20),
    Empleado(7, "Sofía Ramos", 1350.00, "Contabilidad", 5),
    Empleado(8, "Jorge Paredes", 650.00, "Mantenimiento", 18),
)