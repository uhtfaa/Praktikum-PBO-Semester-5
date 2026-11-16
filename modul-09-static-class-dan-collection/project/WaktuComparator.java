package com.week9.Unguided;

import java.util.Comparator;

public class WaktuComparator implements Comparator<HasilEksperimen> {
    
    // Urutan: waktu training dari tercepat ke terlama
    @Override
    public int compare(HasilEksperimen h1, HasilEksperimen h2) {
        return h1.getWaktuTraining() - h2.getWaktuTraining();
    }
}
