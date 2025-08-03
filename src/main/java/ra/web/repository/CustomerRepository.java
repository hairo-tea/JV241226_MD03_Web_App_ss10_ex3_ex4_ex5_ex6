package ra.web.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.web.entity.Customer;


import java.util.List;

@Repository
public class CustomerRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public boolean checkUsernameIsExist(String username) {
        try(Session session = sessionFactory.openSession()){
            return session.createQuery("select count(c) from Customer c where c.username = :username", Long.class)
                    .setParameter("username", username)
                    .uniqueResult()>0;
        } catch (Exception e) {
            return false;
        }
    }
    public boolean checkEmailIsExist(String email) {
        try(Session session = sessionFactory.openSession()){
            return session.createQuery("select count (c) from Customer c where c.email = :email", Long.class)
                    .setParameter("email", email)
                    .uniqueResult()>0;
        }catch (Exception e){
            return false;
        }
    }
    public boolean checkPhoneIsExist(String phone) {
        try(Session session = sessionFactory.openSession()){
            return session.createQuery(" select count(c) from Customer c where c.phone =:phone", Long.class)
                    .setParameter("phone", phone)
                    .uniqueResult()>0;
        }catch (Exception e){
            return false;
        }
    }
    //Hiển thị
    public List<Customer> findAll() {
        try(Session session = sessionFactory.openSession()){
            return session.createQuery("from Customer", Customer.class)
                    .getResultList();
        }catch (Exception e){
            return null;
        }
    }
    //Thêm hoặc sửa
    public boolean save(Customer customer) {
        try(Session session = sessionFactory.openSession()){
            session.beginTransaction();
            session.saveOrUpdate(customer);
            session.getTransaction().commit();
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    //xóa
    public boolean delete(Long id) {
        try(Session session = sessionFactory.openSession()){
            session.beginTransaction();
            session.delete(id);
            session.getTransaction().commit();
            return true;
        }catch (Exception e){
            return false;
        }
    }
    //find id
    public Customer findById(Long id) {
        try(Session session = sessionFactory.openSession()){
            return session.get(Customer.class, id);
        }catch (Exception e){
            return null;
        }
    }
}
