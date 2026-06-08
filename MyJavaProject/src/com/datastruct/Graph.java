/* Kelompok B08
Meisa Putri Nadira 535250066
Stesa Aurel Titania 535250074
Aurelian Alfreda 535250088
Elfrandt Goldjer 535250092
*/

package com.datastruct;

import java.util.*;

/* Class ini mewakili "Jalan Raya" yang ngehubungin antar dealer. 
 Isinya nyimpen info: Siapa tetangganya? dan Berapa jaraknya (weight)?
 Tipe datanya pake 'double' biar bisa masukin jarak yang ada komanya.*/
class Edge<T> { 
    private T vertex;
    private T neighbor;
    private double weight;
    
    public Edge(T u, T v, double w) {
        this.vertex = u;
        this.neighbor = v; 
        this.weight = w;
    }

    public T getVertex() { return vertex; }
    public T getNeighbor() { return neighbor; }
    public double getWeight() { return weight; }
    
    @Override
    public String toString() {
        return "("+ vertex + "," + neighbor + "," + weight + ")";
    }
}

/*  Ini adalah Method utama dari program kita. Pakai HashMap buat nyimpen 
    Adjacency List biar akses datanya cepet (O(1)).*/
public class Graph<T> { 
    private Map<T, MyLinearList<Edge<T>>> adj;
    boolean directed;
    
    public Graph(boolean type) { 
        adj = new HashMap<>();
        directed = type;
    }

    // Method buat nambahin jalur jalan raya (edge) baru
    public void addEdge(T a, T b, double w) {
        adj.putIfAbsent(a, new MyLinearList<>());
        adj.putIfAbsent(b, new MyLinearList<>());
        
        Edge<T> edge1 = new Edge<>(a, b, w);
        adj.get(a).pushQ(edge1);
        
        // Karena graf kita tidak berarah (undirected), dibalik urutannya
        if (!directed) {
            Edge<T> edge2 = new Edge<>(b, a, w);
            adj.get(b).pushQ(edge2);
        }           
    }

    // Ini algoritma Dijkstra buat nyari jalur terdekat
    public Map<T, Double> ShortestPath(T src, Map<T, T> previous) {
        if (!adj.containsKey(src)) return null;

        Map<T, Double> distances = new HashMap<>();
        // Awalnya, anggap semua jarak kota itu jauh banget (Infinity/MAX_VALUE)
        for (T vertex : adj.keySet()) {
            distances.put(vertex, Double.MAX_VALUE);
        }
        distances.put(src, 0.0); // Jarak ke titik asal itu sendiri ya 0 :')'

        // Fungsi ini sorting kota mana yang jaraknya paling kecil 
        PriorityQueue<Map.Entry<T, Double>> pq = new PriorityQueue<>(
            (a, b) -> a.getValue().compareTo(b.getValue())
        );
        pq.offer(new HashMap.SimpleEntry<>(src, 0.0));

        // Looping selama masih ada kota yang bisa dicek
        while (!pq.isEmpty()) {
            Map.Entry<T, Double> entry = pq.poll();
            T curr = entry.getKey();
            double currDist = entry.getValue();

            // Kalau dapet data lama yang jaraknya udah kalah pendek, datanya dibuang
            if (currDist > distances.get(curr)) continue;

            MyLinearList<Edge<T>> neighbors = adj.get(curr);
            Node<Edge<T>> currNode = neighbors.head;
            
            // Cek semua rute ke kota-kota tetangganya
            while (currNode != null) {
                Edge<T> edge = currNode.getData();
                T neighbor = edge.getNeighbor();
                double weight = edge.getWeight();
                
                double newDist = currDist + weight;
                
                // Jika rute baru lebih dekat dari rute lama, maka update ke rute baru
                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    pq.offer(new HashMap.SimpleEntry<>(neighbor, newDist));
                    previous.put(neighbor, curr);
                }
                currNode = currNode.getNext();
            }
        }
        return distances; // Balikin map berisi kumpulan jarak-jarak terpendek
    }
}