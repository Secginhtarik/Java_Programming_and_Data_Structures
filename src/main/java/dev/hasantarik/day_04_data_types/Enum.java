package dev.hasantarik.day_04_data_types;


//enum (açılımı enumeration — numaralandırma/sıralama), bir değişkenin alabileceği değerleri önceden belirlenmiş
// sabit bir liste ile sınırlandırmanı sağlayan özel bir veri tipidir.Tanimli tip

public class Enum {


        enum Cinsiyet { Erkek , Kadin};
        enum Boyut { Kucuk, Buyuk , Orta};
        enum Gunler {Pazartesi, Sali, Carsamba , Persembe , Cuma};

    static void main(String[]args){

        Cinsiyet cins = Cinsiyet.Erkek;
        Boyut buyukluk = Boyut.Buyuk;
        Gunler haftaicindenbirgun = Gunler.Carsamba;

        IO.println(cins);
        IO.println(buyukluk);
        IO.println(haftaicindenbirgun);






    }

}
