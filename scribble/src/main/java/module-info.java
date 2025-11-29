module com.example.scribble {
    // JavaFX (giữ nếu bạn dùng GUI / FXML)
    requires javafx.controls;
    requires javafx.fxml;

    // JDBC / SQL
    requires java.sql;

    // Logging, desktop & RMI
    requires java.logging;
    requires java.desktop;
    requires java.rmi;

    /*
     * MySQL Connector/J:
     * - Nếu bạn add connector JAR vào module-path với tên module, bật requires tương ứng.
     * - Nếu bạn đưa connector JAR vào classpath (không là module), HÃY BỎ dòng requires dưới đây.
     */
    // requires mysql.connector.j; // <-- bật / chỉnh / bỏ tùy cách bạn cấu hình driver

    // ---------------------------
    // Exports: chỉ export những package thực sự tồn tại trong dự án của bạn
    exports com.example.scribble.bootstrap;
    exports com.example.scribble.common.api;
    exports com.example.scribble.common.dto;
    exports com.example.scribble.dao;
    exports com.example.scribble.service;

    // ---------------------------
    // 'opens' chỉ cần thiết nếu bạn dùng FXMLLoader (reflection) để instantiate controllers.
    // Hiện theo cấu trúc bạn gửi, mình không thấy package chứa FXML controllers,
    // nên không mở bất kỳ package nào. Nếu bạn có controllers trong tương lai, thêm ví dụ:
    // opens com.example.scribble.someUiPackage to javafx.fxml;
}
