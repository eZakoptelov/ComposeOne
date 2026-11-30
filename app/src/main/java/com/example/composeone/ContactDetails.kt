
package com.example.composeone

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


// Фотография или инициалы контакта
@Composable
fun ContactAvatar(contact: Contact) {

    if (contact.imageRes != null) {

        Image(
            painter = painterResource(id = contact.imageRes),
            contentDescription = "Фотография контакта",
            modifier = Modifier
                .size(120.dp)
                .border(
                    width = 2.dp,
                    color = Color.LightGray,
                    shape = RectangleShape
                ),
            contentScale = ContentScale.Crop
        )

    } else {

        Box(
            modifier = Modifier.size(120.dp),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = null,
                tint = Color.LightGray,
                modifier = Modifier.fillMaxSize()
            )

            val initials = contact.name.take(1).uppercase() +
                    contact.familyName.take(1).uppercase()

            Text(
                text = initials,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}


// Строка с информацией о контакте
@Composable
fun InfoRow(
    label: String,
    value: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.Top
    ) {

        Text(
            text = "$label:",
            modifier = Modifier.width(100.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        Text(
            text = value,
            modifier = Modifier.weight(1f),
            fontSize = 16.sp
        )
    }
}


// Основной экран контакта
@Composable
fun ContactDetails(contact: Contact) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // Фотография или инициалы
        ContactAvatar(contact = contact)

        Spacer(modifier = Modifier.height(20.dp))

        // Первая строка: имя и отчество
        val firstNameLine = listOfNotNull(
            contact.name,
            contact.surname?.takeIf { it.isNotBlank() }
        ).joinToString(" ")

        Text(
            text = firstNameLine,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        // Вторая строка: фамилия и звёздочка
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = contact.familyName,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            if (contact.isFavorite) {

                Icon(
                    painter = painterResource(
                        id = android.R.drawable.star_big_on
                    ),
                    contentDescription = "Избранный контакт",
                    tint = Color(0xFFFFC107),
                    modifier = Modifier
                        .padding(start = 5.dp)
                        .size(28.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Информация о контакте
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            InfoRow(
                label = stringResource(R.string.phone),
                value = contact.phone
            )

            InfoRow(
                label = stringResource(R.string.address),
                value = contact.address
            )

            // E-mail отображается только при наличии
            contact.email?.takeIf { it.isNotBlank() }?.let { email ->

                InfoRow(
                    label = stringResource(R.string.email),
                    value = email
                )
            }
        }
    }
}


// Preview 1: избранный контакт без фотографии
@Preview(
    showBackground = true,
    name = "Избранный контакт"
)
@Composable
fun FavoriteContactPreview() {

    MaterialTheme {

        ContactDetails(
            contact = Contact(
                name = "Иван",
                surname = "Иванович",
                familyName = "Петров",
                imageRes = null,
                isFavorite = true,
                phone = "+7 495 123 45 67",
                address = "Москва, ул. Ленина, 15",
                email = "ivan.petrov@mail.ru"
            )
        )
    }
}


// Preview 2: обычный контакт с фотографией
@Preview(
    showBackground = true,
    name = "Контакт с фотографией"
)
@Composable
fun RegularContactPreview() {

    MaterialTheme {

        ContactDetails(
            contact = Contact(
                name = "Анна",
                surname = null,
                familyName = "Смирнова",
                imageRes = R.drawable.contact_photo,
                isFavorite = false,
                phone = "+7 999 555 44 33",
                address = "Санкт-Петербург, Невский проспект, 10",
                email = null
            )
        )
    }
}
