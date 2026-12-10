package net.aucutt.emp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import net.aucutt.emp.data.QViewModel
import net.aucutt.emp.data.Question
import net.aucutt.emp.ui.theme.EMPTheme

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EMPTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   Empower( modifier = Modifier
                       .padding(innerPadding)
                       .padding(all = 16.dp,))
                }
            }
        }
    }


}



@Composable
fun Empower(
    modifier: Modifier = Modifier,
    viewModel: QViewModel = viewModel()
) {
    var question by remember { mutableStateOf("") }
    var isAnswerTextExtended by remember { mutableStateOf(false) }
    var qa: Question  = viewModel.getQA()

    Column(
        modifier = modifier.padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(
                onClick = {
                    qa = viewModel.getQA()
                    question = qa.question
                    isAnswerTextExtended = false
                }
            ) {
                Text("Hit me")
            }
        }
        Row {
            Text(text = question)
        }
        Column(
            modifier = Modifier
                .clickable { isAnswerTextExtended = !isAnswerTextExtended }
                .animateContentSize() // Smooth height animation
        ) {
            Text(
                text = when(isAnswerTextExtended) {
                    true-> qa.hint
                    false-> "Click for the hint"
                }
            )
        }
    }
}


@Preview
@Composable
fun EmpowerPreview() {
    Empower()
}
