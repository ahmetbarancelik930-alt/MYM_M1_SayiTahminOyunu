package ders3.alistirmalar

fun main() {
    print("Yaşadığınız Şehir: ")
    val sehir = readln()

    print("Bugünün en yüksek sıcaklığı: ")
    val yuksekSicaklik = readln().toDouble()

    print("Bugünün en düşük  sıcaklığı: ")
    val dusukSicaklik = readln().toDouble()


    val sonuc = (dusukSicaklik+ yuksekSicaklik) /2.0


    println("Burası $sehir. Bugün sıcaklık $dusukSicaklik ile $yuksekSicaklik derece arasında değişecek. Ortalama sıcaklık ise $sonuc derece.")



}