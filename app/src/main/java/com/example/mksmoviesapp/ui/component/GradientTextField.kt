package com.example.mksmoviesapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mksmoviesapp.R

@Composable
fun GradientTextField(
    modifier: Modifier = Modifier,
    appValue: MutableState<String>,
//    appErrorMSG: MutableState<String>,
    placeholder: String ,
    labelValue: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    leadingIcon: @Composable (() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .height(60.dp)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        colorResource(R.color.purple_200),
                        colorResource(R.color.blue)
                    )
                ),
                shape = RoundedCornerShape(60.dp)
            )
            .padding(1.dp)
    ) {

            OutlinedTextField(
                value = appValue.value,
                onValueChange = {
                    appValue.value=it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = colorResource(R.color.purple_500),
                        shape = RoundedCornerShape(60.dp)
                    ),

                placeholder = {
                    Text(
                        text = placeholder,
                        color = Color.White,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                singleLine = true,
                textStyle = TextStyle(
                    color = Color.White,
                    textAlign = TextAlign.Center
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    cursorColor = Color.White,
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White
                ),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.None,
                    autoCorrectEnabled = true,
                    keyboardType = keyboardType,
                    imeAction = ImeAction.Next
                ),
                label = {
                    Text(text = labelValue)
                }
            )

//            Text(
//                text = appErrorMSG.value,
//                color = Color.Red,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(4.dp, 4.dp, 0.dp, 0.dp)
//            )
        }

    }

