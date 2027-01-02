import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;

public class GraphBuilder {
    public static SingleGraph createVonNeumanTorus(int size){

        String susceptible  = "fill-color: blue;";

        SingleGraph graph = new SingleGraph("torus_vonNe");

        for(int r = 1; r <= size; ++r){
            for(int c = 1; c <= size; ++c){
                Node node = graph.addNode("r"+r+"c"+c);
                node.addAttribute("ui.style", susceptible);
                node.addAttribute("susceptible", 1);
                node.addAttribute("infected", 0);
                node.addAttribute("recovered", 0);
            }
        }

        for(int r = 1; r <= size; ++r){
            for(int c = 1; c <= size; ++c){
                // vertical with fold (special cases may be commendted to better see results)
                if(r==1){
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+size+"c"+c, 
                    "r"+r+"c"+c, "r"+size+"c"+c);
                }
                else{
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+(r-1)+"c"+c, 
                    "r"+r+"c"+c, "r"+(r-1)+"c"+c);
                }
                // horizontal with fold
                if(c==size){
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+r+"c"+1, 
                    "r"+r+"c"+c, "r"+r+"c"+1);
                }
                else{
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+r+"c"+(c+1), 
                    "r"+r+"c"+c, "r"+r+"c"+(c+1));
                }
            }
        }

        return graph;
    }

    public static SingleGraph createMooreTorus(int size){

        String susceptible  = "fill-color: blue;";

        SingleGraph graph = new SingleGraph("torus_moore");

        for(int r = 1; r <= size; ++r){
            for(int c = 1; c <= size; ++c){
                Node node = graph.addNode("r"+r+"c"+c);
                node.addAttribute("ui.style", susceptible);
                node.addAttribute("susceptible", 1);
                node.addAttribute("infected", 0);
                node.addAttribute("recovered", 0);
            }
        }

        for(int r = 1; r <= size; ++r){
            for(int c = 1; c <= size; ++c){
                // vertical with fold (special cases may be commendted to better see results)
                if(r==1){
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+size+"c"+c, 
                    "r"+r+"c"+c, "r"+size+"c"+c);
                }
                else{
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+(r-1)+"c"+c, 
                    "r"+r+"c"+c, "r"+(r-1)+"c"+c);
                }
                // horizontal with fold
                if(c==size){
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+r+"c"+1, 
                    "r"+r+"c"+c, "r"+r+"c"+1);
                }
                else{
                    graph.addEdge("r"+r+"c"+c+"--"+"r"+r+"c"+(c+1), 
                    "r"+r+"c"+c, "r"+r+"c"+(c+1));
                }

                // adding moore neigh. edges
                int row = r-1;
                int column = c-1;
                if(row==0){
                    row = size;
                }
                if(column==0){
                    column = size;
                }
                graph.addEdge("r"+r+"c"+c+"--"+"r"+row+"c"+column, 
                    "r"+r+"c"+c, "r"+row+"c"+column);

                column = c+1;
                if(column==size+1){
                    column = 1;
                }
                graph.addEdge("r"+r+"c"+c+"--"+"r"+row+"c"+column, 
                    "r"+r+"c"+c, "r"+row+"c"+column);
            }
        }
            
        return graph;
    }
}
