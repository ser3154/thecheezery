package servando.contreras.thecheezery_servandocontrerasjimenez.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import servando.contreras.thecheezery_servandocontrerasjimenez.R
import servando.contreras.thecheezery_servandocontrerasjimenez.ui.theme.*

@Composable
fun MenuScreen(
    onHotDrinks: () -> Unit,
    onColdDrinks: () -> Unit,
    onSalties: () -> Unit,
    onSweets: () -> Unit,
    onCombos: () -> Unit,
    onAddProduct: () -> Unit
) {
    val firstGradient = Brush.verticalGradient(listOf(Brighter_Pink, Pinky))
    val secondGradient = Brush.verticalGradient(listOf(Pinky, Less_Purple))
    val thirdGradient = Brush.verticalGradient(listOf(Less_Purple, Very_purple))

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.grupo_2),
            contentDescription = "Logo",
            modifier = Modifier
                .fillMaxWidth(1.0f)
                .padding(16.dp)
        )

        Row(modifier = Modifier.fillMaxWidth().height(100.dp)) {
            MenuButton(
                text = "Hot drinks",
                gradient = firstGradient,
                modifier = Modifier.weight(1.0f),
                onClick = onHotDrinks
            )
            MenuButton(
                text = "Cold drinks",
                gradient = firstGradient,
                modifier = Modifier.weight(1f),
                onClick = onColdDrinks
            )
        }

        Row(modifier = Modifier.fillMaxWidth().height(100.dp)) {
            MenuButton(
                text = "Salties",
                gradient = secondGradient,
                modifier = Modifier.weight(1f),
                onClick = onSalties
            )
            MenuButton(
                text = "Sweets",
                gradient = secondGradient,
                modifier = Modifier.weight(1f),
                onClick = onSweets
            )
        }

        Row(modifier = Modifier.fillMaxWidth().height(100.dp)) {
            MenuButton(
                text = "Combos",
                gradient = thirdGradient,
                modifier = Modifier.weight(1f),
                onClick = onCombos
            )
            MenuButton(
                text = "Add new product",
                gradient = thirdGradient,
                modifier = Modifier.weight(1f),
                onClick = onAddProduct
            )
        }
    }
}

@Composable
fun MenuButton(
    text: String,
    gradient: Brush,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier.fillMaxHeight()
            .background(gradient)
            .padding(1.dp).clickable{onClick()},
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    MenuScreen(
        onHotDrinks = {},
        onColdDrinks = {},
        onSalties = {},
        onSweets = {},
        onCombos = {},
        onAddProduct = {}
    )
}