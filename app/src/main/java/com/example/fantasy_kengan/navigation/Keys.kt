package com.example.fantasy_kengan.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable data object Lista : NavKey
@Serializable data object Crear : NavKey
@Serializable data class Detalle(val id: Int) : NavKey
@Serializable data class Editar(val id: Int) : NavKey
