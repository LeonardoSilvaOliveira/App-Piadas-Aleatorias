package br.com.leonardoSilvaOliveira.appiadas

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.leonardoSilvaOliveira.appiadas.ui.theme.AppIadasTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppIadasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppIadasScrren(Modifier.padding(innerPadding))

                }
            }
        }
    }
}

@Composable
fun AppIadasScrren(modifier: Modifier = Modifier){

    val jokes = listOf(
        "Por que a aranha é o animal mais carente do mundo?\nPorque ela é um aracneedyou.",
        "Por que o pinheiro não se perde na floresta?\nPorque ele tem uma pinha.",
        "O que um pagodeiro foi fazer na igreja?\nFoi cantar Pá GOD",
        "Por que o Napoleão era chamado sempre para festas?\nPorque ele era BOM NA PARY.",
        "Qual o rei dos queijo?\n Né o ReiQueijão.",
        "Por que a velinha não usa relogio?\nPorque ela é SemOra."
    )

    var jokerSelected by remember {
        mutableStateOf("Aqui será exibida a piada")
    }

    fun tellJoker(){
        val numberSelected =
            Random.nextInt(jokes.size)
        jokerSelected = jokes[numberSelected]
    }
    Box(modifier = modifier.fillMaxSize() ){

        Image(
            painter = painterResource(id = R.drawable.background_joker),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop

        )
        Column(
            Modifier
                .fillMaxSize()
                .padding(16.dp), Arrangement.Center, Alignment.CenterHorizontally
        ) {
            Text(
                text = jokerSelected,
                fontSize = 24.sp,
                fontStyle = FontStyle.Italic,
                color = Color(0xFFFFA726),
                textAlign = TextAlign.Center,
                lineHeight = 30.sp

            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Button(
                onClick = {tellJoker()},
                modifier.fillMaxWidth(),
                contentPadding = PaddingValues(vertical = 16.dp),
            ) {
                Text(text = "Nova Piada")
            }
        }//Column
    }//Box
}

@Preview(showBackground = true)
@Composable
fun AppIadasScrrenPreview(){
    AppIadasTheme(){
        AppIadasScrren()
    }
}