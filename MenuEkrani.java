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

public class MenuEkrani extends Application {
    @Override
    public void start(Stage pencere) {
    TabPane sekmeler = new TabPane();
    sekmeler.getTabs().add(sekmeOlustur("Yemekler", Kategori.YEMEK));
    sekmeler.getTabs().add(sekmeOlustur("İÇECEKLER",Kategori.ICECEK));
    sekmeler.getTabs().add(sekmeOlustur("TATLILAR", Kategori.TATLI));

    pencere.setScene(new Scene(sekmeler, 800, 500));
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

    ScrollPane kaydirma = new ScrollPane(kartlar);
    kaydirma.setFitToWidth(true);
    Tab sekme = new Tab(baslik, kaydirma);   
    sekme.setClosable(false);   
    return sekme;
}
    private VBox kartOlustur(Urun u) {
        Label ad = new Label(u.getAd());
        ad.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Label aciklama = new Label(u.getAciklama());
        aciklama.setWrapText(true);
        Label kalori = new Label(u.getKalori() + " kcal");
        Label fiyat = new Label(u.getFiyat() + " TL");
        Button ekle = new Button("Sepete Ekle");

        VBox kart = new VBox(10, ad, aciklama, kalori, fiyat, ekle);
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