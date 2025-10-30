package tn.esprit.nascar

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tn.esprit.nascar.models.Event
import tn.esprit.nascar.ui.theme.NascarTheme


@Composable
fun EventsScreen(modifier: Modifier = Modifier) {
    val eventsList = listOf(
        Event(title = stringResource(id = R.string.event1), date = stringResource(id = R.string.eventDate1), image = R.drawable.ic_event1),
        Event(title = stringResource(id = R.string.event2), date = stringResource(id = R.string.eventDate2), image = R.drawable.ic_event2),
        Event(title = stringResource(id = R.string.event3), date = stringResource(id = R.string.eventDate3), image = R.drawable.ic_event3),
        Event(title = stringResource(id = R.string.event4), date = stringResource(id = R.string.eventDate4), image = R.drawable.ic_event4),
        Event(title = stringResource(id = R.string.event1), date = stringResource(id = R.string.eventDate1), image = R.drawable.ic_event1),
        Event(title = stringResource(id = R.string.event2), date = stringResource(id = R.string.eventDate2), image = R.drawable.ic_event2),
        Event(title = stringResource(id = R.string.event3), date = stringResource(id = R.string.eventDate3), image = R.drawable.ic_event3),
        Event(title = stringResource(id = R.string.event4), date = stringResource(id = R.string.eventDate4), image = R.drawable.ic_event4),

        )
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        items(eventsList) { event ->
            EventItem(event.title, event.date, event.image)
        }
    }
}

@Composable
fun EventItem(title: String, date: String, image: Int) {
    Card(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .height(150.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 10.dp)
    ) {
        Row {
            Image(
                painter = painterResource(id = image), contentDescription = "",
                modifier = Modifier
                    .fillMaxWidth(0.3f)
                    .fillMaxHeight()
                    .padding(10.dp),
                contentScale = ContentScale.Fit
            )
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(vertical = 30.dp), verticalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    text = title,
                    textAlign = TextAlign.Center,
                    style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 20.sp)
                )
                Text(
                    text = date,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth(),
                    color = Color.Red,
                    style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp)
                )
            }
        }
    }
}


@Preview
@Composable
fun EventsScreenPreview() {
    NascarTheme {
        EventsScreen()
    }
}