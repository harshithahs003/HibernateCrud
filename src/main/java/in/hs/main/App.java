package in.hs.main;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.hs.entities.User;



public class App 
{
    public static void main( String[] args )
  
    {
    //	User user1 = new User();
   // 	user1.setId(1);
    //	user1.setName("Harshitha");
   // 	user1.setEmail("harshitha@123");
   // 	user1.setPassword("harsh@123");
   // 	user1.setCity("Bngaluru");
   // 	user1.setGender("Female");
    	
        Configuration cfg = new Configuration();
        cfg.configure("/in/hs/configuration/hibernate.cfg.xml");
        
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
        
       // try {
       // 	session.save(user1);
       //     transaction.commit();   
		//} catch (Exception e) {
		//	transaction.rollback();
		//	e.printStackTrace();		
		//	}
        
        
//        try {
//			User user =session.get(User.class, 1L);
//			System.out.println(user.getName());
//			System.out.println(user.getId());
//			System.out.println(user.getEmail());
//			System.out.println(user.getPassword());
//			System.out.println(user.getGender());
//			System.out.println(user.getCity());
	
//		} catch (Exception e) {
//			
//		}
        
        
        
        try {
			
        	User user = session.get(User.class,1L);
        	user.setCity("Udupi");
        	
        	session.saveOrUpdate(user);
        	transaction.commit();
		} catch (Exception e) {
			transaction.rollback();
			e.printStackTrace();
		}
           
    }
}
