package dev.hasantarik.day_03_data_types;

public class Data_Types_transformers {
    static void main(String [] args){

// byte -> short -> int -> long -> float -> double az duayliliktan cok duyarliliga siralama

        int a=4;
        long b=3443;

        IO.println(a+b); // ekrana long degerinde bir deger cikar. cunku cok duyarliliga cevrilir

        float sayi1=45;
        double sayi2=0.18f;

        IO.println(sayi1 );
        IO.println(sayi2 );


        char text=(char)66;

        IO.println(text);
      //  int sayi3=0.06f; // hata verir

        int sayi3=30;
        double ortalama = sayi3 / 4; // tam kismini alir
        IO.println(ortalama);


        int sayi4=30;
        double ortalama2 = (double) sayi3 / 4; // kesirli kisminida alir cunku doublea cevirdik
        IO.println(ortalama2);


            //String veri tipini sayisal bir veri tipine donustururken parse deyimi kullanilir

            Integer.parseInt("4252"); // buna eger 4252.32 degerinde birsey girersen ekranda gostermemesine ragmen hata veriyor. haberin olsuns.
            Double.parseDouble("4252.32");
            Float.parseFloat("4252.32");

            String metin = "ada" + "myo";
            metin = metin + "yil" + 2009;
            IO.println(metin);

            String ornek = "7";

            Integer.parseInt(ornek);
            Double.parseDouble(ornek);
            







    }
}
