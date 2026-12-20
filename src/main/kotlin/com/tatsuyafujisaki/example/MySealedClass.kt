package com.tatsuyafujisaki.example

sealed class MySealedClass(
    private val myPrivatePredefinedProperty: String,
    val myPublicPredefinedProperty: String,
) {
    abstract val myDynamicallyDefinedProperty: String

    fun describe(): String =
        "$myPrivatePredefinedProperty, $myPublicPredefinedProperty, $myDynamicallyDefinedProperty"
}

private data class MyDataClass3(
    override val myDynamicallyDefinedProperty: String,
    val property1: String,
) : MySealedClass(
    myPrivatePredefinedProperty = "Predefined private value for MyDataClass3",
    myPublicPredefinedProperty = "Predefined public value for MyDataClass3",
)

private data class MyDataClass4(
    override val myDynamicallyDefinedProperty: String,
    val property2: String,
) : MySealedClass(
    myPrivatePredefinedProperty = "Predefined private value for MyDataClass4",
    myPublicPredefinedProperty = "Predefined public value for MyDataClass4",
)

private fun main() {
    val myDataClass3 = MyDataClass3(
        myDynamicallyDefinedProperty = "Dynamically defined value for MyDataClass3",
        property1 = "Property1!",
    )
    println(myDataClass3)
    println(myDataClass3.describe())

    val myDataClass4 = MyDataClass4(
        myDynamicallyDefinedProperty = "Dynamically defined value for MyDataClass4",
        property2 = "Property2!",
    )
    println(myDataClass4)
    println(myDataClass4.describe())
}
