package org.sabekur2017.problems

fun main(){
    println("Enter number")
    var n = readLine()!!.toInt()
    var fact = 1
    var i = 1
    while (i <= n) {
        fact = fact * i
        i++
    }
    println(fact)
}