package ders4

fun main() {
    val zarSayisi = (1..6).random()
    print("Lütfen 1 ile 6 arasında bir zar tahmini girin: ")
    val tahmin = readln().toIntOrNull()

    if (tahmin == null) {
        println("Geçersiz giriş yaptınız. Lütfen sadece rakam kullanın")

    } else if (tahmin > 6 || tahmin < 1) {
        println("Zar sadece 1, 2, 3, 4, 5 veya 6 gelebilir!")


    }else{

        if (tahmin == zarSayisi) {
            println("TEBRİKLER! Zar $zarSayisi geldi ve doğru bildiniz.🙂")
        } else {
            println("Maalesef bilemediniz. Zar $zarSayisi gelmişti😢 ")
        }


    }
}