import org.graphstream.graph.implementations.SingleGraph;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;
import java.lang.Math;
import java.util.Scanner;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        // styles
        String susceptible  = "fill-color: blue;";
        String infected = "fill-color: red;";
        String recovered = "fill-color: green;";

        // parameters
        double Pr = 0.05; // recovery propability
        double Pi = 0.8; // infection probability
        int T = 10; // how many steps one's immune

        // graph
        // SingleGraph graph = GraphBuilder.createVonNeumanTorus(60);
        SingleGraph graph = GraphBuilder.createMooreTorus(10);
        // displaying
           graph.display(true);

        // choosing first infected
        Node randomNode = Toolkit.randomNode(graph);
        randomNode.addAttribute("ui.style", infected);
        randomNode.addAttribute("infected", 1);
        randomNode.changeAttribute("susceptible", 0);

        // saving to csv
        PrintWriter pw = new PrintWriter(new FileWriter("results.csv"));
        pw.println("k,S,I,R");

        int s = 0;
        int i = 0;
        int r = 0;

        String separator = ",";

        // save to csv as k = 0
        for(Node node : graph){
            int isSusceptible = node.getAttribute("susceptible");
            int isInfected = node.getAttribute("infected");
            int isRecovered = node.getAttribute("recovered");

            if(isSusceptible == 1){
                s++;
            }
            if(isInfected == 1){
                i++;
                
            }
            if(isRecovered == 1){
                r++;
            }
        }
        pw.println(0 + separator + s + separator + i + separator + r);

        
        Scanner sc = new Scanner(System.in); // for jumping to next step
        // sc.nextLine(); // waiting for Enter in terminal

        for (int k = 1; k < 1000; k++) { // simulation
            System.out.println("time step: "+k);

            s = 0;
            i = 0;
            r = 0;
        
            // one time step
            for(Node node : graph){
                int isRecovered = node.getAttribute("recovered");
                
                if(isRecovered == 1){
                    int stepsToSusceptible = node.getAttribute("stepsToSusceptible");
                    if(stepsToSusceptible == 0){ // if is no longer immune
                        node.changeAttribute("susceptible", 1);
                                
                        node.changeAttribute("recovered", 0);
                        node.changeAttribute("ui.style", susceptible);
                    }
                    else{
                        stepsToSusceptible--;
                        node.changeAttribute("stepsToSusceptible", stepsToSusceptible);
                    }
                }

                int isInfected = node.getAttribute("infected");
                
                for (Edge edge : node.getEachEdge()) { // for each neighbour
                    Node neighbour = edge.getOpposite(node);
                    int isNeighSusceptible = neighbour.getAttribute("susceptible");

                    if(isInfected == 1){
                        if(isNeighSusceptible == 1){ // check if will infect neighbour
                            double random = Math.random();
                            if(random < Pi){
                                neighbour.changeAttribute("susceptible", 0);
                                
                                neighbour.changeAttribute("infected", -1); // marking neighbour for infection
                                neighbour.changeAttribute("ui.style", infected);
                            }
                        }

                        // check if will recover
                        double random = Math.random();
                        if(random < Pr){
                            node.changeAttribute("infected", 0);

                            node.changeAttribute("recovered", 1);
                            node.changeAttribute("ui.style", recovered);

                            node.addAttribute("stepsToSusceptible", T);
                        }
                    }
                    
                }

            }
            // infecting
            for(Node node : graph){
                int willBeInfected = node.getAttribute("infected");
                if(willBeInfected == -1){
                    node.changeAttribute("infected", 1);
                }
            }

            // save to csv as current k
            for(Node node : graph){
            int isSusceptible = node.getAttribute("susceptible");
            int isInfected = node.getAttribute("infected");
            int isRecovered = node.getAttribute("recovered");

            if(isSusceptible == 1){
                s++;
            }
            if(isInfected == 1){
                i++;
                
            }
            if(isRecovered == 1){
                r++;
            }
        }
            pw.println(k + separator + s + separator + i + separator + r);
                // sc.nextLine(); // waiting for Enter in terminal
        }

        pw.close();
    }
}