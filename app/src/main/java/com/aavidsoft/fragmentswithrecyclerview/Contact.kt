package com.aavidsoft.fragmentswithrecyclerview

import java.io.Serializable

data class Contact(
    val name : String,
    val contactNumber : String,
    val email : String,
    val imageId : Int? = null
) : Serializable