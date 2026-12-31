import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class MenuEkrani extends Application {
    private Sepet sepet = new Sepet();
    private VBox sepetListesi = new VBox(12);                 // ürünler buraya dizilecek
    private Label toplamYazi = new Label("Toplam: 0.0 TL");

    @Override
    public void start(Stage pencere) {
    TabPane sekmeler = new TabPane();
    sekmeler.getTabs().add(sekmeOlustur("Yemekler", Kategori.YEMEK));
    sekmeler.getTabs().add(sekmeOlustur("İÇECEKLER",Kategori.ICECEK));
    sekmeler.getTabs().add(sekmeOlustur("TATLILAR", Kategori.TATLI));
    
    //SEPET PENCERESİ
    Label baslik = new Label("SEPETİM");
    baslik.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

    // ürünler çoğalınca sadece liste kaysın, toplam hep altta görünsün
    ScrollPane sepetKaydirma = new ScrollPane(sepetListesi);
    sepetKaydirma.setFitToWidth(true);
    sepetKaydirma.setStyle("-fx-background: white; -fx-background-color: white;");
    VBox.setVgrow(sepetKaydirma, Priority.ALWAYS);

    toplamYazi.setStyle("-fx-font-family: 'Trebuchet MS'; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #e8590c;");

    VBox sepetKutusu = new VBox(15, baslik, sepetKaydirma, toplamYazi);
    sepetKutusu.setPadding(new Insets(20));
    sepetKutusu.setPrefWidth(270);
    sepetKutusu.setStyle("-fx-background-color: white;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.20), 15, 0, -3, 0);");
    BorderPane ekran = new BorderPane();
    ekran.setCenter(sekmeler);      // ortada menü
    ekran.setRight(sepetKutusu);    // sağda sepet
    pencere.setScene(new Scene(ekran, 1070, 600));
    pencere.setTitle("Restoran Menüsü");
    pencere.show();

}
private Tab sekmeOlustur(String baslik, Kategori kategori) {
    FlowPane kartlar = new FlowPane(20, 20);
    kartlar.setPadding(new Insets(20));

    for (Urun u : UrunListesi.getir()) {
        if (u.getKategori() == kategori) {
            kartlar.getChildren().add(kartOlustur(u));
        }
    }
    //kaydrıma çubuğu
    ScrollPane kaydirma = new ScrollPane(kartlar);
    kaydirma.setFitToWidth(true);
    Tab sekme = new Tab(baslik, kaydirma);   
    sekme.setClosable(false);   
    return sekme;
}
    private void sepetiGuncelle() {
    sepetListesi.getChildren().clear();          // eski yazıları sil
    for (Urun u : sepet.getUrunler()) {          // sepettekileri baştan yaz
        Label ad = new Label(u.getAd());
        Label fiyat = new Label(u.getFiyat() + " TL");
        fiyat.setStyle("-fx-font-weight: bold;");

        Region bosluk = new Region();                // adı sola, fiyatı sağa iter
        HBox.setHgrow(bosluk, Priority.ALWAYS);

        sepetListesi.getChildren().add(new HBox(ad, bosluk, fiyat));
    }
        toplamYazi.setText("Toplam: " + sepet.toplam() + " TL");
}
    private VBox kartOlustur(Urun u) {
        Label ad = new Label(u.getAd());
        ad.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Label aciklama = new Label(u.getAciklama());
        aciklama.setWrapText(true);
        Label kalori = new Label(u.getKalori() + " kcal");
        Label fiyat = new Label(u.getFiyat() + " TL");
        Button ekle = new Button("Sepete Ekle");
        String normal = "-fx-background-color: #e8590c; -fx-text-fill: white; -fx-font-weight: bold;"
                + "-fx-background-radius: 10; -fx-padding: 10; -fx-cursor: hand;";
        String koyu = normal.replace("#e8590c", "#c2410c");
        ekle.setStyle(normal);
        ekle.setOnMouseEntered(e -> ekle.setStyle(koyu));    // fare üstüne gelince
        ekle.setOnMouseExited(e -> ekle.setStyle(normal));   // fare ayrılınca
        ekle.setMaxWidth(Double.MAX_VALUE);                  // kartın genişliği kadar uzasın
        ekle.setOnAction(e -> {
        sepet.ekle(u);
        sepetiGuncelle();
    });

        Region bosluk = new Region();                        // butonu kartın altına iter
        VBox.setVgrow(bosluk, Priority.ALWAYS);

        VBox kart = new VBox(10, ad, aciklama, kalori, fiyat, bosluk, ekle);
        kart.setPadding(new Insets(20));
        kart.setPrefWidth(220);
        kart.setStyle("-fx-background-color: white; -fx-background-radius: 16;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 12, 0, 0, 4);");
        return kart;
    }

    public static void main(String[] args) {
        launch(args);
    }
}