package com.duoc.dsy1105.ui

import androidx.activity.ComponentActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.duoc.dsy1105.ui.components.BarraBusqueda
import org.junit.Rule
import org.junit.Test

class CatalogoScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun barra_de_busqueda_debe_aparecer_en_pantalla() {

        composeRule.setContent {
            MaterialTheme {
                BarraBusqueda(
                    texto = "",
                    onTextoChange = {},
                    etiqueta = "Buscar eventos"
                )
            }
        }

        composeRule.onNodeWithText("Buscar eventos")
            .assertIsDisplayed()
    }
}