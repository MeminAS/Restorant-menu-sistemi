import java.util.ArrayList;

public class restoran_simulasyonu {
    public static void main(String[] args) {
        ArrayList<Urun> menu = UrunListesi.getir();    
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
            if(u.getKategori() == Kategori.TATLI){
                System.out.println(u);
            }
        }
    }
    
}

