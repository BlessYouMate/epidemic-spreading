import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;

public class GraphBuilder {
    public static SingleGraph createVonNeumanTorus(int size){
        SingleGraph graph = new SingleGraph("grid");
        for(int r = 1; r <= size; ++r){
            for(int c = 1; c <= size; ++c){
                Node node = graph.addNode("r"+r+"c"+c);
            }
        }

        for(int r = 1; r <= size; ++r){
            for(int c = 1; c <= size; ++c){
                // vertical right with fold (special cases may be commendted to better see results)
                if(r==1){
                    // System.out.println("r"+r+"c"+c+"--"+"r"+size+"c"+c+"\n");

                    // Edge edge = graph.addEdge("r"+r+"c"+c+"--"+"r"+size+"c"+c, 
                    // "r"+r+"c"+c, "r"+size+"c"+c);
                }
                else{
                    // System.out.println("r"+r+"c"+c+"--"+"r"+(r-1)+"c"+"\n");

                    Edge edge = graph.addEdge("r"+r+"c"+c+"--"+"r"+(r-1)+"c"+c, 
                    "r"+r+"c"+c, "r"+(r-1)+"c"+c);
                }
                //horizontal
                if(c==size){
                    // System.out.println("r"+r+"c"+c+"--"+"r"+r+"c"+1+"\n");

                    // Edge edge = graph.addEdge("r"+r+"c"+c+"--"+"r"+r+"c"+1, 
                    // "r"+r+"c"+c, "r"+r+"c"+1);
                }
                else{
                    // System.out.println("r"+r+"c"+c+"--"+"r"+r+"c"+(c+1)+"\n");

                    Edge edge = graph.addEdge("r"+r+"c"+c+"--"+"r"+r+"c"+(c+1), 
                    "r"+r+"c"+c, "r"+r+"c"+(c+1));
                }
            }
        }


        return graph;
    }
}
