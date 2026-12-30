import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class Main {



    static void showWelcomeMessage (){
        System.out.println("\n" +
                "**************************************\n" +
                "Stok Takip Uygulamasına Hoşgeldiniz.\n" +
                "**************************************\n" );
    }

    static void showProductCount (int productCount){
        System.out.println("Ürün sayısı : " + productCount);
    }

    static double calculateStockValue(int quantity, double price){
        return quantity * price;
    }

    static void showProductNames (String[] names, int productCount){
        for (int i = 0; i < productCount; i++){
            System.out.println( (i+1) + ". Product: " + names[i]);
        }
    }

    static void listProducts(String[] codes, String[] names, double[] prices, int[] quantities, int[] criticalStockLevel, int productCount){

        for (int i = 0; i < productCount; i++) {    //şimdilik indeks 5e kdr
            System.out.println(codes[i]+ " - "+ names[i] +" - "+ prices[i] + "TL"+ " - " + quantities[i] + " Adet" +
                    " - "+ "Kritik: " + criticalStockLevel[i]);
        }
    }
    static int addProduct(String[] codes, String[] names, double[] prices, int[] quantities,int[] criticalStockLevels, int productCount, Scanner scan){

        if(productCount  >= names.length){
            System.out.println("Ürün kapasitesi dolu.");
            return productCount;
        }

        System.out.println("Ürünün kodunu giriniz: ");
            codes[productCount] = scan.nextLine();

        System.out.println("Ürünün adını giriniz: ");
            names[productCount] = scan.nextLine();

        System.out.println("Ürünün fiyatını giriniz: ");
            prices[productCount] = scan.nextDouble();
            scan.nextLine();
        System.out.println("Ürünün stok adedini giriniz: ");
            quantities[productCount] = scan.nextInt();
            scan.nextLine();
        System.out.println("Ürünün kritik stok seviyesini giriniz: ");
            criticalStockLevels[productCount] = scan.nextInt();
            scan.nextLine();


        productCount++;
        return productCount;
    }

    static int findProductIndex(String[] codes, String productCode, int productCount){
        for(int i = 0; i<productCount; i++){
            if(codes[i].equalsIgnoreCase(productCode)){
                return i;

            }
        }

        return -1;
    }


    static void stockIn(String[] codes, int productCount, Scanner scan, int[] quantities){

        System.out.println("Stok girmek istediğiniz ürün kodunu giriniz: ");
        String productCode = scan.nextLine();

        int aranan = findProductIndex(codes, productCode, productCount);

        if (aranan != -1) {
            System.out.println("eklenecek miktarı giriniz.");
            int eklenecek = scan.nextInt();
            scan.nextLine();

            if (eklenecek > 0) {
                quantities[aranan] += eklenecek;
            } else {
                System.out.println("Sıfırdan büyük bir miktar giriniz.");
            }
        } else {
            System.out.println("ürün bulunamadı.");
        }
    }

    static void stockOut(String[] codes, Scanner scan, int[] quantities,int[] criticalStockLevels, int productCount){

        System.out.println("Stok çıkmak istediğiniz ürün kodunu giriniz: ");
        String productCode = scan.nextLine();
        int aranan = findProductIndex(codes,productCode,productCount);

        if (aranan != -1) {
            System.out.println("Azaltılacak miktarı giriniz: ");
            int azaltacak = scan.nextInt();
            scan.nextLine();
            if (azaltacak > 0) {
                if(quantities[aranan] < azaltacak){
                    System.out.println("Çıkarılacak miktar stoktan fazla olamaz.");
                }
                else {
                quantities[aranan] -= azaltacak;
                    if(quantities[aranan] == 0 ){
                        System.out.println("Stok Tükendi.");
                    }
                    else if(quantities[aranan] <= criticalStockLevels[aranan]){
                        System.out.println("Ürün stoğu kritik seviyede. " + quantities[aranan]);
                    }
                }

            }
            else {
                System.out.println("Geçerli bir değer giriniz.");
            }
        }
        else {
            System.out.println("Ürün bulunamadı.");
        }
    }

    static void showMenu(){
        System.out.println("========== STOK TAKİP SİSTEMİ ==========\n" +
                "\n" +
                "1- Ürün Ekle\n" +
                "2- Ürünleri Listele\n" +
                "3- Ürün Ara\n" +
                "4- Stok Girişi\n" +
                "5- Stok Çıkışı\n" +
                "0- Çıkış\n" +
                "\n" +
                "=======================================\n" +
                "Seçiminiz:");
    }






    public static void main (String[]args) {
    Scanner scan = new Scanner(System.in);

    int productCount = 0;
    final int MAX_PRODUCT_COUNT = 50;

    String[] names = new String[MAX_PRODUCT_COUNT];
    String[] codes = new String[MAX_PRODUCT_COUNT];
    double[] prices = new double[MAX_PRODUCT_COUNT];
    int[] quantities = new int[MAX_PRODUCT_COUNT];
    int[] criticalStockLevel = new int[MAX_PRODUCT_COUNT];

    codes[0] = "URN-001";
    names[0] = "Tablet";
    prices[0] = 8500.50;
    quantities[0] = 15;
    criticalStockLevel[0] = 5;
    productCount++;


    codes[1] = "URN-002";
    names[1] = "Bilgisayar";
    prices[1] = 25000.00;
    quantities[1] = 8;
    criticalStockLevel[1] = 3;
    productCount++;

    codes[productCount] = "URN-003";
    names[productCount] = "Klavye";
    prices[productCount] = 1250.75;
    quantities[productCount] = 25;
    criticalStockLevel[productCount] = 10;
    productCount++;

        // listProducts(codes, names, prices, quantities, criticalStockLevel, productCount);
        // stockIn(codes, productCount, scan, quantities);
        // stockOut(codes, scan, quantities, criticalStockLevel, productCount);
        // listProducts(codes, names, prices, quantities, criticalStockLevel, productCount);

       // showProductNames(names, productCount);

        // productCount = addProduct(codes, names, prices, quantities, criticalStockLevel, productCount, scan);


        // double tabletStokDegeri = calculateStockValue(quantities[0],prices[0]);
        // System.out.println("Tablet toplam stok değeri:" + tabletStokDegeri + "TL");

        // showProductNames(names, productCount);

      /*  System.out.println("aramak istediğiniz ürün kodunu giriniz (Örnek: URN-001): ");
        String araacak = scan.nextLine();

        int arananIndex = findProductIndex(codes, araacak, productCount);
        if(arananIndex == -1){
            System.out.println("Aradığınız ürün bulunamadı !");
        }
        else {
        System.out.println("Aradığnız ürün: " + names[arananIndex]); }

        */


    /* Lab 2 - Tek ürünlü menü
    String code;
    String name;
    double price;
    int quantity;
    int criticalLevel;
    double totalStockValue;
    boolean isRunning = true;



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
    */

        showWelcomeMessage();
       //  showProductCount(productCount);

        // Lab 3 - Çoklu ürün menüsü


        boolean isRunning = true ;

        while(isRunning){
            showMenu();
            int tercih = scan.nextInt();
            scan.nextLine();

            switch (tercih){
                case 1:
                    System.out.println("İşlem : Ürün eklem");
                    productCount = addProduct(codes,names,prices,quantities,criticalStockLevel,productCount,scan);
                    break;

                case 2:
                    listProducts(codes,names,prices,quantities,criticalStockLevel,productCount);
                    break;

                case 3:
                    System.out.print("Aramak istediğiniz ürünün kodunu giriniz: ");
                    String productCode = scan.nextLine();
                    int index = findProductIndex(codes, productCode, productCount);
                    if (index == -1) {
                        System.out.println("Ürün bulunamadı.");
                    } else {
                        System.out.println("Ürün kodu: " + codes[index]);
                        System.out.println("Ürün adı: " + names[index]);
                        System.out.println("Fiyat: " + prices[index] + " TL");
                        System.out.println("Stok miktarı: " + quantities[index]);
                        System.out.println("Kritik stok seviyesi: " + criticalStockLevel[index]);
                    }
                    break;

                case 4:
                    stockIn(codes,productCount,scan,quantities);
                    break;

                case 5:
                    stockOut(codes,scan,quantities,criticalStockLevel,productCount);
                    break;
                case 0:
                    System.out.println("Çıkış Yapılıyor...");
                    isRunning = false;
                    break;

                default:
                    System.out.print("Geçersiz işlem. Lütfen Geçerli işlem giriniz." +
                            "Örneğin 1 2 3 4 5 ");
                    break;
            }
        }

    }
}

