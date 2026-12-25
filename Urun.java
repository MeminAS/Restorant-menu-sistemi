public class Urun {
    // Her ürünün sahip olduğu bilgiler
    private String ad;
    private double fiyat;
    private String aciklama;
    private int kalori;

    // Constructor: yeni ürün oluştururken bilgileri doldurur
    public Urun(String ad, double fiyat, String aciklama, int kalori) {
        this.ad = ad;
        this.fiyat = fiyat;
        this.aciklama=aciklama;
        this.kalori=kalori;
    }

    // Ürün ekrana yazdırılınca nasıl görünsün
    @Override
    public String toString() {
        return ad + " -- " + fiyat + " TL -- " +aciklama+ " -- "+kalori;
    }
}