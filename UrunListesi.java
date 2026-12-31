import java.util.ArrayList;

public class UrunListesi {
    public static ArrayList<Urun> getir() {
        ArrayList<Urun> menu = new ArrayList<>();
        menu.add(new Urun("Ayran", 30, "300 mL soğuk yayık ayran", 100, Kategori.ICECEK));
        menu.add(new Urun("su", 10, " 500 mL Soğuk yada sıcak su",100,Kategori.ICECEK));
        menu.add(new Urun("San Sebastian", 250,"özel yapım ekstra çikolata soslu", 750,Kategori.TATLI));
        menu.add(new Urun("Porsiyon köfte", 400,"6 adet köfte'nin yanında pilav ve eşlikçi", 900,Kategori.YEMEK));
        menu.add(new Urun("Makarna", 250,"Köri soslu, tavuklu makarna", 400,Kategori.YEMEK));
        return menu;
    }
}