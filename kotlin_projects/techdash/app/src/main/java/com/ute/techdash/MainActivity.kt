package com.ute.techdash

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ute.techdash.ui.multimedia.PantallaCamara
import com.ute.techdash.ui.theme.TechdashTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.ute.techdash.ui.multimedia.PantallaMultimedia
import com.ute.techdash.ui.hardware.gps.PantallaGPS
import com.ute.techdash.ui.hardware.sensores.PantallaSensores
import com.ute.techdash.ui.hardware.red.BannerConectividad
import com.ute.techdash.ui.hardware.red.ConectividadRepository
import com.ute.techdash.ui.hardware.DashboardHardware
import com.ute.techdash.ui.hardware.PantallaMenu
import com.ute.techdash.ui.TechDashNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechdashTheme {
                PantallaCamara(
                    onFotoTomada = { uri -> Log.d("TechDash", "Foto guardada: $uri") },
                    onCerrar     = {}
                )
                //val context = LocalContext.current
                //val repositorioRed = remember { ConectividadRepository(context) }
                //Column {
                    //BannerConectividad(repositorioRed)
                    //PantallaSensores()
                //val navController = rememberNavController()
               // NavHost(navController = navController, startDestination = "menu") {
                  //  composable("menu")      { PantallaMenu(navController) }
                   // composable("gps")       { PantallaGPS() }
                   // composable("sensores")  { PantallaSensores() }
                    //composable("dashboard") { DashboardHardware() }
                }
            }

            // PantallaMultimedia()
            // PantallaGPS()
            // PantallaSensores()
            //TechDashNavGraph()


        }
    }