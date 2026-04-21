import javafx.scene.layout.GridPane;
import javafx.geometry.pos;

public class Base extends GridPane {
    public static final String Button_Style = "-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size: 13pt; -fx-cursor: hand; -fx-padding: 10 20 10 20;";
    public static final String Label_Style = "-fx-font: normal bold 20px 'serif';";
    public static final String Pane_Style = "-fx-background-colour: beige;";

    public Base() {
        this.setStyle(Pane_Style);
        this.setHgap(10);
        this.setVgap(10);
        this.setAlignment(Pos.CENTER);
    }
}
