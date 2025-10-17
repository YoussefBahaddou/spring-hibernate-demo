package com.example;

import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import util.HibernateConfig;

public class TestHibernate {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        HibernateTransactionManager txManager = context.getBean(HibernateTransactionManager.class);

        if (sessionFactory != null) {
            System.out.println("SessionFactory is configured correctly.");
        } else {
            System.out.println("SessionFactory not found.");
        }

        if (txManager != null) {
            System.out.println("Transaction Manager is configured correctly.");
        } else {
            System.out.println("Transaction Manager not found.");
        }
    }

}
