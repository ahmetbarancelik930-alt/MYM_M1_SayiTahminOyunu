package ders4.Alistirmalar

fun main() {
    print("Lütfen notunuzu giriniz: ")
    val not = readln().toIntOrNull()

    if (not == null){
        println("Lütfen notunuzu rakamlarla giriniz")

    }else{
        val durum =  if (not >= 50) "Geçti" else "Kaldı"
        if (not >= 85){
            println("Takdir belgesi kaldınız")
        }else if (not  >= 50){
            println("Geçtiniz")
        }else{
            println("Kaldınız")
        }
        println(durum)
    }
}