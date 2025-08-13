package com.enesakca.coffyshop.Domain

import java.io.Serializable

data class ItemsModel(
    var title: String = "",
    var descripton: String = "",
    var picUrl: ArrayList<String> = ArrayList(),
    var price : Double= 0.0,
    var rating : Double = 0.0,
    var numberInCart :Int = 0,
    var extra : String = ""

): Serializable
