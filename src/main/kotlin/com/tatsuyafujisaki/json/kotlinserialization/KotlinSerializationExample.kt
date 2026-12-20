package com.tatsuyafujisaki.json.kotlinserialization

import com.tatsuyafujisaki.json.MySerializable
import com.tatsuyafujisaki.json.MySerializable2
import com.tatsuyafujisaki.util.FileUtil
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
private data class Person(val name: String, val age: Int)

private fun showExample1() {
    val person = Person("Jane", 18)
    println(person)

    val json = Json.encodeToString(person)
    println(json)

    println(Json.decodeFromString<Person>(json))
}

private fun showExample2() {
    // Array of numbers
    println(Json.decodeFromString<List<Double>>(string = "[-1, 3.14]"))
}

private fun showExample3() {
    // Object of numbers
    println(Json.decodeFromString<Map<String, Double>>(string = """{ "a": -1, "b": 3.14 }"""))
}

private fun showExample4() {
    // The lenient mode does not throw a JsonDecodingException for unquoted JSON keys and unquoted JSON string values.
    val lenientJson = Json {
        isLenient = true
    }
    // Object of numbers
    println(lenientJson.decodeFromString<Map<String, String>>(string = "{ A: a, B: b }"))
}

private fun showExample5() {
    FileUtil.readAndPrint("data/comprehensive-object.json") {
        Json.decodeFromString<MySerializable>(it)
    }
}

private fun showExample6() {
    FileUtil.readAndPrint("data/comprehensive-array.json") {
        Json.decodeFromString<List<MySerializable2>>(it)
    }
}

private fun main() {
    showExample1()
    showExample2()
    showExample3()
    showExample4()
    showExample5()
}
