package grafosfx.object;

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

        line.startXProperty().bind(source.layoutXProperty().add(source.getBoundsInParent().getWidth() / 2.0));
        line.startYProperty().bind(source.layoutYProperty().add(source.getBoundsInParent().getHeight() / 2.0));

        line.endXProperty().bind(target.layoutXProperty().add( target.getBoundsInParent().getWidth() / 2.0));
        line.endYProperty().bind(target.layoutYProperty().add( target.getBoundsInParent().getHeight() / 2.0));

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
