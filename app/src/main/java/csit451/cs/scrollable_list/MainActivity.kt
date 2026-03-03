package csit451.cs.scrollable_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import csit451.cs.scrollable_list.ui.theme.Scrollable_listTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scrollable_listTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Main_Screen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class Thing(
    val image: Int,
    val name: String
)


@Composable
fun ThingCard(thingMember: Thing) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Image(
            painter = painterResource(thingMember.image),
            contentDescription = thingMember.name,
            modifier = Modifier
                .size(350.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(thingMember.name, style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Composable
fun ThingList(facultyMember: List<Thing>) {
    LazyColumn {
        items(facultyMember) { member ->
            ThingCard(member)
        }
    }
}

// Main Composable that is displayed on screen
@Composable
fun Main_Screen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(top = 5.dp)
    ) {
        ThingList(facultyMember = DataProvider.facultyMembers)
    }
}




