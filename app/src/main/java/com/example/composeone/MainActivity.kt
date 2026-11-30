
package com.example.composeone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            MaterialTheme {

                ContactDetails(
                    contact = Contact(
                        name = "Иван",
                        surname = "Иванович",
                        familyName = "Петров",
                        isFavorite = true,
                        phone = "+7 495 123 45 67",
                        address = "Москва, ул. Ленина, 15",
                        email = "ivan.petrov@mail.ru"
                    )
                )

            }
        }
    }
}



