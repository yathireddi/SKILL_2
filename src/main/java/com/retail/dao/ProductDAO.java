package com.retail.dao;

import com.retail.entity.Product;
import com.retail.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * ProductDAO — Data Access Object
 * --------------------------------
 * Contains all CRUD operations for the Product entity.
 *
 * Each method:
 *   1. Opens a Session from the SessionFactory
 *   2. Begins a Transaction
 *   3. Performs the DB operation
 *   4. Commits and closes the Session
 *   5. Handles exceptions with rollback
 */
public class ProductDAO {

    // ============================================================
    //  CREATE — Task 3: Insert a Product record
    // ============================================================

    /**
     * Saves a new product to the database.
     * Uses session.save() which calls INSERT SQL.
     */
    public void addProduct(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            session.save(product);   // INSERT INTO products (...)

            tx.commit();
            System.out.println("✅ Product added: " + product.getName()
                    + " (ID=" + product.getId() + ")");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Error adding product: " + e.getMessage());
        }
    }

    // ============================================================
    //  READ — Task 4: Retrieve a Product by ID
    // ============================================================

    /**
     * Fetches a single product by its primary key.
     * Uses session.get() which calls SELECT SQL.
     * Returns null if not found.
     */
    public Product getProductById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product product = session.get(Product.class, id);  // SELECT WHERE product_id = ?
            if (product != null) {
                System.out.println("✅ Product found with ID=" + id);
            } else {
                System.out.println("⚠️  No product found with ID=" + id);
            }
            return product;
        } catch (Exception e) {
            System.err.println("❌ Error fetching product: " + e.getMessage());
            return null;
        }
    }

    /**
     * Fetches ALL products from the database.
     * Uses HQL (Hibernate Query Language) instead of SQL.
     */
    public List<Product> getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // HQL uses class name (Product) not table name (products)
            List<Product> products = session.createQuery("FROM Product", Product.class).list();
            System.out.println("✅ Total products retrieved: " + products.size());
            return products;
        } catch (Exception e) {
            System.err.println("❌ Error fetching all products: " + e.getMessage());
            return null;
        }
    }

    // ============================================================
    //  UPDATE — Task 5: Update price or quantity
    // ============================================================

    /**
     * Updates the price of a product by its ID.
     * Uses session.get() to load, then modifies in-memory,
     * then session.update() to persist.
     */
    public void updatePrice(int id, double newPrice) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                double oldPrice = product.getPrice();
                product.setPrice(newPrice);
                session.update(product);  // UPDATE products SET price = ? WHERE product_id = ?
                tx.commit();
                System.out.println("✅ Price updated for ID=" + id
                        + " | $" + oldPrice + " → $" + newPrice);
            } else {
                System.out.println("⚠️  Product ID=" + id + " not found for price update.");
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Error updating price: " + e.getMessage());
        }
    }

    /**
     * Updates the quantity of a product by its ID.
     */
    public void updateQuantity(int id, int newQuantity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                int oldQty = product.getQuantity();
                product.setQuantity(newQuantity);
                session.update(product);  // UPDATE products SET quantity = ? WHERE product_id = ?
                tx.commit();
                System.out.println("✅ Quantity updated for ID=" + id
                        + " | " + oldQty + " → " + newQuantity + " units");
            } else {
                System.out.println("⚠️  Product ID=" + id + " not found for quantity update.");
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Error updating quantity: " + e.getMessage());
        }
    }

    // ============================================================
    //  DELETE — Task 6: Delete a discontinued product by ID
    // ============================================================

    /**
     * Deletes a product by its ID (discontinued product removal).
     * Uses session.delete() which calls DELETE SQL.
     */
    public void deleteProduct(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                session.delete(product);  // DELETE FROM products WHERE product_id = ?
                tx.commit();
                System.out.println("✅ Product deleted (discontinued): ID=" + id
                        + " | Name: " + product.getName());
            } else {
                System.out.println("⚠️  Product ID=" + id + " not found for deletion.");
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Error deleting product: " + e.getMessage());
        }
    }
}
