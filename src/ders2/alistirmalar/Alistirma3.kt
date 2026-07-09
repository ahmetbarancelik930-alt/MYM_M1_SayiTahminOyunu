package ders2.alistirmalar

fun main() {

    val urunAdi = "Süt"
    val adet = 4
    val birimFiyat = 6.7
    val stoktaVarMi = true

    val araToplam = adet * birimFiyat
    println("Ürün adı: " + urunAdi)
    println("Adet: " + adet)
    println("Sipariş Fiyat: " + birimFiyat)
    println("Stok durumu: " + stoktaVarMi)
    println("Toplam Fiyat: " + araToplam)
}