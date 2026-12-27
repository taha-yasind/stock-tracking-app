import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class Main {


    public static void main (String[]args) {

        System.out.println("Stok Takip Uygulamasına Hoşgeldin.");

    String code;
    String name;
    double price;
    int quantity;
    int criticalLevel;
    double totalStockValue;
    boolean isRunning = true;

    Scanner scan = new Scanner(System.in);
        System.out.println("**************************************.");
        System.out.println("Stok Takip Uygulamasına Hoşgeldiniz.");
        System.out.println("**************************************.");

        String menü = "1-Bilgileri Göster. \n" +
                "2.Stok Girisi \n" +
                "3.Stok Cıkısı \n" +
                "4. Menuden Cık";
        int kullaniciTercihi ;


        System.out.print("Ürünün Adını giriniz: ");
        name = scan.nextLine();

        System.out.print("Ürünün kodunu giriniz: ");
        code = scan.nextLine();

        System.out.print("Ürünün fiyatını giriniz: ");
        price = scan.nextDouble();

        System.out.print("Ürünün Adetini giriniz: ");
        quantity = scan.nextInt();

        System.out.print("Ürünün kritik stok adetini giriniz: ");
        criticalLevel = scan.nextInt();

    while(isRunning) {

        System.out.println(menü);
        System.out.println("Yapmak istediginiz islemi seciniz.");
        kullaniciTercihi = scan.nextInt();

        switch(kullaniciTercihi){
            case 1:
                totalStockValue = price * quantity;
                System.out.print("Girilen Ürün Bilgileri: " +
                        "Ürün Adı: "+ name + "\n" +
                        "Ürün Kodu: "+ code + "\n" +
                        "Ürün Fiyatı: " + price +" \n" +
                        "Ürün Adet: " + quantity +" \n" +
                        "Ürün Kritik Stok: " + criticalLevel+ "\n" +
                        "Ürün Stok Ücreti: " + totalStockValue) ;
                break;
            case 2:
              int eklenecekMiktar;
                System.out.println("Eklenecek miktarı giriniz: ");
                eklenecekMiktar = scan.nextInt();
              if(eklenecekMiktar > 0 ){
                  quantity += eklenecekMiktar;
                  System.out.println(quantity);
                  break;
              }
              else
                  System.out.println("Miktar sıfırdan büyük olmalı.");
                break;
            case 3:
                int cıkarılacakMiktar;
                System.out.println("Miktar giriniz: ");
                cıkarılacakMiktar = scan.nextInt();

                if (cıkarılacakMiktar <= 0){
                    System.out.println("Geçersiz Miktar.");
                }
                else if(cıkarılacakMiktar > quantity){
                    System.out.println("Yetersiz Stok.");
                }
                else{
                    quantity -= cıkarılacakMiktar;
                System.out.println(quantity);

                    if (quantity == 0){
                    System.out.println("Stok Tükendi." + quantity);
                    } else if (quantity != 0 && quantity <= criticalLevel) {
                        System.out.println("Kritik stok seviyesi. " + quantity);
                    }
                }
                break;
            case 4:
                isRunning = false;
                break;

            default:
                System.out.println("Gecersiz islem girisi");
                break;
        }


    }


    }


}

