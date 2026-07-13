package ders3.alistirmalar

fun main() {

    print("Adınızı gir: ")
    val isim = readln()

    print("Boyunuzu gir: ")
    val boy = readln().toDouble()

    print("Kilonuzu gir: ")
    val kilo = readln().toDouble()

  val sonuc =  kilo / boy

    println("Sayın $isim, Vücut Kitle İndeksiniz: $sonuc")
}