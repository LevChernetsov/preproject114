package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UserDaoHibernateImpl implements UserDao {

    private Session session;
    public UserDaoHibernateImpl(Session session) {
        this.session = session;

    }

//вспомогательный метод запроса sql с транзакцией
    public void executeSQLQuery(String sql) {
        Transaction tx = session.beginTransaction();
        try {
        session.createSQLQuery(sql).executeUpdate();
        tx.commit();
        }
        catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }


    @Override
    public void createUsersTable() {

        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(255)," +
                "lastName VARCHAR(255)," +
                "age TINYINT)";
        executeSQLQuery(sql);
    }

    @Override
    public void dropUsersTable() {
        String sql = "DROP TABLE IF EXISTS users";
        executeSQLQuery(sql);
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        Transaction tx = session.beginTransaction();
        try {
            User user = new User(name, lastName, age);
            session.saveOrUpdate(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();                         // Откатываем изменения при ошибке
            }
            throw e;                                  // Сообщаем об ошибке выше
        }

    }

    @Override
    public void removeUserById(long id) {
        Transaction tx = session.beginTransaction(); // Начинаем транзакцию
        try {
            User user = (User) session.get(User.class, id); // Находим пользователя по id
            if (user != null) {
                session.delete(user);                 // Удаляем пользователя
            }
            tx.commit();                              // Фиксируем изменения
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();                         // Откатываем изменения при ошибке
            }
            throw e;                                  // Сообщаем об ошибке выше
        }
    }

    @Override
    public List getAllUsers() {

        return session.createQuery("FROM User").list();
    }

    @Override
    public void cleanUsersTable() {
        String sql = "DELETE FROM users";
        executeSQLQuery(sql);
    }
}
