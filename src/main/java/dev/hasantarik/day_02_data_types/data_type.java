package dev.hasantarik.day_02_data_types;


/* Genel olarak bir program giriş , işlem ve hesaplamalar , çıkış olamak üzere üç kısımdan oluşur             */
// Giriş:Degiskenlerin , veri tiplerinin tanimlandigi , degiskenlere veri girisinin yapildigi kisimdir
// islem ve hesaplamalar: Girdilerin ciktilarinin alinmasi , gerekli islem ve hesaplamalarin yapilmasina baglidir
//Cikis:Elde edilen veya edilecek bilgidir.

public class data_type {
      static void main(String[] args){

        //Giris
        int a=5;//Değişken
        int b=4;// Veri_Tipi_Degisken_adi= degeri;
          //Değişken tanımlarken anahtar sözcükler ( public, int , while , if ) kullanilamaz.


        //Islem ve hesaplama
        int sonuc = a * b;

        //Cikis
        System.out.println("ALAN" +sonuc); //KOMUT

            boolean esitMi =(a == b);

            System.out.println(a == b); // true veya false dondurur.


                float oran_1=0.14f; // float sayi koyarken sonuna f koymak zorundasin
                char tek_harf= 'a';
                String kelime= "araba";
    }
   //TAM BURAYA

}

