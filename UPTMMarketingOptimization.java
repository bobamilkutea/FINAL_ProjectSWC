
// Person 1: Greedy + Insertion Sort
// Person 2: Dynamic Programming (with path)
// Person 3: Backtracking (with path)
// Person 4: Divide & Conquer + Binary Search
// Person 5: Integration + Heap + Splay Tree


import java.util.*;

public class UPTMMarketingOptimization {

    static int[][] costMatrix = {
        {0, 15, 25, 35},
        {15, 0, 30, 28},
        {25, 30, 0, 20},
        {35, 28, 20, 0}
    };

    static String[] locations = {"UPTM", "City B", "City C", "City D"};

   
    // GREEDY
    
    public static String greedyMCOP(int[][] dist) {
        int n = dist.length;
        boolean[] visited = new boolean[n];

        int current = 0;
        visited[current] = true;

        StringBuilder route = new StringBuilder("Greedy Route: ");
        route.append(locations[current]);

        int totalCost = 0;

        for (int i = 1; i < n; i++) {
            int nextCity = -1;
            int minCost = Integer.MAX_VALUE;

            for (int j = 0; j < n; j++) {
                if (!visited[j] && dist[current][j] < minCost) {
                    minCost = dist[current][j];
                    nextCity = j;
                }
            }

            visited[nextCity] = true;
            route.append(" -> ").append(locations[nextCity]);
            totalCost += minCost;
            current = nextCity;
        }

        totalCost += dist[current][0];
        route.append(" -> ").append(locations[0]);
        route.append(" | Total Cost: ").append(totalCost);

        return route.toString();
    }

 
    // DYNAMIC PROGRAMMING
   
    public static String dynamicProgrammingMCOP(int[][] dist) {
        int n = dist.length;
        int VISITED_ALL = (1 << n) - 1;

        int[][] memo = new int[n][1 << n];
        int[][] parent = new int[n][1 << n];

        for (int[] row : memo)
            Arrays.fill(row, -1);

        int cost = tspDP(0, 1, dist, memo, parent, VISITED_ALL);

        StringBuilder path = new StringBuilder("UPTM");
        int mask = 1, pos = 0;

        for (int i = 0; i < n - 1; i++) {
            int next = parent[pos][mask];
            if (next == -1) break;

            path.append(" -> ").append(locations[next]);
            mask |= (1 << next);
            pos = next;
        }

        return "Dynamic Programming Route: " + path + " -> UPTM | Total Cost: " + cost;
    }

    private static int tspDP(int pos, int mask, int[][] dist,
                             int[][] memo, int[][] parent, int VISITED_ALL) {

        if (mask == VISITED_ALL)
            return dist[pos][0];

        if (memo[pos][mask] != -1)
            return memo[pos][mask];

        int minCost = Integer.MAX_VALUE;
        int bestCity = -1;

        for (int city = 0; city < dist.length; city++) {
            if ((mask & (1 << city)) == 0) {

                int newCost = dist[pos][city] +
                        tspDP(city, mask | (1 << city), dist, memo, parent, VISITED_ALL);

                if (newCost < minCost) {
                    minCost = newCost;
                    bestCity = city;
                }
            }
        }

        parent[pos][mask] = bestCity;
        return memo[pos][mask] = minCost;
    }


    // BACKTRACKING
    
    static int minCostBT = Integer.MAX_VALUE;
    static String bestPathBT = "";

    public static String backtrackingMCOP(int[][] dist) {
        int n = dist.length;
        boolean[] visited = new boolean[n];

        visited[0] = true;
        StringBuilder path = new StringBuilder("UPTM");

        minCostBT = Integer.MAX_VALUE;
        bestPathBT = "";

        mcopBacktracking(0, dist, visited, n, 1, 0, path);

        return "Backtracking Route: " + bestPathBT + " -> UPTM | Total Cost: " + minCostBT;
    }

    private static void mcopBacktracking(int pos, int[][] dist, boolean[] visited,
                                         int n, int count, int cost, StringBuilder path) {

        if (count == n) {
            int totalCost = cost + dist[pos][0];

            if (totalCost < minCostBT) {
                minCostBT = totalCost;
                bestPathBT = path.toString();
            }
            return;
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;

                int len = path.length();
                path.append(" -> ").append(locations[i]);

                mcopBacktracking(i, dist, visited, n, count + 1,
                        cost + dist[pos][i], path);

                visited[i] = false;
                path.setLength(len);
            }
        }
    }

 
    // DIVIDE & CONQUER
    
    public static String divideAndConquerMCOP(int[][] dist) {
        int n = dist.length;
        boolean[] visited = new boolean[n];
        visited[0] = true;

        StringBuilder path = new StringBuilder("UPTM");
        int cost = divideAndConquerHelper(0, visited, 0, dist, n, path);

        return "Divide & Conquer Route: " + path.toString() + " -> UPTM | Total Cost: " + cost;
    }

    private static int divideAndConquerHelper(int pos, boolean[] visited, int currentCost,
                                              int[][] dist, int n, StringBuilder path) {

        if (allVisited(visited)) {
            return currentCost + dist[pos][0];
        }

        int minCost = Integer.MAX_VALUE;
        String bestPath = "";

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;

                StringBuilder tempPath = new StringBuilder(path);
                tempPath.append(" -> ").append(locations[i]);

                int cost = divideAndConquerHelper(i, visited,
                        currentCost + dist[pos][i], dist, n, tempPath);

                if (cost < minCost) {
                    minCost = cost;
                    bestPath = tempPath.toString();
                }

                visited[i] = false;
            }
        }

        path.setLength(0);
        path.append(bestPath);

        return minCost;
    }

    private static boolean allVisited(boolean[] visited) {
        for (boolean v : visited)
            if (!v) return false;
        return true;
    }

   
    // INSERTION SORT
    
    public static String insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
        return "Insertion Sort Completed";
    }

    
    // BINARY SEARCH
    
    public static String binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target)
                return String.valueOf(mid);
            else if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return "-1";
    }

    
    // MIN HEAP
    
    static class MinHeap {
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        void insert(int val) {
            heap.add(val);
        }

        int extractMin() {
            return heap.poll();
        }
    }

    // SPLAY TREE

    static class SplayTree {
        class Node {
            int key;
            Node left, right;

            Node(int key) { this.key = key; }
        }

        Node root;

        Node rightRotate(Node x) {
            Node y = x.left;
            x.left = y.right;
            y.right = x;
            return y;
        }

        Node leftRotate(Node x) {
            Node y = x.right;
            x.right = y.left;
            y.left = x;
            return y;
        }

        Node splay(Node root, int key) {
            if (root == null || root.key == key) return root;

            if (key < root.key) {
                if (root.left == null) return root;

                if (key < root.left.key) {
                    root.left.left = splay(root.left.left, key);
                    root = rightRotate(root);
                } else if (key > root.left.key) {
                    root.left.right = splay(root.left.right, key);
                    if (root.left.right != null)
                        root.left = leftRotate(root.left);
                }

                return (root.left == null) ? root : rightRotate(root);
            } else {
                if (root.right == null) return root;

                if (key > root.right.key) {
                    root.right.right = splay(root.right.right, key);
                    root = leftRotate(root);
                } else if (key < root.right.key) {
                    root.right.left = splay(root.right.left, key);
                    if (root.right.left != null)
                        root.right = rightRotate(root.right);
                }

                return (root.right == null) ? root : leftRotate(root);
            }
        }

        void insert(int key) {
            root = insertRec(root, key);
        }

        Node insertRec(Node root, int key) {
            if (root == null) return new Node(key);

            if (key < root.key)
                root.left = insertRec(root.left, key);
            else if (key > root.key)
                root.right = insertRec(root.right, key);

            return root;
        }

        boolean search(int key) {
            root = splay(root, key);
            return root != null && root.key == key;
        }
    }


    // MAIN
    
    public static void main(String[] args) {

        System.out.println(greedyMCOP(costMatrix));
        System.out.println(dynamicProgrammingMCOP(costMatrix));
        System.out.println(backtrackingMCOP(costMatrix));
        System.out.println(divideAndConquerMCOP(costMatrix));

        int[] arr = {8, 3, 5, 1, 9, 2};
        insertionSort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
        System.out.println("Binary Search (5 found at index): " + binarySearch(arr, 5));

        MinHeap heap = new MinHeap();
        heap.insert(10);
        heap.insert(3);
        heap.insert(15);
        System.out.println("Min-Heap Extract Min: " + heap.extractMin());

        SplayTree tree = new SplayTree();
        tree.insert(20);
        tree.insert(10);
        tree.insert(30);
        System.out.println("Splay Tree Search (10 found): " + tree.search(10));
    }
}
