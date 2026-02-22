package miniproject2;
import java.util.Scanner;

class Product {
    String name;
    String color;
    int price;
}

public class Miniproject2{

    static Scanner sc = new Scanner(System.in);

    // ANSI COLORS
    static final String RESET = "\u001B[0m";
    static final String CYAN = "\u001B[36m";
    static final String YELLOW = "\u001B[33m";
    static final String GREEN = "\u001B[32m";
    static final String PURPLE = "\u001B[35m";
    static final String BLUE = "\u001B[34m";
    static final String RED = "\u001B[31m";

    static Product[] cart = new Product[100];
    static int cartCount = 0;
    static int totalAmount = 0;

    public static void main(String[] args) {
        while (true) {
            System.out.println(CYAN + "\n===== MAIN CATEGORIES =====" + RESET);
            System.out.println("1. Home Baker");
            System.out.println("2. Electronics");
            System.out.println("3. Fashion");
            System.out.println("4. Household");
            System.out.println("5. Cosmetics");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");
            System.out.print("Select an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> homeBaker();
                case 2 -> electronics();
                case 3 -> fashion();
                case 4 -> household();
                case 5 -> cosmetics();
                case 6 -> checkout();
                case 7 -> {
                    System.out.println(BLUE + "Thank you for shopping 😊" + RESET);
                    return;
                }
                default -> System.out.println(RED + "Invalid option" + RESET);
            }
        }
    }

    // ================= HOME BAKER =================
    static void homeBaker() {
        while (true) {
            System.out.println(YELLOW + "\n--- Home Baker ---" + RESET);
            System.out.println("1. Cakes");
            System.out.println("2. Desserts");
            System.out.println("3. Pastry");
            System.out.println("4. Biscuits");
            System.out.println("5. Back");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> showProducts(new String[]{
                        "Chocolate Cake","Vanilla Cake","Black Forest Cake","White Forest Cake",
                        "Red Velvet Cake","Pineapple Cake","Butterscotch Cake",
                        "Strawberry Cake","Fruit Cake","Coffee Cake"
                });
                case 2 -> showProducts(new String[]{
                        "Brownies","Cupcake","Muffins","Donuts","Cheesecake",
                        "Ice Cream","Pudding","Custard","Tiramisu","Mousse"
                });
                case 3 -> showProducts(new String[]{
                        "Chocolate Pastry","Black Forest Pastry","Pineapple Pastry",
                        "Butterscotch Pastry","Strawberry Pastry","Vanilla Cream Pastry",
                        "Red Velvet Pastry","Coffee Pastry","Fruit Pastry","Caramel Pastry"
                });
                case 4 -> showProducts(new String[]{
                        "Butter Biscuit","Chocolate Biscuit","Oat Biscuit","Digestive Biscuit",
                        "Almond Biscuit","Cashew Biscuit","Honey Biscuit",
                        "Milk Biscuit","Cream Biscuit","Sugar Free Biscuit"
                });
                case 5 -> { return; }
            }
        }
    }

    // ================= ELECTRONICS =================
    static void electronics() {
        while (true) {
            System.out.println(YELLOW + "\n--- Electronics ---" + RESET);
            System.out.println("1. Phones");
            System.out.println("2. Tablets");
            System.out.println("3. Headphones");
            System.out.println("4. Smart Watches");
            System.out.println("5. Back");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> showProducts(new String[]{
                        "iPhone 14","Samsung Galaxy S23","OnePlus 11","Redmi Note 13",
                        "Realme GT Neo","Vivo V27","Oppo Reno 10",
                        "Nothing Phone 2","Motorola Edge 40","Poco X5 Pro"
                });
                case 2 -> showProducts(new String[]{
                        "iPad 10th Gen","Samsung Galaxy Tab S9","Lenovo Tab P11",
                        "Realme Pad","Redmi Pad","Xiaomi Pad 6",
                        "OnePlus Pad","Honor Pad","Nokia T21","Micromax Canvas"
                });
                case 3 -> showProducts(new String[]{
                        "Boat Rockerz","Sony WH-1000XM4","JBL Tune 760",
                        "Noise Cancelling 450","Sennheiser HD 450",
                        "Realme Buds","OnePlus Buds","Apple AirPods",
                        "Skullcandy Crusher","Bose QC45"
                });
                case 4 -> showProducts(new String[]{
                        "Apple Watch SE","Samsung Galaxy Watch 6","Noise ColorFit",
                        "FireBoltt Ninja","Boat Xtend","Amazfit GTS",
                        "Fossil Gen 6","Fitbit Versa","Garmin Venu","Realme Watch"
                });
                case 5 -> { return; }
            }
        }
    }

    // ================= FASHION =================
    static void fashion() {
        while (true) {
            System.out.println(YELLOW + "\n--- Fashion ---" + RESET);
            System.out.println("1. Clothing");
            System.out.println("2. Accessories");
            System.out.println("3. Footwear");
            System.out.println("4. Beauty & Personal Care");
            System.out.println("5. Back");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> showProducts(new String[]{
                        "BIBA Kurta","Roadster Shirt","Levis Jeans","Nike T-Shirt",
                        "Adidas Track Pant","Puma Hoodie","Allen Solly Blazer",
                        "Zara Top","H&M Dress","FabIndia Saree"
                });
                case 2 -> showProducts(new String[]{
                        "Titan Watch","Fastrack Sunglasses","Wildcraft Backpack",
                        "Caprese Handbag","Skybags Trolley","RayBan Glasses",
                        "Allen Solly Belt","Puma Cap","Nike Socks","Tommy Wallet"
                });
                case 3 -> showProducts(new String[]{
                        "Nike Running Shoes","Adidas Sneakers","Puma Sports Shoes",
                        "Bata Formal Shoes","Woodland Boots","Skechers Trainers",
                        "Campus Shoes","Asian Shoes","Reebok Shoes","Fila Sneakers"
                });
                case 4 -> showProducts(new String[]{
                        "Lakme Face Cream","Mamaearth Face Wash","Biotique Cleanser",
                        "Nivea Lotion","Vaseline Moisturizer","Plum Serum",
                        "WOW Shampoo","Dove Conditioner","Ponds Cream","Himalaya Gel"
                });
                case 5 -> { return; }
            }
        }
    }

    // ================= HOUSEHOLD =================
    static void household() {
        while (true) {
            System.out.println(YELLOW + "\n--- Household ---" + RESET);
            System.out.println("1. Housekeeping");
            System.out.println("2. Kitchen Management");
            System.out.println("3. Food Nutrition");
            System.out.println("4. Home Furnishing");
            System.out.println("5. Back");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> showProducts(new String[]{
                        "Floor Cleaner","Bathroom Cleaner","Broom Stick",
                        "Dustbin","Mop Set","Cleaning Cloth",
                        "Scrubber","Liquid Detergent","Hand Wash","Phenyl"
                });
                case 2 -> showProducts(new String[]{
                        "Prestige Cooker","Butterfly Mixer","Pigeon Stove",
                        "Philips Kettle","Prestige Induction","Milton Flask",
                        "Cello Containers","Knife Set","Gas Lighter","Chopping Board"
                });
                case 3 -> showProducts(new String[]{
                        "Dry Fruits Combo","Protein Powder","Oats Pack",
                        "Almonds","Cashews","Walnuts","Dates",
                        "Raisins","Chia Seeds","Flax Seeds"
                });
                case 4 -> showProducts(new String[]{
                        "Bedsheet","Curtains","Sofa Cover","Carpet",
                        "Pillow Set","Blanket","Mattress",
                        "Doormat","Wall Clock","Table Lamp"
                });
                case 5 -> { return; }
            }
        }
    }

    // ================= COSMETICS =================
    static void cosmetics() {
        while (true) {
            System.out.println(YELLOW + "\n--- Cosmetics ---" + RESET);
            System.out.println("1. Skin Cosmetics");
            System.out.println("2. Makeup Cosmetics");
            System.out.println("3. Eye Cosmetics");
            System.out.println("4. Lip Cosmetics");
            System.out.println("5. Back");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> showProducts(new String[]{
                        "Lakme Cream","Mamaearth Moisturizer","Plum Serum",
                        "Biotique Lotion","Cetaphil Cleanser","Minimalist Serum",
                        "Nivea Soft","Ponds Gel","Himalaya Cream","WOW Face Gel"
                });
                case 2 -> showProducts(new String[]{
                        "Maybelline Foundation","Lakme Compact","Swiss Beauty Primer",
                        "MAC Foundation","Sugar Highlighter","Faces Canada Blush",
                        "Kay Beauty Stick","Colorbar Base","Blue Heaven Base","Elle18 Base"
                });
                case 3 -> showProducts(new String[]{
                        "Lakme Kajal","Maybelline Mascara","Swiss Beauty Eyeliner",
                        "MAC Eye Shadow","Sugar Kohl","Colorbar Eye Pencil",
                        "Faces Canada Liner","Plum Kajal","Elle18 Kajal","Blue Heaven Kajal"
                });
                case 4 -> showProducts(new String[]{
                        "Maybelline Lipstick","Lakme Lip Gloss","Sugar Matte Lipstick",
                        "MAC Ruby Woo","Colorbar Crayon","Faces Canada Lipstick",
                        "Plum Lip Balm","Nivea Lip Care","Revlon Lipstick","Elle18 Lip Color"
                });
                case 5 -> { return; }
            }
        }
    }

    // ================= PRODUCT DISPLAY =================
    static void showProducts(String[] names) {

        String[] colors = {
                "Red","Blue","Green","Yellow","Purple",
                "Pink","Black","White","Brown","Grey"
        };

        Product[] products = new Product[10];

        System.out.println(GREEN + "\n--- PRODUCTS ---" + RESET);

        for (int i = 0; i < 10; i++) {
            products[i] = new Product();
            products[i].name = names[i];
            products[i].color = colors[i];
            products[i].price = 500 + i * 150;

            System.out.println((i + 1) + ". " + products[i].name +
                    " | Color: " + products[i].color +
                    " | Price: ₹" + products[i].price);
        }

        System.out.print("Select product (0 to back): ");
        int sel = sc.nextInt();

        if (sel > 0 && sel <= 10) {
            productOptions(products[sel - 1]);
        }
    }

    // ================= PRODUCT OPTIONS =================
    static void productOptions(Product p) {

        System.out.println(BLUE + "\nSelected: " + p.name + RESET);
        System.out.println("1. Add to Cart");
        System.out.println("2. Buy Now");
        System.out.println("3. Cancel");

        int op = sc.nextInt();

        if (op == 1) {
            cart[cartCount++] = p;
            totalAmount += p.price;
            System.out.println(PURPLE + "Added to cart ✅" + RESET);
        } 
        else if (op == 2) {
            payment(p);
        }
    }

    // ================= PAYMENT (BUY NOW) =================
    static void payment(Product p) {

        System.out.println(BLUE + "\nPayment Options" + RESET);
        System.out.println("1. UPI");
        System.out.println("2. Net Banking");
        System.out.println("3. Cash on Delivery");

        int pay = sc.nextInt();
        sc.nextLine();

        if (pay == 1) {
            System.out.print("UPI ID: ");
            sc.nextLine();
            System.out.print("Name: ");
            sc.nextLine();
        } 
        else if (pay == 2) {
            System.out.print("Account Holder Name: ");
            sc.nextLine();
            System.out.print("Account Number: ");
            sc.nextLine();
            System.out.print("IFSC Code: ");
            sc.nextLine();
        } 
        else if (pay == 3) {
            System.out.print("Name: ");
            sc.nextLine();
            System.out.print("Address: ");
            sc.nextLine();
            System.out.print("Phone Number: ");
            sc.nextLine();
        }

        System.out.println(GREEN + "Payment Successful for " + p.name + " ✅" + RESET);
        System.out.println(PURPLE + "Item purchased using Buy Now (not added to cart)" + RESET);
    }

    // ================= CHECKOUT (RECEIPT FORMAT) =================
 // ================= CHECKOUT (RECEIPT + GST) =================
    static void checkout() {

        System.out.println(PURPLE + "\n============================================" + RESET);
        System.out.println(CYAN + "              CODEGUID E-COMMERCE             " + RESET);
        System.out.println("        No 0000 Address Line One              ");
        System.out.println("        Address Line 02 INDIA                 ");
        System.out.println("        www.ecommerce-demo.com                ");
        System.out.println("        +91 90000 00000                       ");
        System.out.println(PURPLE + "============================================" + RESET);

        if (cartCount == 0) {
            System.out.println(RED + "❌ Cart is empty" + RESET);
            return;
        }

        System.out.printf(GREEN + "%-25s %10s\n" + RESET, "Item Name", "Price");
        System.out.println("--------------------------------------------");

        for (int i = 0; i < cartCount; i++) {
            System.out.printf("%-25s %10d\n", cart[i].name, cart[i].price);
        }

        System.out.println("--------------------------------------------");

        double gstRate = 0.15; // 15% GST
        double gstAmount = totalAmount * gstRate;
        double grandTotal = totalAmount + gstAmount;

        System.out.printf("%-25s %10d\n", "Sub Total:", totalAmount);
        System.out.printf("%-25s %10.2f\n", "GST (18%):", gstAmount);
        System.out.println("--------------------------------------------");
        System.out.printf(GREEN + "%-25s %10.2f\n" + RESET, "Total Amount:", grandTotal);
        System.out.println("--------------------------------------------");

        System.out.println(YELLOW + "Payment Method:" + RESET);
        System.out.println("1. UPI");
        System.out.println("2. Net Banking");
        System.out.println("3. Cash");

        int pay = sc.nextInt();
        sc.nextLine();

        double cashPaid = grandTotal;

        if (pay == 1) {
            System.out.println("Select UPI App:");
            System.out.println("1. PhonePe");
            System.out.println("2. Paytm");
            sc.nextInt();
            sc.nextLine();
            System.out.print("Enter UPI ID: ");
            sc.nextLine();
        }
        else if (pay == 2) {
            System.out.print("Account Number: ");
            sc.nextLine();
            System.out.print("IFSC Code: ");
            sc.nextLine();
        }
        else if (pay == 3) {
            System.out.print("Enter Cash Given: ");
            cashPaid = sc.nextDouble();
            sc.nextLine();
        }

        double balance = cashPaid - grandTotal;

        System.out.println("--------------------------------------------");
        System.out.printf("%-25s %10.2f\n", "Cash Paid:", cashPaid);
        System.out.printf("%-25s %10.2f\n", "Balance:", balance);
        System.out.println(PURPLE + "============================================" + RESET);
        System.out.println(GREEN + "          ORDER SUCCESSFUL ✅                " + RESET);
        System.out.println(PURPLE + "============================================" + RESET);
        System.out.println("        SOFTWARE BY : CODEGUID               ");
        System.out.println("        CONTACT : support@codeguid.com       ");
        System.out.println(PURPLE + "============================================" + RESET);

        cartCount = 0;
        totalAmount = 0;
    }

}