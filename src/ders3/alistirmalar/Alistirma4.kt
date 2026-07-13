package ders3.alistirmalar

fun main() {
    var ejderhaCani = 1000.0
    print("Kahraman adını girin: ")
    val kahraamnAd = readln()
    print("Saldırı gücünü girin: ")
    var saldiriGucu = readln().toDouble()

    val kritikHasarBonusu = (10..50).random()
    saldiriGucu += kritikHasarBonusu

    ejderhaCani -= saldiriGucu

    val formatliEjderhaCani= "%.2f".format(ejderhaCani)

    println("""
        SAVAŞ RAPORU: 
          Kahraman Adı: $kahraamnAd
          Ejderhaya verilen hassar: $saldiriGucu
          Kritik hasar: $kritikHasarBonusu
          Ejderhanın Kalan Canı: $ejderhaCani
          
    """.trimIndent())

}