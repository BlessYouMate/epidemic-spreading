import org.graphstream.graph.implementations.SingleGraph;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.Node;

public class Main {
    public static void main(String[] args) {
       SingleGraph graph = GraphBuilder.createVonNeumanTorus(10);

       Node randomNode = Toolkit.randomNode(graph);
       randomNode.addAttribute("infected", true);


       graph.display(true);
    }
}