package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;


public class ClientDemo
{

public static void main(String[] args)
{

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Department d = new Department();
d.setName("Computer Science");
d.setDescription("CSE Department");
d.setDate(new Date());
d.setStatus("Active");

session.save(d);

tx.commit();

System.out.println("Department Inserted Successfully");

session.close();

Session session2 = HibernateUtil.getSessionFactory().openSession();
Transaction tx2 = session2.beginTransaction();

int id = 1;

Department dept = session2.get(Department.class,id);

if(dept!=null)
{
session2.delete(dept);
System.out.println("Department Deleted Successfully");
}
else
{
System.out.println("Department Not Found");
}

tx2.commit();
session2.close();

}

}