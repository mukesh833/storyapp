package com.example.storyapp

class StoryModel {
    var id:Int?= null
    var name:String?=null
    var description:String?=null
    var image:String?=null
    var content:String?=null

    constructor(image: String?,id:Int,name:String,description:String,content:String) {
        this.image = image
        this.id = id
        this.name = name
        this.description = description
        this.content = content

    }

    }
