package com.ryckluk.androidstudio_dz_laba8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ryckluk.androidstudio_dz_laba8.data.Datasource
import com.ryckluk.androidstudio_dz_laba8.model.Game
import com.ryckluk.androidstudio_dz_laba8.ui.theme.AndroidstudioDZlaba8Theme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidstudioDZlaba8Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameCatalogApp()
                }
            }
        }
    }
}

@Composable
fun GameCatalogApp() {
    val datasource = Datasource()
    GameList(
        gameList = datasource.loadGameList()
    )
}

@Composable
fun GameList(gameList: List<Game>, modifier: Modifier = Modifier) {

    LazyColumn(modifier = modifier) {
        items(gameList) { game ->
            GameCard(
                game = game,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun GameCard(game: Game, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column {
            Image(

                painter = painterResource(id = game.imageResourceId),
                contentDescription = stringResource(id = game.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(id = game.titleResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(id = game.descriptionResourceId),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GameCardPreview() {
    AndroidstudioDZlaba8Theme {
        GameCard(
            game = Game(
                titleResourceId = R.string.game1,
                descriptionResourceId = R.string.desc1,
                imageResourceId = R.drawable.game1
            )
        )
    }
}