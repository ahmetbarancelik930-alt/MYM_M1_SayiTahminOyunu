package ders3

fun main() {
    val sansliSayi = (1..100).random()
    println("Şanslı Sayı: $sansliSayi")

    val zarSonucu = (1..6).random()
    println("Zar atildi! Gelen sayi: $zarSonucu")

    val smsKodu = (1000..9999).random()
    println("Giris yapmak icin telefonunuza gelen kod: $smsKodu")
}