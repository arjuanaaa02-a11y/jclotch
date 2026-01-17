package com.example.jclothes;

public class Baju {

        private String id;
        private String merk;
        private int harga;

        public Baju(String id, String merk, int harga) {
            this.id = id;
            this.merk = merk;
            this.harga = harga;
        }

        public String getId() { return id; }
        public String getMerk() { return merk; }
        public int getHarga() { return harga; }

        @Override
        public String toString() {
            return id + " - " + merk + " (Rp" + harga + ")";
        }

}
