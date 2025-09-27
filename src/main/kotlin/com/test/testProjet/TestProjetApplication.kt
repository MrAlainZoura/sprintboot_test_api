package com.test.testProjet

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import  com.test.testProjet.model.Ouvrage
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import java.util.Objects


@SpringBootApplication
class TestProjetApplication

fun main(args: Array<String>) {
	runApplication<TestProjetApplication>(*args)
    val muchtime:Int = 100
    val myBaby= sorryBaby("Alain")
    for (i in 1..muchtime){
        //println("${i}. "+myBaby)
    }

    val ouvrage = Ouvrage(
        name = "Lengend of the seekers",
        editor = "Zedikis",
        yearPublication = 2007,
        genre = "Cinema"
    )

    val jsonObject= jsonObject(ouvrage)
        //println(jsonObject)
}
fun sorryBaby (name:String ):String{
    return "I'm sorry my baby ${name} I want you I need you please stay with me"
}

fun jsonObject (objectToJson: Any):String{
    val mapper = jacksonObjectMapper()
    val json = mapper.writeValueAsString(objectToJson)
    return json
}