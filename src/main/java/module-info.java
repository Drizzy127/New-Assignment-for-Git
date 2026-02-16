module org.example.githubhelloworld {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.githubhelloworld to javafx.fxml;
    exports org.example.githubhelloworld;
}