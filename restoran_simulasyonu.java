public class restoran_simulasyonu {
    public static void main(String[] args) {
        Urun ayran = new Urun("Ayran", 30, " 300 mL Soğuk, yayık ayran",400);
        System.out.println(ayran);
        Urun su = new Urun("su", 10, " 500 mL Soğuk yada sıcak su",100);
        System.out.println(su);
        Urun san_sebastian=new Urun("San Sebastian", 250,"özel yapım ekstra çikolata soslu", 750);
        System.out.println(san_sebastian);
        Urun köfte_porsiyon = new Urun("Porsiyon köfte", 400,"6 adet köfte'nin yanında pilav ve eşlikçi", 900);
        System.out.println(köfte_porsiyon);
        
    }
    
}

