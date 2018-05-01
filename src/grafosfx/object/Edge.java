package grafosfx.object;

import grafosfx.view.Arrow;
import javafx.scene.Group;
import javafx.scene.shape.Line;

public class Edge extends Group {
    private Vertice source;
    private Vertice target;
    private Line line;

    public Edge(Vertice source, Vertice target) {

        this.source = source;
        this.target = target;

        source.addVerticeChild(target);
        target.addVerticeParent(source);

        source.addEdge(this);
        target.addEdge(this);

        line = new Line();

        /*
        line.setStartX(source.getBoundsInParent().getWidth() / 2.0);
        line.setStartY(source.getBoundsInParent().getHeight() / 2.0);

        line.setEndX(target.getBoundsInParent().getWidth() / 2.0);
        line.setEndY(target.getBoundsInParent().getHeight() / 2.0);
         */

        line.startXProperty().bind(source.layoutXProperty().add(source.getBoundsInParent().getWidth() / 2.0));
        line.startYProperty().bind(source.layoutYProperty().add(source.getBoundsInParent().getHeight() / 2.0));

        line.endXProperty().bind(target.layoutXProperty().add(target.getBoundsInParent().getWidth() / 2.0));
        line.endYProperty().bind(target.layoutYProperty().add(target.getBoundsInParent().getHeight() / 2.0));

        /*line.setTranslateX(line.getStartX());
        line.setTranslateX(line.getStartY());
        line.setTranslateX(line.getEndX()- target.getBoundsInParent().getWidth());
        line.setTranslateY(line.getEndY() - target.getBoundsInParent().getHeight());*/

        getChildren().add(line);
    }

    public Vertice getSource() {
        return source;
    }

    public Vertice getTarget() {
        return target;
    }

    public Line getLine() {
        return line;
    }
}
