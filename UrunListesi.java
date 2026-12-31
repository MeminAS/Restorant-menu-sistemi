import java.util.ArrayList;

public class UrunListesi {
    public static ArrayList<Urun> getir() {
        ArrayList<Urun> menu = new ArrayList<>();
        menu.add(new Urun("Ayran", 30, "300 mL soğuk yayık ayran", 100, Kategori.ICECEK));
        menu.add(new Urun("su", 10, " 500 mL Soğuk yada sıcak su",100,Kategori.ICECEK));
        menu.add(new Urun("San Sebastian", 250,"özel yapım ekstra çikolata soslu", 750,Kategori.TATLI));
        menu.add(new Urun("Porsiyon köfte", 400,"6 adet köfte'nin yanında pilav ve eşlikçi", 900,Kategori.YEMEK));
        menu.add(new Urun("Makarna", 250,"Köri soslu, tavuklu makarna", 400,Kategori.YEMEK));
        menu.add(new Urun("İçli Köfte", 60, "El yapımı içli köfte adet fiyat", 120, Kategori.YEMEK));
        menu.add(new Urun("Fıstıklı baklava",200,"ev yapımı bol şerbetli 4 dilim",400,Kategori.TATLI));
        // yemek
        menu.add(new Urun("Mercimek Çorbası", 90, "Limon ve kıtır ekmek ile", 180, Kategori.YEMEK));
        menu.add(new Urun("Lahmacun", 110, "İnce hamur, kıymalı harç, yeşillik ve limon", 270, Kategori.YEMEK));
        menu.add(new Urun("Adana Kebap", 380, "Acılı kıyma kebabı, lavaş ve közlenmiş biber ile", 750, Kategori.YEMEK));
        menu.add(new Urun("Tavuk Şiş", 300, "Izgara tavuk, pilav ve salata ile", 600, Kategori.YEMEK));
        menu.add(new Urun("İskender", 420, "Döner, tereyağı, domates sosu ve yoğurt", 850, Kategori.YEMEK));
        menu.add(new Urun("Karışık Pizza", 320, "Sucuk, mantar, biber, zeytin ve kaşar", 950, Kategori.YEMEK));
        menu.add(new Urun("Cheeseburger", 290, "120 gr dana köfte, cheddar ve patates kızartması", 900, Kategori.YEMEK));
        menu.add(new Urun("Sezar Salata", 220, "Izgara tavuk, marul, kruton ve parmesan", 420, Kategori.YEMEK));
        //içecek
        menu.add(new Urun("Çay", 25, "Bardakta demleme siyah çay, şekersiz", 2, Kategori.ICECEK));
        menu.add(new Urun("Türk Kahvesi", 80, "Lokum ile servis edilir", 40, Kategori.ICECEK));
        menu.add(new Urun("Latte", 120, "Espresso ve sıcak süt, 300 mL", 150, Kategori.ICECEK));
        menu.add(new Urun("Kola", 60, "330 mL kutu, soğuk", 140, Kategori.ICECEK));
        menu.add(new Urun("Limonata", 90, "Ev yapımı, naneli, 300 mL", 130, Kategori.ICECEK));
        menu.add(new Urun("Portakal Suyu", 110, "Taze sıkılmış, 250 mL", 110, Kategori.ICECEK));
        menu.add(new Urun("Şalgam", 50, "Acılı veya acısız, 300 mL", 30, Kategori.ICECEK));
        //tatlı
        menu.add(new Urun("Künefe", 220, "Peynirli, antep fıstıklı, sıcak servis", 650, Kategori.TATLI));
        menu.add(new Urun("Sütlaç", 130, "Fırında pişmiş, tarçınlı", 300, Kategori.TATLI));
        menu.add(new Urun("Tiramisu", 180, "Kahveli, mascarpone kremalı", 450, Kategori.TATLI));
        menu.add(new Urun("Sufle", 190, "Akışkan çikolatalı, dondurma ile", 520, Kategori.TATLI));
        menu.add(new Urun("Dondurma", 100, "3 top, sade, çikolata ve çilek", 280, Kategori.TATLI));
        return menu;
    }
}