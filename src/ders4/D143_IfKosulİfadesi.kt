package ders4

fun main() {
    print("Yaşını gir: ")
    val yas = readln().toInt()
    println("Yaş: $yas")

    if (yas == null){
        println("Hata! Lütfen sadece rakam kullanarak geçerli bir yaş girin.")
    }else if (yas < 18){
        println("Reşit değilsiniz. işleme devam edmezsiniz")
    }else{
        println("Reşitsiniz işleme devam edebilirisiniz")
    }

}