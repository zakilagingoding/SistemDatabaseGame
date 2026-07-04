/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

public class Game {
    private String nama;
    private String harga;
    private String spesifikasiMinimum;
    private String spesifikasiMaksimum;

    // Constructor untuk inisialisasi data
    public Game(String nama, String harga, String spesifikasiMinimum, String spesifikasiMaksimum) {
        this.nama = nama;
        this.harga = harga;
        this.spesifikasiMinimum = spesifikasiMinimum;
        this.spesifikasiMaksimum = spesifikasiMaksimum;
    }

    // Getter untuk masing-masing atribut
    public String getNama() { 
        return nama; 
    }
    
    public String getHarga() { 
        return harga; 
    }
    
    public String getSpesifikasiMinimum() { 
        return spesifikasiMinimum; 
    }
    
    public String getSpesifikasiMaksimum() { 
        return spesifikasiMaksimum; 
    }
}
