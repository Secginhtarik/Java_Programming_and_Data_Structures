package dev.hasantarik.day_06_Arithmetic_Operator;

/*
İşlem Adı	        Operatör	Kısa Gösterim	Uzun Karşılığı
Ekle ve Aktar	    +=	            a += b	        a = a + b
Çıkar ve Aktar	    -=	            a -= b	        a = a - b
Çarp ve Aktar	    *=	            a *= b	        a = a * b
Böl ve Aktar	    /=	            a /= b	        a = a / b
Mod Al ve Aktar	    %=	            a %= b	        a = a % b

Sola Kaydır ve Aktar	<<=	        a <<= b	        a = a << b
Sağa Kaydır ve Aktar	>>=	        a >>= b	        a = a >> b

İşaretsiz Sağa Kaydır
ve Aktar	            >>>=	    a >>>= b	    a = a >>> b
*/


public class Arithmetic_Operator {
    static void main(String[] args){

        int u = 3;
        int v = 4;
        int w = 3;

        u -= v;
        IO.print(u);

        w /= v;
        IO.print("  \n" + u);



    }
}
