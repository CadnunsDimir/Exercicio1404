package io.github.cadnunsdimir.android.exercicio1404.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Form(onSubmit: (url: String)-> Unit){
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        var url by remember { mutableStateOf("") }
        OutlinedTextField(
            value = url,
            label = {
                Text("url da imagem")
            },
            onValueChange = {url = it}
        )
        Spacer(Modifier.height(10.dp))
        Button({
            if (url.isNotBlank()){
                onSubmit(url)
                url = ""
            }
        }) { Text("Download")}
    }
}