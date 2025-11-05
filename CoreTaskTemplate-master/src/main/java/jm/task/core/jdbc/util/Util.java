package jm.task.core.jdbc.util;

import jm.task.core.jdbc.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.metamodel.Metadata;
import org.hibernate.metamodel.MetadataSources;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class Util {
    private static final String URL = "jdbc:mysql://localhost:3306/my_database?useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "ktd@)!@";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }




    // Hibernate

    public static final SessionFactory sessionFactory; // Поле для хранения SessionFactory

    static { // Статический блок выполняется один раз при загрузке класса
        try {
            // Начинаем подготовку настроек Hibernate
            Map<String, Object> settings = new HashMap<>(); // Хранилище для настроек Hibernate

            // Определяем драйвер JDBC для MySQL
            settings.put("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");

            // Уточняем URL подключения к базе данных
            settings.put("hibernate.connection.url", "jdbc:mysql://localhost:3306/my_database?useSSL=false");

            // Имя пользователя для подключения к базе данных
            settings.put("hibernate.connection.username", "root");

            // Пароль пользователя для подключения к базе данных
            settings.put("hibernate.connection.password", "ktd@)!@");

            // Устанавливаем диалекта SQL для MySQL
            settings.put("hibernate.dialect", "org.hibernate.dialect.MySQL5Dialect");

            // Включаем вывод SQL-запросов в консоль для удобства отладки
            settings.put("hibernate.show_sql", "true");

            // Создаем источник метаданных, применяя ранее созданные настройки
            MetadataSources sources = new MetadataSources(
                    new StandardServiceRegistryBuilder()
                            .applySettings(settings)
                            .build()
            );

            // Регистрируем класс User как класс-сущность, который Hibernate будет обрабатывать
            sources.addAnnotatedClass(User.class);

            // Строим метаданные на основе зарегистрированных классов
            Metadata metadata = sources.getMetadataBuilder().build();

            // Наконец, строим сам SessionFactory, который будет давать нам новые сессии
            sessionFactory = metadata.getSessionFactoryBuilder().build();
        } catch (Throwable ex) {
            // Если возникла ошибка при построении SessionFactory, выводим сообщение и бросаем исключение
            System.err.println("Ошибка при создании SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Метод для получения готового SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
