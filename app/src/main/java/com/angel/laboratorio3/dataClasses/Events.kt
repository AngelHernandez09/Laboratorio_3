package com.angel.laboratorio3.dataClasses

import java.io.Serializable

class Events (
    val category: String,
    val name: String,
    val description: String,
    val date: String,
    val time: String,
    val location: String
): Serializable