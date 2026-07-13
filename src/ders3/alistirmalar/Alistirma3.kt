package ders3.alistirmalar

fun main() {
    print("Sepetinizdeki Toplam Tutar: ")
    var tutar = readln().toDouble()

    val indirimYuzdesi = (10..50).random()

    val indirimTutari = tutar * indirimYuzdesi / 100.0

    tutar -= indirimYuzdesi

    println("Tebrikler! Çarktan % $indirimYuzdesi indirim kazandınız. Yeni ödeyeceğiniz tutar: $tutar TL")








}