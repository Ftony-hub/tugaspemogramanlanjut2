/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugaspemogramanlanjutan2;

/**
 *
 * @author macbookprom12020
 */
public class Tugaspemogramanlanjutan2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String data[][] = {{"abdul", "085646668991", "kediri"}, {"kusno", "0856466668992", "trenggalek"},{"poniri", "0856466668999", "bojonegoro"}};
        //menampilkan judul tabel
        System.out.println("NAMA ALAMAT TELPON");
        System.out.println("___________________________");
        //perulangan untuk membaca setiap baris pada array data
        for (int a = 0; a<data .length; a++){
            String nama = data[a][0];
            String alamat = data [a][2];
            String telepon = data [a][1];
            
            //menampilkan nama dan spasi
            System.out.print (nama);
            for (int i = nama .length(); i < 10; i++){
                System.out.print(" ");
                
            }
            //menampilkan alamat dan spasi
            System.out.print (nama);
            for (int i = nama .length(); i < 15; i++){
                System.out.print(" ");
            }
            //menampilkan nomor telepon
            System.out.println(telepon);
            
            
            
        }

    }
    
}
