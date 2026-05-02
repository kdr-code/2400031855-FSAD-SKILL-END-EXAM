package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.query.Query;

public class ClientDemo {
public static void main(String[] args) {
Session s=HibernateUtil.getSessionFactory().openSession();
Transaction t=s.beginTransaction();

Shipment sh=new Shipment();
sh.setName("Order3");
sh.setDate("2026-05-02");
sh.setStatus("Shipped");
s.save(sh);

Query q=s.createQuery("delete from Shipment where id=:id");
q.setParameter("id",3);
q.executeUpdate();
t.commit();
s.close();
}
}