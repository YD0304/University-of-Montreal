
import java.util.*;

public class Q1 {


    /*

     */
    public static boolean hasCycle(int[][] graph) {
        int n = graph.length; // number of nodes
    
        boolean[] visited = new boolean[n];    // visited nodes (empty at start)
        boolean [] inStack = new boolean[n];    // nodes in current stack (empty at start)
    
        for (int i = 0; i < n; i++) { // for every node in graph
            if (!visited[i]) { // if node not visited
                if (dfsOriented(graph, i, visited, inStack)) {
                    return true;
                }
            }
        }
    
        return false;
    }
    
    /*
    Use a separate set to track vertices in the current recursion stack
    Add u to this set when entering the vertex.
    Remove u from this set (backtrack) after processing all outgoing edges.
    */
    private static boolean dfsOriented(int[][] graph, int node, boolean [] visited, boolean [] inStack) {
        visited[node] = true; // add node to visited
        inStack[node] = true; // add node to stack
    
        for (int neighbor : graph[node]) { //for every exiting edge of node
            if (!visited[neighbor]) {  // edge not visited
                if (dfsOriented(graph, neighbor, visited, inStack)) {
                    return true;
                }
            } else if (inStack[neighbor]) { // edge in stack → cycle found
                return true;
            }
        }
    
        // Backtracking
        inStack[node] = false; // remove node from stack
        return false;
    }
    
    public static List<List<Integer>> findAllCycles(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> cycles = new ArrayList<>();
        boolean[] visited = new boolean[n];
        List<Integer> path = new ArrayList<>();
    
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                findAllCyclesRec(i, graph, visited, path, cycles);
            }
        }
        return cycles;
    }
    
    private static void findAllCyclesRec(int node, int[][] graph, boolean[] visited, List<Integer> path, List<List<Integer>> cycles) {
        visited[node] = true;
        path.add(node);
    
        for (int neighbor : graph[node]) {
            if (!visited[neighbor]) {
                findAllCyclesRec(neighbor, graph, visited, path, cycles);
            } else if (path.contains(neighbor)) {
                // Found a cycle, extract it from path
                int index = path.indexOf(neighbor);
                List<Integer> cycle = new ArrayList<>(path.subList(index, path.size()));
                cycles.add(cycle);
            }
        }
    
        path.remove(path.size() - 1);
    }
    
    private static boolean pathExists(int u, int v, int[][] graph) {
        boolean[] visited = new boolean[graph.length];
        return dfsPath(u, v, graph, visited);
    }
    
    private static boolean dfsPath(int curr, int dest, int[][] graph, boolean[] visited) {
        if (curr == dest) return true;
        visited[curr] = true;
        for (int next : graph[curr]) {
            if (!visited[next] && dfsPath(next, dest, graph, visited)) {
                return true;
            }
        }
        return false;
    }
    
    //https://www.geeksforgeeks.org/dsa/strongly-connected-components/
    public static List<List<Integer>> stronglyConnectedComponents(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> sccs = new ArrayList<>();
        int[] is_scc = new int[n];
    
        for (int i = 0; i < n; i++) {
            if (is_scc[i] == 0) {
                List<Integer> scc = new ArrayList<>();
                scc.add(i);
                for (int j = i + 1; j < n; j++) {
                    if (is_scc[j] == 0 
                        && pathExists(i, j, graph) 
                        && pathExists(j, i, graph)) {
                        is_scc[j] = 1;
                        scc.add(j);
                    }
                }
                sccs.add(scc);
            }
        }
    
        sccs.sort((a, b) -> {
            if (b.size() != a.size()) {
                return b.size() - a.size(); // descending size
            } else {
                return b.get(0) - a.get(0); // tie → largest element first
            }
        });
        return sccs;
    }

    public static int countReachableNodes(int[][] graph, int start) {
        int n = graph.length;
        boolean[] visited = new boolean[n];

        int totalCount = countReachableNodesDFS(start, graph, visited);

        return totalCount;
    }

    private static int countReachableNodesDFS(int node, int[][] graph, boolean[] visited) {
        visited[node] = true;
        int count = 1; // Count the current node

        for (int neighbor : graph[node]) {
            if (!visited[neighbor]) {
                int reachableOfOneNode = countReachableNodesDFS(neighbor, graph, visited);
                count += reachableOfOneNode;
            }
        }
        return count;
    }

    private static void dfsCount(int[][] graph, int u, boolean[] visited) {
        visited[u] = true;
        for (int v : graph[u]) {
            if (!visited[v]) dfsCount(graph, v, visited);
        }
    }
    
    // ----- Find bridge nodes -----
    public static List<Integer> findBridgeNodes(int[][] graph) {
        int n = graph.length;
        List<Integer> bridges = new ArrayList<>();
        
        // Compter les composantes connexes du graphe original
        int originalComponents = countConnectedComponents(graph, -1);
        
        for (int removed = 0; removed < n; removed++) {
            if (graph[removed].length == 0) {
                continue; // Pas d'arêtes sortantes
            }
            
            // Compter les composantes après retrait
            int componentsAfterRemoval = countConnectedComponents(graph, removed);
            
            if (componentsAfterRemoval > originalComponents) {
                bridges.add(removed);
            }
        }
        
        Collections.sort(bridges);
        return bridges;
    }
    
    private static int countConnectedComponents(int[][] graph, int removed) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        if (removed != -1) visited[removed] = true;
        
        int components = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfsCount(graph, i, visited);
                components++;
            }
        }
        
        return components;
    }

    public static Map<Integer, Integer> getFinishingTimes(int[][] graph) {
        // TODO
        return new HashMap<>();
    }

    public static boolean canInstallAll(int[][] graph, List<Integer> broken) {
        // TODO
        return false;
    }

    public static List<Integer> findMinimalDependencySet(int[][] graph, int target) {
        // TODO
        return new ArrayList<>();
    }

    public static int longestDependencyChain(int[][] graph) {
        // TODO
        return 0;
    }

    public static List<Integer> findAllSourceNodes(int[][] graph) {
        // TODO
        return new ArrayList<>();
    }

        public static void main(String[] args) {

            System.err.println("Testing Graph1");
            int[][] graph1 = {{}, {}, {0}, {0,1}, {2,3}};
            System.out.println("testing hasCycle: " + Q1.hasCycle(graph1)); // False

            System.err.println("testing stronglyConnectedComponents: " + stronglyConnectedComponents(graph1));

            System.err.println("testing countReachableNodes: " + Q1.countReachableNodes(graph1, 4)); // 5

            System.err.println("testing findBridgeNodes: " + Q1.findBridgeNodes(graph1)); // [1,2,3,4]

            System.err.println("Testing Graph2");

            int[][] graph2 = {{1}, {2}, {0}, {1,2}};
            System.out.println(Q1.hasCycle(graph2)); // True

            System.err.println(Q1.findAllCycles(graph2)); // [[0, 1, 2]]");

            System.err.println(stronglyConnectedComponents(graph2));

            System.err.println(Q1. countReachableNodes(graph2, 3)); // 4
        }
    }
