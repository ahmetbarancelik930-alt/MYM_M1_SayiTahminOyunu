package ders4

fun main() {

    val karanlikMOdAktif = true
    val arkaPlanRengi =
        if (karanlikMOdAktif){
            "#000000"
        }else{
            "#FFFFFF"
        }
    println("Arkaplan Rengi: $arkaPlanRengi")

}