module sn.isi.com.exam_semester1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires java.desktop;


    opens sn.isi.com.exam_semester1 to javafx.fxml;
    exports sn.isi.com.exam_semester1.client;
    opens sn.isi.com.exam_semester1.client to javafx.fxml;
}