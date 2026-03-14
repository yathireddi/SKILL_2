package com.retail.main;

import com.retail.dao.ProductDAO;
import com.retail.entity.Product;
import com.retail.util.HibernateUtil;

import java.util.List;

/**
 * ============================================================
 *  MainApp — Retail Inventory System (Hibernate CRUD Lab)
 * ============================================================
 *  Run this class to execute all CRUD tasks:
 *
 *  Task 3 → INSERT multiple products
 *  Task 4 → SELECT product by ID
 *  Task 5 → UPDATE price and quantity
 *  Task 6 → DELETE discontinued product
 *  Task 7 → ID generation strategy is shown in Product.java
 * ============================================================
 */
public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        printBanner("HIBERNATE CRUD - RETAIL INVENTORY SYSTEM");

        // =====================================================
        //  TASK 3: INSERT — Add multiple Product records
        // =====================================================
        printSection("TASK 3 — INSERT: Adding products to database");

        Product p1 = new Product("Laptop",       "Dell Inspiron 15, 8GB RAM, 512GB SSD",  75000.00, 10);
        Product p2 = new Product("Wireless Mouse","Logitech M235, 2.4GHz, Plug & Play",    1500.00, 50);
        Product p3 = new Product("USB-C Hub",    "7-in-1 Hub, HDMI, USB 3.0, SD Card",    2500.00, 30);
        Product p4 = new Product("Monitor",      "Samsung 24\" FHD IPS, 75Hz",            18000.00, 15);
        Product p5 = new Product("Keyboard",     "Mechanical, RGB Backlit, TKL Layout",    3500.00, 25);

        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);
        dao.addProduct(p4);
        dao.addProduct(p5);

        // =====================================================
        //  TASK 4: SELECT — Retrieve a product by ID
        // =====================================================
        printSection("TASK 4 — SELECT: Retrieve product by ID");

        System.out.println("\n>> Fetching product with ID = " + p1.getId());
        Product fetched = dao.getProductById(p1.getId());
        if (fetched != null) System.out.println(fetched);

        System.out.println("\n>> Fetching ALL products:");
        List<Product> all = dao.getAllProducts();
        if (all != null) {
            for (Product p : all) System.out.println(p);
        }

        // =====================================================
        //  TASK 5: UPDATE — Modify price and quantity
        // =====================================================
        printSection("TASK 5 — UPDATE: Modify price and quantity");

        System.out.println("\n>> Updating PRICE of Laptop (ID=" + p1.getId() + ")");
        dao.updatePrice(p1.getId(), 69999.00);

        System.out.println("\n>> Updating QUANTITY of Wireless Mouse (ID=" + p2.getId() + ")");
        dao.updateQuantity(p2.getId(), 75);

        System.out.println("\n>> Verifying updates — Fetching updated records:");
        Product updatedLaptop = dao.getProductById(p1.getId());
        if (updatedLaptop != null) System.out.println(updatedLaptop);

        Product updatedMouse = dao.getProductById(p2.getId());
        if (updatedMouse != null) System.out.println(updatedMouse);

        // =====================================================
        //  TASK 6: DELETE — Remove discontinued product by ID
        // =====================================================
        printSection("TASK 6 — DELETE: Remove discontinued product");

        System.out.println("\n>> Deleting USB-C Hub (discontinued) — ID=" + p3.getId());
        dao.deleteProduct(p3.getId());

        System.out.println("\n>> Verifying deletion — Fetching deleted ID=" + p3.getId());
        dao.getProductById(p3.getId());  // Should print "not found"

        System.out.println("\n>> Remaining products after deletion:");
        List<Product> remaining = dao.getAllProducts();
        if (remaining != null) {
            for (Product p : remaining) System.out.println(p);
        }

        // =====================================================
        //  TASK 7: ID GENERATION STRATEGY (observation note)
        // =====================================================
        printSection("TASK 7 — ID GENERATION STRATEGY OBSERVATION");

        System.out.println("  Current strategy: GenerationType.AUTO");
        System.out.println("  Generated IDs for inserted products:");
        System.out.println("    Laptop       ID = " + p1.getId());
        System.out.println("    Wireless Mouse ID = " + p2.getId());
        System.out.println("    USB-C Hub    ID = " + p3.getId());
        System.out.println("    Monitor      ID = " + p4.getId());
        System.out.println("    Keyboard     ID = " + p5.getId());
        System.out.println();
        System.out.println("  To change strategy, open Product.java and");
        System.out.println("  switch the @GeneratedValue annotation.");
        System.out.println("  Strategies available: AUTO, IDENTITY, SEQUENCE");

        // =====================================================
        //  SHUTDOWN
        // =====================================================
        HibernateUtil.shutdown();

        printBanner("LAB COMPLETE!");
    }

    // -------------------------------------------------------
    //  Helper methods for console formatting
    // -------------------------------------------------------
    private static void printBanner(String text) {
        String line = "=".repeat(60);
        System.out.println("\n" + line);
        System.out.println("  " + text);
        System.out.println(line + "\n");
    }

    private static void printSection(String title) {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("  " + title);
        System.out.println("------------------------------------------------------------");
    }
}
