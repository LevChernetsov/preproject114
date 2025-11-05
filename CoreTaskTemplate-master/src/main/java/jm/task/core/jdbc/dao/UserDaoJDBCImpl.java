package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {

    private Connection connection;

    public UserDaoJDBCImpl(Connection connection) {
        this.connection = connection; // Конструктор для инициализации соединения
    }
    public UserDaoJDBCImpl() {

    }



    @Override
    public void createUsersTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY," + // id - первичный ключ, автоинкремент
                "name VARCHAR(255)," + // name - строка длиной до 255 символов
                "lastName VARCHAR(255)," + // lastName - строка длиной до 255 символов
                "age TINYINT)"; // age - байт (возраст)
        try (Statement statement = connection.createStatement()) { // Создаем объект Statement для выполнения SQL-запроса
            statement.execute(sql); // Выполняем SQL-запрос на создание таблицы
        } catch (SQLException e) {
            e.printStackTrace(); // Выводим ошибку, если что-то пошло не так
        }
    }

    @Override
    public void dropUsersTable() {
        String sql = "DROP TABLE IF EXISTS users"; // SQL-запрос на удаление таблицы
        try (Statement statement = connection.createStatement()) { // Создаем объект Statement для выполнения SQL-запроса
            statement.execute(sql); // Выполняем SQL-запрос на удаление таблицы
        } catch (SQLException e) {
            e.printStackTrace(); // Выводим ошибку, если что-то пошло не так
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        String sql = "INSERT INTO users (name, lastName, age) VALUES (?, ?, ?)"; // SQL-запрос на вставку данных
        try (PreparedStatement statement = connection.prepareStatement(sql)) { // Создаем объект PreparedStatement для выполнения SQL-запроса
            statement.setString(1, name); // Устанавливаем значение для первого параметра (name)
            statement.setString(2, lastName); // Устанавливаем значение для второго параметра (lastName)
            statement.setByte(3, age); // Устанавливаем значение для третьего параметра (age)
            statement.executeUpdate(); // Выполняем SQL-запрос на вставку данных
            System.out.println("User with name - " + name + " added to database"); // Выводим сообщение о добавлении пользователя
        } catch (SQLException e) {
            e.printStackTrace(); // Выводим ошибку, если что-то пошло не так
        }
    }

    @Override
    public void removeUserById(long id) {
        String sql = "DELETE FROM users WHERE id = ?"; // SQL-запрос на удаление пользователя по id
        try (PreparedStatement statement = connection.prepareStatement(sql)) { // Создаем объект PreparedStatement для выполнения SQL-запроса
            statement.setLong(1, id); // Устанавливаем значение для параметра (id)
            statement.executeUpdate(); // Выполняем SQL-запрос на удаление пользователя
        } catch (SQLException e) {
            e.printStackTrace(); // Выводим ошибку, если что-то пошло не так
        }
    }

    @Override
    public List<User> getAllUsers() {
        String sql = "SELECT * FROM users"; // SQL-запрос на получение всех пользователей
        List<User> users = new ArrayList<>(); // Создаем список для хранения пользователей
        try (Statement statement = connection.createStatement(); // Создаем объект Statement для выполнения SQL-запроса
             ResultSet resultSet = statement.executeQuery(sql)) { // Выполняем SQL-запрос и получаем ResultSet
            while (resultSet.next()) { // Проходим по всем строкам ResultSet
                User user = new User(); // Создаем новый объект User
                user.setId(resultSet.getLong("id")); // Устанавливаем id пользователя
                user.setName(resultSet.getString("name")); // Устанавливаем имя пользователя
                user.setLastName(resultSet.getString("lastName")); // Устанавливаем фамилию пользователя
                user.setAge(resultSet.getByte("age")); // Устанавливаем возраст пользователя
                users.add(user); // Добавляем пользователя в список
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Выводим ошибку, если что-то пошло не так
        }
        return users; // Возвращаем список пользователей
    }


    public void cleanUsersTable() {
        String sql = "DELETE FROM users"; // SQL-запрос на удаление всех пользователей
        try (Statement statement = connection.createStatement()) { // Создаем объект Statement для выполнения SQL-запроса
            statement.execute(sql); // Выполняем SQL-запрос на удаление всех пользователей
        } catch (SQLException e) {
            e.printStackTrace(); // Выводим ошибку, если что-то пошло не так
        }
    }
}
