module sn.isi.com.exam_semester1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires java.desktop;
    requires static lombok;
    requires org.hibernate.orm.core;
    requires java.naming;

    opens sn.isi.com.exam_semester1 to javafx.fxml;

    exports sn.isi.com.exam_semester1.client;
    opens sn.isi.com.exam_semester1.client to javafx.fxml;

    opens sn.isi.com.exam_semester1.entity to org.hibernate.orm.core, javafx.fxml;
    exports sn.isi.com.exam_semester1.entity;

    opens sn.isi.com.exam_semester1.repository to org.hibernate.orm.core;
    exports sn.isi.com.exam_semester1.repository;

    opens sn.isi.com.exam_semester1.server to org.hibernate.orm.core;
    exports sn.isi.com.exam_semester1.server;
}