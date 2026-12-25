public class Urun {
    // Her ürünün sahip olduğu bilgiler
    private String ad;
    private double fiyat;
    private String aciklama;
    private int kalori;
    private Kategori kategori;

    // Constructor: yeni ürün oluştururken bilgileri doldurur
    public Urun(String ad, double fiyat, String aciklama, int kalori, Kategori kategori) {
        this.ad = ad;
        this.fiyat = fiyat;
        this.aciklama=aciklama;
        this.kalori=kalori;
        this.kategori=kategori;
    }

    // Ürün ekrana yazdırılınca nasıl görünsün
    @Override
    public String toString() {
        return ad + " -- " + fiyat + " TL -- " +aciklama+ " -- "+kalori;
}
public Kategori getKategori() {
    return kategori;
}
public String getAd() {
    return ad;
}
public double getFiyat() {
    return fiyat;
}
public String getAciklama(){
    return aciklama;
}
public int getKalori(){
    return kalori;
}
}