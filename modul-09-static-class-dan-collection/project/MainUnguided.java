package com.week9.Unguided;

import java.util.*;
import java.util.stream.Collectors;

public class MainUnguided {
    public static void main(String[] args) {
        // List dengan generics
        List<HasilEksperimen> list = new ArrayList<>();
        list.add(new HasilEksperimen("Logistic Regression", 0.82, 12));
        list.add(new HasilEksperimen("Random Forest", 0.91, 45));
        list.add(new HasilEksperimen("SVM", 0.87, 60));
        list.add(new HasilEksperimen("KNN", 0.79, 5));
        list.add(new HasilEksperimen("Decision Tree", 0.84, 8));

        // 1. Jumlah eksperimen (static method)
        System.out.println("Jumlah eksperimen: " + HasilEksperimen.getJumlahEksperimen());

        // 2. Sorting dengan Comparable (akurasi tertinggi)
        Collections.sort(list);
        System.out.println("\nSorted by akurasi");
        list.forEach(System.out::println);

        // 3. Sorting dengan Comparator (waktu tercepat)
        Collections.sort(list, new WaktuComparator());
        System.out.println("\nSorted by waktu training");
        list.forEach(System.out::println);

        // 4. Filtering dengan lambda (akurasi minimal 0.85)
        System.out.println("\nModel dengan akurasi minimal 0.85");
        List<HasilEksperimen> hasilFilter = list.stream()
                .filter(h -> h.getAkurasi() >= 0.85)
                .collect(Collectors.toList());
        Collections.sort(hasilFilter); // urut akurasi, sesuai contoh output
        hasilFilter.forEach(System.out::println);

        // 5. Pencarian dengan lambda (null jika tidak ditemukan)
        System.out.println("\nPencarian model KNN");
        System.out.println(list.stream()
                .filter(h -> h.getNamaModel().equals("KNN"))
                .findFirst().orElse(null));
    }
}
