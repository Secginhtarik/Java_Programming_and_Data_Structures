package dev.hasantarik.day01_basics;

public class hello_world { /*Buraya java sinifinin ismini yaziyoruz.Sinif adi ile dosya adi ayni olmalidir */
    public static void main(String[] args){ /* Komutlar icin baslangic noktasi. Sadece bir metodun ismi main olabilir */
        System.out.println("Hello World");
    }
}


// iki parantez tek satirlik kod yorumu yapmamizi saglar.

/*

Public deyimi ile yonetimin herkese acik oldgunu , satatic deyimi ile sinif tarafindan paylasildigini , void deyimi ile geriye deger dondurmedgini , main
yonetime sahip oldgunu , String Args [] ile yontemde kullanacagimiz parametreleri belirtiyoruz. Parametre belirtirken sinifini ve parametre adini veriyoruz
String deyimi sinif adi , args ise parametre adini belirtir.







Java'da parametre (parameter), bir metodun görevini yerine getirebilmesi için
dışarıdan alacağı verileri tanımlayan ve metot adının yanındaki normal parantezlerin ( ... ) içine yazılan değişkenlerdir.


 Java'da gövde (body), bir sınıfın, metodun, döngünün veya koşul bloğunun asıl işini yapan kodların yazıldığı ve
açılıp kapanan süslü parantezler ({ ... }) arasında kalan kısımdır.

public class Ornek { // <-- Sınıf gövdesi başlar

    public static void main(String[] args) { // <-- Metot başlığı (Header)
        // Burası "main" metodunun gövdesidir (Body)
        int sayi = 10;
        System.out.println(sayi);
    } // <-- Metot gövdesi biter

} // <-- Sınıf gövdesi biter





Java'da metot (method), belirli bir görevi yerine getirmek için oluşturulan, bir isme sahip olan ve
programın başka yerlerinden çağrılarak tekrar tekrar kullanılabilen kod bloğudur.


public class Ornek1 {
    public static void main(String[] args) {
        // Program çalışmaya her zaman ilk buradan başlar
        selamVer(); // Diğer metotlar buradan çağrılır
    }

    public static void selamVer() {
        System.out.println("Merhaba!");
    }
}


/* Java'da class (sınıf), programdaki bir varlığın hangi özelliklere sahip olacağını ve
hangi işleri yapabileceğini tanımlayan bir taslak (şablon veya kalıp) yapısıdır; tıpkı bir evin mimari çizimi ya da kurabiye kalıbı gibidir.



// 1. Taslak (Sınıf tanımı)
public class Ogrenci {
    // Özellikler (Değişkenler)
    String ad;
    int numara;
}*/