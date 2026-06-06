package com.example.alquileres

import androidx.lifecycle.ViewModel

class ViewModelAlquiler : ViewModel() {

    val alquileres = listOf(

        AlquilerRecord(
            titulo = "Cuarto Motel Premium",
            descripcion = "Habitación con aire acondicionado, TV y jacuzzi.",
            precio = "Q250 por noche",
            imagen = R.drawable.motel1
        ),

        AlquilerRecord(
            titulo = "Casa Familiar",
            descripcion = "3 habitaciones, 2 baños y parqueo.",
            precio = "Q3,500 al mes",
            imagen = R.drawable.casa1
        ),

        AlquilerRecord(
            titulo = "Apartamento Moderno",
            descripcion = "Apartamento amueblado en zona céntrica.",
            precio = "Q2,200 al mes",
            imagen = R.drawable.apartamento1
        ),

        AlquilerRecord(
            titulo = "Cuarto Económico",
            descripcion = "Ideal para estudiantes o trabajadores.",
            precio = "Q900 al mes",
            imagen = R.drawable.cuarto1
        )
    )
}