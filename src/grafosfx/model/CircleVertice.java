package grafosfx.model;

import grafosfx.object.Vertice;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class CircleVertice extends Vertice {
    public CircleVertice(String id) {
        super(id);

        Circle view = new Circle(25);

        view.setStroke(Color.DODGERBLUE);
        view.setFill(Color.DODGERBLUE);

        StackPane pane = new StackPane();
        pane.getChildren().addAll(view, new Text(id));

        setView(pane);
    }
}
