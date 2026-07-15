package ders4.Alistirmalar

fun main() {

    val yas =  17
    val egitimTamam = true

    if (yas >= 18){
        println("İşlemlere başlaya biliriz")
    }else{
        println("Ehliyet alamak için yaşınız yeterli değil")
    }

   if (yas >= 18 && egitimTamam) {
       println("Kaydınız onaylandı")
   }else{
       println("Kayıt şartları sağlanamadı")
   }




}