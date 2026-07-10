package ders3

fun main() {
    print("Adını gir: ")
    val isim = readln()

    print("Kilonuzu gir: ")
    val dunyaLilosu = readln().toDouble()

    println("Adınız $isim Kilonuz $dunyaLilosu kg")

    val marsKilosu = dunyaLilosu * 0.38
    val formatliMarsKilosu = "%.2f".format(marsKilosu)
    println("Marstaki kilonuz: $formatliMarsKilosu")

}