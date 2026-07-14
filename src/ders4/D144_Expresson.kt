package ders4

fun main() {
    val sicaklik = 15

    val uyari =
        if (sicaklik < 10) {
            "Mont giyin, hava buz gibi!"
        } else {
            "Hafif bir ceket yeterli olacaktır."
        }
    println("UYARI: $uyari")
}