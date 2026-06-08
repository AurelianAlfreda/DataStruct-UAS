import com.datastruct.*;
import java.util.*;

// Ngebungkus nama dealer jadi sebuah Object.  
class MyVertex {
    String nodeName;

    public MyVertex(String name) {
        this.nodeName = name;
    }

    @Override
    public String toString() {
        return nodeName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        MyVertex that = (MyVertex) obj;
        return nodeName.equals(that.nodeName);
    }

    @Override
    public int hashCode() {
        return nodeName.hashCode();
    }
}

/*
 * GraphMain Class (Tempat program dijalankan)
 * Ini class tempat program dijalankan. Di sini kita bikin UI,
 * daftar 65 titik, sama method buat nge-print hasil akhirnya.
 */
public class GraphMain {

    /*
     * Method pembantu buat ngebaca Map hasil Dijkstra terus nyusun
     * laporannya jadi kalimat/tabel yang rapi di layar.
     */
    public static void printShortestRoute(Graph<MyVertex> graph, MyVertex source, MyVertex target) {
        Map<MyVertex, MyVertex> previous = new HashMap<>();
        Map<MyVertex, Double> distances = graph.ShortestPath(source, previous);

        System.out.println("PENCARIAN RUTE: " + source.nodeName + "\n-> " + target.nodeName);

        if (distances.get(target) == Double.MAX_VALUE) {
            System.out.println("Status: Tidak ada rute yang tersedia.");
            return;
        }

        List<MyVertex> path = new ArrayList<>();
        MyVertex curr = target;
        while (curr != null) {
            path.add(0, curr); // Ditambah di index 0 (paling depan) biar urutannya bener
            curr = previous.get(curr);
        }

        // Pake StringBuilder buat nyambungin nama kota pake tanda panah (->)
        StringBuilder pathStr = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            pathStr.append(path.get(i).nodeName);
            if (i < path.size() - 1) {
                pathStr.append(" ->\n");
            }
        }

        System.out.println("[BERHASIL MENEMUKAN RUTE TERDEKAT]");
        System.out.println("Titik Awal     : " + source.nodeName);
        System.out.println("Titik Tujuan   : " + target.nodeName);
        System.out.println("Jalur Optimal  : \n" + pathStr.toString());
        System.out.printf("Total Jarak    : %.2f km\n\n", distances.get(target));

        System.out.println("[DETAIL LINTASAN]");
        if (path.size() == 1) {
            System.out.println("Anda sudah berada di kota tujuan.");
        } else {
            // Loop buat nampilin jarak satuan antar kota yang dilewatin
            for (int i = 0; i < path.size() - 1; i++) {
                MyVertex u = path.get(i);
                MyVertex v = path.get(i + 1);

                // Rumus ngitung jarak per rute: (Total jarak B) - (Total jarak A)
                double edgeWeight = distances.get(v) - distances.get(u);

                System.out.printf("%d. %s -> %s = %.2f km\n", (i + 1), u.nodeName, v.nodeName, edgeWeight);
            }
        }
        System.out.println();

        System.out.println("Program telah menelusuri graph. Jalur ini dipilih karena");
        System.out.printf(
                "akumulasi jarak sebesar %.2f km merupakan bobot (weight) paling kecil di antara kombinasi jalur lainnya.\n",
                distances.get(target));
    }

    public static void main(String[] args) {

        // Bikin kamus HashMap biar gampang nangkep input ketikan dari User.
        // Kalo user ketik "v1", bakal diterjemahin jadi Object MyVertex v1.
        Map<String, MyVertex> titik = new HashMap<>();

        // Deklarasi 65 Dealer Honda dan dimasukin ke dalam Kamus
        MyVertex v1 = new MyVertex("v1 MPM Dipenogoro Jember");
        titik.put("v1", v1);
        MyVertex v2 = new MyVertex("v2 Honda Besuki (Situbondo)");
        titik.put("v2", v2);
        MyVertex v3 = new MyVertex("v3 Honda Dunia Motor 1 (Sukabumi)");
        titik.put("v3", v3);
        MyVertex v4 = new MyVertex("v4 Agung Sakti Lumajang");
        titik.put("v4", v4);
        MyVertex v5 = new MyVertex("v5 MPM Basra Malang");
        titik.put("v5", v5);
        MyVertex v6 = new MyVertex("v6 Honda Sukorejo");
        titik.put("v6", v6);
        MyVertex v7 = new MyVertex("v7 Tirto Agung Mojokerto");
        titik.put("v7", v7);
        MyVertex v8 = new MyVertex("v8 Mega Persada Sidoarjo");
        titik.put("v8", v8);
        MyVertex v9 = new MyVertex("v9 Sinar Jaya Sidoarjo");
        titik.put("v9", v9);
        MyVertex v10 = new MyVertex("v10 Honda Surabaya Center");
        titik.put("v10", v10);
        MyVertex v11 = new MyVertex("v11 Bonanza Lamongan");
        titik.put("v11", v11);
        MyVertex v12 = new MyVertex("v12 MPM Honda Jombang");
        titik.put("v12", v12);
        MyVertex v13 = new MyVertex("v13 Centratama Blitar");
        titik.put("v13", v13);
        MyVertex v14 = new MyVertex("v14 Pusat Motor Nganjuk");
        titik.put("v14", v14);
        MyVertex v15 = new MyVertex("v15 Honda Ponorogo");
        titik.put("v15", v15);
        MyVertex v16 = new MyVertex("v16 Surya Mustika Madiun");
        titik.put("v16", v16);
        MyVertex v17 = new MyVertex("v17 MPM Tuban");
        titik.put("v17", v17);
        MyVertex v18 = new MyVertex("v18 Astra Motor Blora 1");
        titik.put("v18", v18);
        MyVertex v19 = new MyVertex("v19 Resmi Honda Ngawi");
        titik.put("v19", v19);
        MyVertex v20 = new MyVertex("v20 MPM Magetan");
        titik.put("v20", v20);
        MyVertex v21 = new MyVertex("v21 Central Sakti Wonogiri");
        titik.put("v21", v21);
        MyVertex v22 = new MyVertex("v22 Taruna Jaya Karanganyar");
        titik.put("v22", v22);
        MyVertex v23 = new MyVertex("v23 Astra Motor Sragen");
        titik.put("v23", v23);
        MyVertex v24 = new MyVertex("v24 Bintang Solo Slamet Riyadi");
        titik.put("v24", v24);
        MyVertex v25 = new MyVertex("v25 Honda Solo Baru");
        titik.put("v25", v25);
        MyVertex v26 = new MyVertex("v26 Naga Mas Sukoharjo");
        titik.put("v26", v26);
        MyVertex v27 = new MyVertex("v27 Astra Motor Klaten");
        titik.put("v27", v27);
        MyVertex v28 = new MyVertex("v28 Bintang Boyolali");
        titik.put("v28", v28);
        MyVertex v29 = new MyVertex("v29 Mobil Salatiga");
        titik.put("v29", v29);
        MyVertex v30 = new MyVertex("v30 Istana Jaya Ambarawa");
        titik.put("v30", v30);
        MyVertex v31 = new MyVertex("v31 Jaya Abadi Ungaran");
        titik.put("v31", v31);
        MyVertex v32 = new MyVertex("v32 Semarang Center");
        titik.put("v32", v32);
        MyVertex v33 = new MyVertex("v33 Nusantara Sakti Demak");
        titik.put("v33", v33);
        MyVertex v34 = new MyVertex("v34 Honda Kudus Jaya");
        titik.put("v34", v34);
        MyVertex v35 = new MyVertex("v35 Astra Motor Jepara");
        titik.put("v35", v35);
        MyVertex v36 = new MyVertex("v36 Honda Kusuma");
        titik.put("v36", v36);
        MyVertex v37 = new MyVertex("v37 Honda Mandalatama BSB");
        titik.put("v37", v37);
        MyVertex v38 = new MyVertex("v38 Astra Motor Wonosari");
        titik.put("v38", v38);
        MyVertex v39 = new MyVertex("v39 Utama Motor Yogyakarta");
        titik.put("v39", v39);
        MyVertex v40 = new MyVertex("v40 Resmi Honda Yogyakarta");
        titik.put("v40", v40);
        MyVertex v41 = new MyVertex("v41 Tunas Jaya Magelang");
        titik.put("v41", v41);
        MyVertex v42 = new MyVertex("v42 Mobil Honda Temanggung");
        titik.put("v42", v42);
        MyVertex v43 = new MyVertex("v43 Abadi Motor Parakan");
        titik.put("v43", v43);
        MyVertex v44 = new MyVertex("v44 Prima Kendal");
        titik.put("v44", v44);
        MyVertex v45 = new MyVertex("v45 Cendana Sukorejo");
        titik.put("v45", v45);
        MyVertex v46 = new MyVertex("v46 54 Motor Limpung");
        titik.put("v46", v46);
        MyVertex v47 = new MyVertex("v47 Astra Motor Wonosobo");
        titik.put("v47", v47);
        MyVertex v48 = new MyVertex("v48 Cendana Kebumen");
        titik.put("v48", v48);
        MyVertex v49 = new MyVertex("v49 Pekalongan Motor");
        titik.put("v49", v49);
        MyVertex v50 = new MyVertex("v50 Sanjaya Banjarnegara");
        titik.put("v50", v50);
        MyVertex v51 = new MyVertex("v51 Nusantara Jaya Banyumas");
        titik.put("v51", v51);
        MyVertex v52 = new MyVertex("v52 Sumber Cilacap");
        titik.put("v52", v52);
        MyVertex v53 = new MyVertex("v53 Mobil Purwokerto");
        titik.put("v53", v53);
        MyVertex v54 = new MyVertex("v54 Astra Purbalingga");
        titik.put("v54", v54);
        MyVertex v55 = new MyVertex("v55 Naga Mas Tegal");
        titik.put("v55", v55);
        MyVertex v56 = new MyVertex("v56 Mobil Ciayumajakuning1 (Cirebon)");
        titik.put("v56", v56);
        MyVertex v57 = new MyVertex("v57 Karya Perdana Indramayu");
        titik.put("v57", v57);
        MyVertex v58 = new MyVertex("v58 Daya Motor Majalengka");
        titik.put("v58", v58);
        MyVertex v59 = new MyVertex("v59 Prima Motor Kuningan");
        titik.put("v59", v59);
        MyVertex v60 = new MyVertex("v60 Netral Jaya Banjar");
        titik.put("v60", v60);
        MyVertex v61 = new MyVertex("v61 Bengkel Resmi Kawali");
        titik.put("v61", v61);
        MyVertex v62 = new MyVertex("v62 Netral Jaya Pangandaran");
        titik.put("v62", v62);
        MyVertex v63 = new MyVertex("v63 Daya Motor Tasikmalaya");
        titik.put("v63", v63);
        MyVertex v64 = new MyVertex("v64 Honda Ahmad Yani");
        titik.put("v64", v64);
        MyVertex v65 = new MyVertex("v65 Honda Bantul Motor");
        titik.put("v65", v65);
        MyVertex v66 = new MyVertex("v66 Honda Mitra Gemilang Fatmawati (Jaksel)");
        titik.put("v66", v66);

        // Buat Undirected Graph (parameter false)
        Graph<MyVertex> hondaGraph = new Graph<>(false);

        // Masukin daftar rute beserta bobotnya (jarak dalam km)
        hondaGraph.addEdge(v1, v2, 49.93);
        hondaGraph.addEdge(v1, v4, 53.31);
        hondaGraph.addEdge(v2, v3, 52.81);
        hondaGraph.addEdge(v3, v4, 41.64);
        hondaGraph.addEdge(v3, v6, 54.09);
        hondaGraph.addEdge(v4, v5, 66.70);
        hondaGraph.addEdge(v5, v6, 30.21);
        hondaGraph.addEdge(v3, v8, 68.75);
        hondaGraph.addEdge(v6, v7, 41.58);
        hondaGraph.addEdge(v7, v8, 28.87);
        hondaGraph.addEdge(v8, v9, 5.46);
        hondaGraph.addEdge(v9, v10, 18.44);
        hondaGraph.addEdge(v10, v11, 39.62);
        hondaGraph.addEdge(v7, v11, 41.09);
        hondaGraph.addEdge(v7, v12, 24.81);
        hondaGraph.addEdge(v18, v34, 66.46);
        hondaGraph.addEdge(v19, v20, 30.93);
        hondaGraph.addEdge(v20, v22, 50.98);
        hondaGraph.addEdge(v22, v23, 19.93);
        hondaGraph.addEdge(v22, v24, 16.95);
        hondaGraph.addEdge(v22, v25, 17.51);
        hondaGraph.addEdge(v21, v22, 23.56);
        hondaGraph.addEdge(v21, v26, 17.71);
        hondaGraph.addEdge(v24, v25, 4.10);
        hondaGraph.addEdge(v23, v24, 26.35);
        hondaGraph.addEdge(v24, v28, 19.72);
        hondaGraph.addEdge(v21, v27, 37.23);
        hondaGraph.addEdge(v25, v27, 25.08);
        hondaGraph.addEdge(v27, v28, 18.08);
        hondaGraph.addEdge(v21, v38, 39.36);
        hondaGraph.addEdge(v11, v17, 47.97);
        hondaGraph.addEdge(v5, v13, 52.80);
        hondaGraph.addEdge(v12, v13, 61.88);
        hondaGraph.addEdge(v13, v14, 54.25);
        hondaGraph.addEdge(v13, v15, 81.71);
        hondaGraph.addEdge(v12, v14, 24.10);
        hondaGraph.addEdge(v14, v16, 53.59);
        hondaGraph.addEdge(v15, v20, 19.13);
        hondaGraph.addEdge(v15, v21, 60.72);
        hondaGraph.addEdge(v16, v19, 26.93);
        hondaGraph.addEdge(v16, v20, 13.27);
        hondaGraph.addEdge(v19, v23, 45.50);
        hondaGraph.addEdge(v18, v19, 47.81);
        hondaGraph.addEdge(v17, v18, 70.28);
        hondaGraph.addEdge(v18, v33, 84.52);
        hondaGraph.addEdge(v28, v29, 30.70);
        hondaGraph.addEdge(v27, v40, 25.63);
        hondaGraph.addEdge(v29, v30, 10.57);
        hondaGraph.addEdge(v29, v42, 25.62);
        hondaGraph.addEdge(v30, v31, 14.22);
        hondaGraph.addEdge(v31, v32, 8.11);
        hondaGraph.addEdge(v31, v37, 9.40);
        hondaGraph.addEdge(v32, v36, 8.61);
        hondaGraph.addEdge(v36, v37, 7.54);
        hondaGraph.addEdge(v36, v44, 21.32);
        hondaGraph.addEdge(v38, v39, 30.50);
        hondaGraph.addEdge(v39, v40, 5.31);
        hondaGraph.addEdge(v39, v48, 78.80);
        hondaGraph.addEdge(v40, v41, 36.01);
        hondaGraph.addEdge(v41, v42, 18.48);
        hondaGraph.addEdge(v55, v59, 85.10);
        hondaGraph.addEdge(v53, v60, 103.0);
        hondaGraph.addEdge(v59, v61, 53.50);
        hondaGraph.addEdge(v60, v62, 62.80);
        hondaGraph.addEdge(v62, v63, 104.0);
        hondaGraph.addEdge(v63, v64, 108.0);
        hondaGraph.addEdge(v61, v64, 112.0);
        hondaGraph.addEdge(v58, v64, 101.0);
        hondaGraph.addEdge(v56, v57, 53.50);
        hondaGraph.addEdge(v57, v58, 70.20);
        hondaGraph.addEdge(v58, v59, 57.10);
        hondaGraph.addEdge(v53, v54, 19.20);
        hondaGraph.addEdge(v49, v55, 76.30);
        hondaGraph.addEdge(v65, v39, 6.67);
        hondaGraph.addEdge(v42, v43, 13.30);
        hondaGraph.addEdge(v43, v45, 23.00);
        hondaGraph.addEdge(v43, v47, 24.39);
        hondaGraph.addEdge(v44, v45, 25.16);
        hondaGraph.addEdge(v44, v46, 31.88);
        hondaGraph.addEdge(v45, v46, 15.76);
        hondaGraph.addEdge(v46, v49, 32.70);
        hondaGraph.addEdge(v49, v50, 96.30);
        hondaGraph.addEdge(v48, v51, 44.58);
        hondaGraph.addEdge(v50, v54, 43.70);
        hondaGraph.addEdge(v51, v52, 41.80);
        hondaGraph.addEdge(v51, v53, 14.60);
        hondaGraph.addEdge(v52, v53, 44.90);
        hondaGraph.addEdge(v54, v55, 81.90);
        hondaGraph.addEdge(v55, v56, 77.70);
        hondaGraph.addEdge(v66, v1, 2.00);
        hondaGraph.addEdge(v66, v2, 4.00);

        // Menyiapkan interaksi (input) dengan user lewat terminal
        Scanner scanner = new Scanner(System.in);
        System.out.println("SISTEM PENCARIAN RUTE TERPENDEK DEALER HONDA (B08)");
        System.out.println("======================================================================");
        System.out.println("                         DAFTAR KODE DEALER HONDA");

        // Looping untuk mencetak 65 data dengan 2 kolom (Biar layarnya ga kepanjangan)
        for (int i = 1; i <= 33; i++) {
            int col2 = i + 33;

            // Ambil data pake ternary operator (?), kalo kodenya gak ada dibiarin kosong
            // ("")
            String name1 = titik.containsKey("v" + i) ? titik.get("v" + i).nodeName : "";
            String name2 = titik.containsKey("v" + col2) ? titik.get("v" + col2).nodeName : "";

            System.out.printf(" %-40s | %-40s\n", name1, name2);
        }
        System.out
                .println("=========================================================================================\n");

        System.out.println("Gunakan kode 'v1' hingga 'v65' untuk mencari rute.");
        System.out.println("Ketik 'exit' atau 'keluar' untuk menghentikan program.");

        // Infinite loop (while true) biar user bisa ngecek rute berkali-kali tanpa
        // harus run ulang sampe dia exit
        while (true) {
            System.out.print("\nMasukkan kode Dealer AWAL (contoh: v1): ");
            String startCode = scanner.nextLine().trim().toLowerCase();

            // Validasi buat berhentiin program
            if (startCode.equals("exit") || startCode.equals("keluar")) {
                System.out.println("Terima kasih telah menggunakan program ini!");
                break;
            }

            System.out.print("Masukkan kode dealer tujuan: ");
            String targetCode = scanner.nextLine().trim().toLowerCase();

            // Nyocokin input ketikan user (misal "v12") sama object Vertex-nya dari Map
            // 'titik'
            MyVertex source = titik.get(startCode);
            MyVertex target = titik.get(targetCode);

            // Kalo user salah ngetik kode/kodenya ga ada, keluarin error jangan dibiarin
            // crash
            if (source == null || target == null) {
                System.out.println("\nERROR: Kode dealer tidak ditemukan!");
                System.out.println("Pastikan ketik dengan format 'v' diikuti angka (contoh: v12).\n");
                continue;
            }
            // Panggil method Dijkstra-nya
            printShortestRoute(hondaGraph, source, target);
        }

        scanner.close();
    }
}