import java.util.ArrayList;
public class Sepet {
    private ArrayList<Urun> urunler = new ArrayList<>();
    public void ekle(Urun u){
        urunler.add(u);
    }
    public ArrayList<Urun> getUrunler() {
    return urunler;
}
    public double toplam(){
        double toplam = 0;
        for(Urun u: urunler){
            toplam+=u.getFiyat();
        }
        return toplam;
        }    

    }
    
