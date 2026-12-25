import java.util.ArrayList;

public class restoran_simulasyonu {
    public static void main(String[] args) {
        Urun ayran = new Urun("Ayran", 30, " 300 mL Soğuk, yayık ayran",400,Kategori.ICECEK);
        Urun su = new Urun("su", 10, " 500 mL Soğuk yada sıcak su",100,Kategori.ICECEK);
        Urun san_sebastian=new Urun("San Sebastian", 250,"özel yapım ekstra çikolata soslu", 750,Kategori.TATLI);
        Urun köfte_porsiyon = new Urun("Porsiyon köfte", 400,"6 adet köfte'nin yanında pilav ve eşlikçi", 900,Kategori.YEMEK);
        ArrayList<Urun> menu = new ArrayList<>();
        menu.add(su);
        menu.add(ayran);
        menu.add(san_sebastian);
        menu.add(köfte_porsiyon);

        System.out.println("===İÇECEKLER===");
        for(Urun u: menu){
            if(u.getKategori() == Kategori.ICECEK){
                System.out.println(u);
            }
        }
        System.out.println("===YEMEKLER===");
        for(Urun u:menu){
            if(u.getKategori() == Kategori.YEMEK){
                System.out.println(u);
            }
        }
        System.out.println("===TATLILAR===");
        for(Urun u:menu){
            if(u.getKategori() == Kategori.ICECEK){

            }
        }
    }
    
}

