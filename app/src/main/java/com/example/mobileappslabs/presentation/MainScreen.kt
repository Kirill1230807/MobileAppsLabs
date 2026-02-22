package com.example.mobileappslabs.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobileappslabs.R
import kotlinx.coroutines.delay

@Preview(showSystemUi = true)
@Composable
fun MainScreen() {

    var isLoading by remember { mutableStateOf(true) }
    var colorState by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(2000)
        isLoading = false
    }

    val text =
        "Чернівецький національний університет імені Юрія Федьковича — один із найвідоміших закладів вищої освіти України, що поєднує багату історію, архітектурну унікальність і сучасний підхід до навчання. Університет розташований у місті Чернівці — культурному центрі Буковини, який славиться своєю багатонаціональною спадщиною та атмосферою європейського міста.\n" +
                "\n" +
                "Головний корпус університету — це колишня Резиденція митрополитів Буковини і Далмації, яка вражає своєю архітектурою, черепичними дахами та внутрішніми двориками. Цей комплекс входить до списку Світової спадщини ЮНЕСКО, що підкреслює його історичну та культурну цінність.\n" +
                "\n" +
                "Університет пропонує широкий спектр спеціальностей: від філології, історії та права до комп’ютерних наук, міжнародних відносин і природничих дисциплін. Тут активно розвивається наукова діяльність, працюють студентські наукові товариства, проводяться конференції та міжнародні обміни. Студенти мають можливість брати участь у програмах академічної мобільності, співпрацювати з європейськими партнерами та реалізовувати власні проєкти.\n" +
                "\n" +
                "Окрім навчання, університет є осередком культурного життя міста. Тут регулярно відбуваються мистецькі заходи, фестивалі, дебати та благодійні ініціативи. Атмосфера старовинних аудиторій, просторих коридорів і зелених дворів створює особливий настрій, який надихає на розвиток і творчість.\n" +
                "\n" +
                "Сьогодні Чернівецький національний університет імені Юрія Федьковича продовжує зберігати традиції та водночас впроваджувати сучасні освітні технології, готуючи фахівців для різних сфер суспільства."

    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                Image(
                    painter = painterResource(R.drawable.chnu_photo),
                    contentDescription = "Фото університету"
                )
                Spacer(modifier = Modifier.height(16.dp))
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(
                        text = text,
                        fontSize = 17.sp,
                        color = if (colorState) Color.Black else Color.Blue
                    )
                    Spacer(Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Button(onClick = { }) {
                            Text("Назад")
                        }
                        Spacer(modifier = Modifier.width(120.dp))
                        Button(onClick = { colorState = !colorState }) {
                            Text("Далі")
                        }
                    }
                }
            }
        }
    }
}