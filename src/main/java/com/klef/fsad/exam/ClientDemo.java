package com.klef.fsad.exam;

import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

/**
 * ClientDemo class implementing HQL operations on Service entity
 * 
 * Operations:
 * I. Insert records using persistent object
 * II. Update fields (Name and Status) based on ID using HQL with named parameters
 */
public class ClientDemo {
    
    private static SessionFactory sessionFactory;
    
    public static void main(String[] args) {
        try {
            // Initialize SessionFactory from hibernate.cfg.xml
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
            configuration.addAnnotatedClass(Service.class);
            sessionFactory = configuration.buildSessionFactory();
            
            System.out.println("=== Hibernate SessionFactory Created Successfully ===\n");
            
            // Perform HQL operations
            insertRecordsUsingPersistentObject();
            
            System.out.println("\n" + "=".repeat(50) + "\n");
            
            updateUsingHQLWithNamedParameters();
            
            System.out.println("\n" + "=".repeat(50) + "\n");
            
            displayAllServices();
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }
    
    /**
     * Operation I: Insert records using a persistent object
     */
    public static void insertRecordsUsingPersistentObject() {
        Session session = sessionFactory.openSession();
        
        try {
            session.beginTransaction();
            
            // Create Service objects using persistent object (Entity)
            Service s1 = new Service("Web Hosting Service", new Date(), "Active", "Premium web hosting with unlimited bandwidth", 299.99, "Technology");
            Service s2 = new Service("Cloud Storage Service", new Date(), "Active", "1TB cloud storage solution", 149.99, "Storage");
            Service s3 = new Service("Email Marketing Service", new Date(), "Pending", "Bulk email marketing campaign tool", 199.99, "Marketing");
            Service s4 = new Service("VPN Service", new Date(), "Inactive", "Secure VPN with global servers", 99.99, "Security");
            Service s5 = new Service("Domain Registration", new Date(), "Active", "Domain registration and management", 49.99, "Domain");
            
            // Save/persist the objects (insert records)
            session.save(s1);
            session.save(s2);
            session.save(s3);
            session.save(s4);
            session.save(s5);
            
            session.getTransaction().commit();
            
            System.out.println("=== Operation I: Insert Records Using Persistent Object ===");
            System.out.println("Successfully inserted 5 service records:");
            System.out.println("  1. " + s1);
            System.out.println("  2. " + s2);
            System.out.println("  3. " + s3);
            System.out.println("  4. " + s4);
            System.out.println("  5. " + s5);
            System.out.println("\nNote: Generated IDs will be assigned after commit.");
            
        } catch (Exception e) {
            if (session.getTransaction() != null) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Operation II: Update fields such as Name and Status based on ID using HQL with named parameters
     */
    public static void updateUsingHQLWithNamedParameters() {
        Session session = sessionFactory.openSession();
        
        try {
            session.beginTransaction();
            
            System.out.println("=== Operation II: Update Fields Using HQL with Named Parameters ===");
            
            // Update Name and Status based on ID using HQL with named parameters
            // Example: Update service with ID = 1 to have new name and status
            String hqlUpdate = "UPDATE Service SET name = :newName, status = :newStatus WHERE id = :serviceId";
            Query<?> query1 = session.createQuery(hqlUpdate);
            query1.setParameter("newName", "Premium Web Hosting Service - Updated");
            query1.setParameter("newStatus", "Active");
            query1.setParameter("serviceId", 1L);
            int result1 = query1.executeUpdate();
            System.out.println("Update 1: Changed name to 'Premium Web Hosting Service - Updated' and status to 'Active' for ID=1");
            System.out.println("  Rows affected: " + result1);
            
            // Another example: Update status based on ID
            String hqlUpdate2 = "UPDATE Service SET status = :newStatus WHERE id = :serviceId";
            Query<?> query2 = session.createQuery(hqlUpdate2);
            query2.setParameter("newStatus", "Active");
            query2.setParameter("serviceId", 3L);
            int result2 = query2.executeUpdate();
            System.out.println("Update 2: Changed status to 'Active' for ID=3");
            System.out.println("  Rows affected: " + result2);
            
            // Update name for service with ID = 4
            String hqlUpdate3 = "UPDATE Service SET name = :newName WHERE id = :serviceId";
            Query<?> query3 = session.createQuery(hqlUpdate3);
            query3.setParameter("newName", "Premium VPN Service - Updated");
            query3.setParameter("serviceId", 4L);
            int result3 = query3.executeUpdate();
            System.out.println("Update 3: Changed name to 'Premium VPN Service - Updated' for ID=4");
            System.out.println("  Rows affected: " + result3);
            
            session.getTransaction().commit();
            System.out.println("\nUpdate operations committed successfully!");
            
        } catch (Exception e) {
            if (session.getTransaction() != null) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Display all Service records using HQL
     */
    public static void displayAllServices() {
        Session session = sessionFactory.openSession();
        
        try {
            System.out.println("=== Display All Services Using HQL ===");
            
            String hql = "FROM Service ORDER BY id";
            Query<Service> query = session.createQuery(hql, Service.class);
            List<Service> services = query.getResultList();
            
            System.out.println("Total Services: " + services.size() + "\n");
            
            for (Service service : services) {
                System.out.println(service);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
