package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static jm.task.core.jdbc.util.Util.sessionFactory;

public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = null;
        try {
            sessionFactory = new Configuration()
                    .configure() // Загружаем настройки из hibernate.cfg.xml
                    .buildSessionFactory();

            // Создаем сессию
            Session session = sessionFactory.openSession();

            // Создаем экземпляр UserDao с использованием Hibernate
            UserDao userDao = new UserDaoHibernateImpl(session);

            // Создаем экземпляр UserService
            UserService userService = new UserServiceImpl(userDao);

            // Шаг 1: Создание таблицы
            userService.createUsersTable();
            System.out.println("Таблица успешно создана.");

            // Шаг 2: Добавление четырёх пользователей
            userService.saveUser("Сергей", "Бурунов", (byte) 45);
            userService.saveUser("Александр", "Петров", (byte) 36);
            userService.saveUser("Дмитрий", "Фёдоров", (byte) 35);
            userService.saveUser("Елена", "Иванова", (byte) 15);

            // Шаг 3: Получение всех пользователей и вывод их в консоль
            List<User> allUsers = userService.getAllUsers();
            if (!allUsers.isEmpty()) {
                System.out.println("\nСписок всех пользователей:");
                for (User user : allUsers) {
                    System.out.println(user.toString()); // Переопределенный метод toString()
                }
            } else {
                System.out.println("Нет пользователей в таблице.");
            }

            // Шаг 4: Очистка таблицы
            userService.cleanUsersTable();
            System.out.println("\nТаблица очищена.");

            // Шаг 5: Удаление таблицы
            userService.dropUsersTable();
            System.out.println("Таблица удалена.");

        } catch (HibernateException he) {
            he.printStackTrace();
        }

    }
}
