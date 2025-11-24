package Materi;

import java.util.ArrayList;

public class List {
    public static void main(String[] args) {
        ArrayList<String> nama = new ArrayList<>(); // membuat ArrayList baru
        nama.add("Ani"); // menambah elemen
        nama.add("Budi");
        nama.add("Cici");
        System.out.println("ArrayList berisi : " + nama.size() + " yaitu : " + nama);
        nama.clear(); // mengosongkan list
    }
}
