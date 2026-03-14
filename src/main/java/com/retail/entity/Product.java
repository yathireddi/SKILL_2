package com.retail.entity;

import javax.persistence.*;

/**
 * ============================================================
 *  Product Entity — Retail Inventory System
 * ============================================================
 *  JPA Annotations used:
 *    @Entity       — marks this class as a Hibernate entity
 *    @Table        — maps to the "products" table in DB
 *    @Id           — marks the primary key field
 *    @GeneratedValue — auto-generates the primary key
 *    @Column       — maps field to a specific column
 * ============================================================
 *
 *  ID GENERATION STRATEGIES (Task 7 — Note):
 *  ------------------------------------------
 *  Three strategies are shown below (only ONE is active).
 *  Uncomment the strategy you want to observe.
 *
 *  STRATEGY 1: AUTO (default — Hibernate picks the strategy)
 *    @GeneratedValue(strategy = GenerationType.AUTO)
 *    IDs: 1, 2, 3 ... (uses a hibernate_sequence table)
 *
 *  STRATEGY 2: IDENTITY (DB auto-increment column)
 *    @GeneratedValue(strategy = GenerationType.IDENTITY)
 *    IDs: 1, 2, 3 ... (most common with MySQL/H2)
 *
 *  STRATEGY 3: SEQUENCE (uses a DB sequence object)
 *    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prod_seq")
 *    @SequenceGenerator(name="prod_seq", sequenceName="product_seq", allocationSize=1)
 *    IDs: 1, 2, 3 ... (common with Oracle/PostgreSQL)
 */
@Entity
@Table(name = "products")
public class Product {

    // -------------------------------------------------------
    //  PRIMARY KEY — CHANGE STRATEGY HERE TO OBSERVE TASK 7
    // -------------------------------------------------------

    @Id
    // STRATEGY 1: AUTO (currently active)
    @GeneratedValue(strategy = GenerationType.AUTO)

    // STRATEGY 2: IDENTITY — uncomment below and comment above
    // @GeneratedValue(strategy = GenerationType.IDENTITY)

    // STRATEGY 3: SEQUENCE — uncomment below and comment above
    // @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prod_seq")
    // @SequenceGenerator(name = "prod_seq", sequenceName = "product_seq", allocationSize = 1)

    @Column(name = "product_id")
    private int id;

    // -------------------------------------------------------
    //  PRODUCT FIELDS
    // -------------------------------------------------------

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    // -------------------------------------------------------
    //  CONSTRUCTORS
    // -------------------------------------------------------

    // Default constructor (required by Hibernate)
    public Product() {}

    // Parameterized constructor
    public Product(String name, String description, double price, int quantity) {
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.quantity    = quantity;
    }

    // -------------------------------------------------------
    //  GETTERS AND SETTERS
    // -------------------------------------------------------

    public int getId()                   { return id; }
    public void setId(int id)            { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public String getDescription()       { return description; }
    public void setDescription(String d) { this.description = d; }

    public double getPrice()             { return price; }
    public void setPrice(double price)   { this.price = price; }

    public int getQuantity()             { return quantity; }
    public void setQuantity(int qty)     { this.quantity = qty; }

    // -------------------------------------------------------
    //  toString — used for printing product details
    // -------------------------------------------------------
    @Override
    public String toString() {
        return "+--------------------------------------------------+\n"
             + "  Product ID   : " + id          + "\n"
             + "  Name         : " + name         + "\n"
             + "  Description  : " + description  + "\n"
             + "  Price        : $" + price       + "\n"
             + "  Quantity     : " + quantity      + " units\n"
             + "+--------------------------------------------------+";
    }
}
