module com.ssz.animalisland {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;


    opens com.ssz.animalisland to javafx.fxml;
    exports com.ssz.animalisland;
    exports com.ssz.animalisland.AnimalIslandEssence.Animals;
    opens com.ssz.animalisland.AnimalIslandEssence.Animals to javafx.fxml;
    exports com.ssz.animalisland.AnimalIslandEssence;
    opens com.ssz.animalisland.AnimalIslandEssence to javafx.fxml;
    exports com.ssz.animalisland.AnimalIslandEssence.Plants;
    opens com.ssz.animalisland.AnimalIslandEssence.Plants to javafx.fxml;
    exports com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations;
    opens com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations to javafx.fxml;
}