package ders2.alistirmalar

fun main() {
    val urunAdi = "loptop"
    val adet: Int = 3
    val birimFiyat: Double = 65.000
    val stoktaVar: Boolean = true
    var toplamfiyat = adet * birimFiyat

    println("Alınan ürün: " + urunAdi)
    println("Adet: " + adet)
    println("Birim Fiyat: " + birimFiyat)
    println("Stokta var: " + stoktaVar)
    println("Toplam ödenecek tutar: " + toplamfiyat)
    toplamfiyat += 50
    println("Sepete yeni ürün eklemndi")
    println("Güncel toplam tutar: " + toplamfiyat)
    toplamfiyat += 30
    println("Bir ürün daha eklendi")
    println("Son toplam ödenecek tutar: " + toplamfiyat)

}