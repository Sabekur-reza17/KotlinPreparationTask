package org.sabekur2017.problems


fun main(){
    println("Enter a")
    val a = readln().toInt()
    println("Enter b")
    val b = readln().toInt()
    println("Enter c")
    val c = readln().toInt()
    var max = a
    if(b > max){
        max = b
    }
    if(c > max){
        max = c
    }
    print(max)
}