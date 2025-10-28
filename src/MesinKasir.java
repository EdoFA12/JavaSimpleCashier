import java.util.ArrayList;
import java.util.Scanner;

class Penjualan{
    ArrayList<String> namaBarang = new ArrayList<>();
    ArrayList<Integer> hargaBarang = new ArrayList<>();

    void menuPenjualan(){
        for (int i = 0; i < namaBarang.size(); i++) {
            System.out.println(i + 1 + "." + namaBarang.get(i) + " :" + " Harga " + hargaBarang.get(i));
        }
    }
}



public class MesinKasir {

    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);
        Penjualan penjualan = new Penjualan();
        penjualan.namaBarang.add("Gitar");
        penjualan.namaBarang.add("Piano");
        penjualan.namaBarang.add("Drum");
        penjualan.hargaBarang.add(150000);
        penjualan.hargaBarang.add(120000);
        penjualan.hargaBarang.add(300000);



        int[] pilih = new int [999];
        int[] jumlah = new int [999];
        int k = 0;
        int total = 0;
        boolean tambahMenu = true;

        while (tambahMenu) {
            System.out.println("Pembelian melebihi 400k akan mendapatkan Diskon 20%");
            penjualan.menuPenjualan();
            System.out.print("Anda Mau Beli Yang mana Brok : ");
            int pilihMenu = scanner.nextInt();
            pilih[k] = pilihMenu;
            System.out.print("Mau beli berapa BROO???? : ");
            int jumlahBarang = scanner.nextInt();
            jumlah[k] = jumlahBarang;
            System.out.println();
            System.out.println("Anda Membeli " + penjualan.namaBarang.get(pilih[k] - 1) + " Sebanyak " + jumlah[k]);

            int subtotal = jumlah[k] * penjualan.hargaBarang.get(pilih[k] - 1);
            System.out.println("Subtotalnya adalah RP." + subtotal);
            System.out.println();

            total+=subtotal;

            System.out.print("Apakah Ingin membeli lagi broow? ketik (y/n)");
            String pilihUlang = scanner.next();
            tambahMenu = pilihUlang.equals("y");
            k++;

        }

        System.out.println();
        System.out.print("Masukkan Jarak pengiriman (km) : ");
        int jarak = scanner.nextInt();
        int km = jarak * 1000;
        int totalAhir = km  + total;
        System.out.println("Total harga ongkir Rp." + km);
        System.out.println();


        System.out.println("Struk Pembayarnya:");
        for (int j =0; j < pilih.length; j++){
            if (pilih[j] == 0){
                break;
            }
            int totalPilih = pilih[j];
            int jml = jumlah[j];
            String nama = penjualan.namaBarang.get(totalPilih-1);
            int harga = penjualan.hargaBarang.get(totalPilih-1);
            int subtotal =jml * penjualan.hargaBarang.get(totalPilih-1);
            System.out.println( j+1+"." + " Nama barang "+ nama +" " + harga + " x " + jml+ " " + subtotal);
        }

        int diskon;
        if ( total >= 400000){
            diskon = total * 10 / 100;
            System.out.println( "Ongkir : " + km);
            System.out.println("Total Adalah : Rp." + totalAhir);
            System.out.println("Selamat anda mendapatkan Diskon sebesar 10% ");
            System.out.println("Total ahirnya adalah : Rp." + (totalAhir-diskon) );
        }else {
            System.out.println( "Ongkir : " + km);
            System.out.println("Total Adalah : Rp." + totalAhir);
        }


    }
}