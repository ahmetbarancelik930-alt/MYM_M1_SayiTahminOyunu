package ders3.alistirmalar

fun main() {

    print("Adınızı gir: ")
    val isim = readln()

    print("Boyunuzu gir: ")
    val boy = readln().toDouble()

    print("Kilonuzu gir: ")
    val kilo = readln().toDouble()

     val  boyMetre = boy / 100

  val sonuc =  kilo / (boyMetre * boyMetre)
    val formatliSonuc= "%.2f".format(sonuc)

    println("Sayın $isim, Vücut Kitle İndeksiniz: $formatliSonuc")
}