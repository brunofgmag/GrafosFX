package grafosfx.object;

import javafx.scene.Node;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

public class Vertice extends Pane {
    private String verticeID;
    private List<Vertice> children = new ArrayList<>();
    private List<Vertice> parents = new ArrayList<>();
    private List<Edge> edges = new ArrayList<>();
    private Node view;
    private boolean beenDiscovered;
    private int depth;

    public Vertice(String verticeID) {
        this.verticeID = verticeID;
    }

    public void addVerticeChild(Vertice vertice) {
        children.add(vertice);
    }

    public List<Vertice> getVerticeChildrens() {
        return children;
    }

    public void addVerticeParent(Vertice vertice) {
        parents.add(vertice);
    }

    public List<Vertice> getVerticeParents() {
        return parents;
    }

    public void removeVerticeChild(Vertice vertice) {
        children.remove(vertice);
    }

    public void addEdge(Edge edge) {
        edges.add(edge);
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void setView(Node view) {
        this.view = view;
        getChildren().add(view);
    }

    public Node getView() {
        return this.view;
    }

    public String getVerticeID() {
        return verticeID;
    }

    public boolean hasBeenDiscovered() {
        return beenDiscovered;
    }

    public void setBeenDiscovered(boolean beenDiscovered) {
        this.beenDiscovered = beenDiscovered;
    }

    public int getDepth() {
        return depth;
    }

    public void setDepth(int depth) {
        this.depth = depth;
    }
}
