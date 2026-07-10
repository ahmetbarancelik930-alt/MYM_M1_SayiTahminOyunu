package ders3

fun main() {
    var sepetTutari = 120.0

    sepetTutari -= sepetTutari * 15/100
    println("Sepet tutarı: " + sepetTutari + "TL")

    sepetTutari += 55
    println("Sepet tutarı(Kargo dahil): " + sepetTutari +"TL")

}