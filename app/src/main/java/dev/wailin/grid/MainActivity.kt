package dev.wailin.grid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.wailin.grid.data.DataSource
import dev.wailin.grid.model.Topic
import dev.wailin.grid.ui.theme.GridTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GridTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TopicsGrid(
                        topics = DataSource
                            .topics
                            .chunked(2)
                            .mapNotNull { chunk ->
                                if (chunk.size == 2) chunk[0] to chunk[1]
                                else null
                            },
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(top = 8.dp, start = 8.dp, end = 8.dp, bottom = 40.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun TopicsGrid(
    topics: List<Pair<Topic, Topic>>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(topics) { (topic1, topic2) ->
            TopicGridItem(topic1, topic2, Modifier.padding(bottom = 8.dp))
        }
    }
}

@Composable
fun TopicGridItem(
    topic1: Topic,
    topic2: Topic,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
    ) {
        TopicCard(topic1, Modifier
            .weight(1f)
            .padding(end = 8.dp))
        TopicCard(topic2, Modifier.weight(1f))
    }
}

@Composable
fun TopicCard(
    topic: Topic,
    modifier: Modifier = Modifier,
) {
    Card(modifier = modifier) {
        Row() {
            Image(
                painter = painterResource(topic.image),
                contentDescription = null,
                modifier = Modifier.size(68.dp),
                contentScale = ContentScale.Crop,
            )

            Column(
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp)
            ) {
                Text(
                    text = stringResource(topic.title),
                    modifier = Modifier.padding(bottom = 8.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_grain),
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .padding(end = 8.dp)
                    )

                    Text(
                        text = topic.count.toString(),
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun TopicCardPreview() {
    TopicCard(
        DataSource.topics.first()
    )
}
