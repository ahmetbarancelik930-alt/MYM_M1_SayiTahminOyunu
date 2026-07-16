package ders4

fun main() {
    val hedefSayi = (1..100).random()
    print("1 ile 100 arası bir sayı giriniz: ")
    val tahmin = readln().toIntOrNull()

    if (tahmin == null) {
        println("Lütfen geçerli bir sayı giriniz.")

    } else if  (tahmin > 100 || tahmin < 1) {
        println("Lütfen 1 ve 100 arası bir sayı giriniz.")

    }  else {
        if (tahmin < hedefSayi) {
            println("Daha büyük bir sayıydı.😢")
        } else if (tahmin > hedefSayi) {
            println("Daha küçük bir sayıydı.😢")
        } else {
            println("TEBRİKLER! sayıyı buldunuz.🙂")
        }
        println ("Sayı: $hedefSayi")

    }
}
