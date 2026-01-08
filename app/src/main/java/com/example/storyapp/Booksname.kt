package com.example.storyapp

import java.io.Serializable

data class Booksname(
    var book_id        : Int?    = null,
     var book_image_link : String? = null,
   var book_name      : String? = null,
    var category_id    : Int?    = null,
     var category_name  : String? = null,
  var link          : String? = null,
     var writer        : String? = null,
     var book_content  : String? = null
) : Serializable
