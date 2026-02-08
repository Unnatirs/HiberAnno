package com.songsinfo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Songs s1= new Songs("Saathiyan", "Shreya Ghoshal", "Singham"); 
        Songs s2= new Songs("Tiranga", "B Praak", "Yodha"); 
        Songs s3= new Songs("Dil se Dil", "Vishal ChadraShekhar", "Sita Ramam"); 

        Configuration config = new Configuration().configure("hibernet.cfg.xml");
        SessionFactory sf = config.buildSessionFactory();
        Session ses = sf.openSession();
        
        ses.beginTransaction();
        
        ses.save(s1);
        ses.save(s2);
        ses.save(s3);
        
        ses.getTransaction().commit();
        
        ses.close();
        sf.close();
    }
}
