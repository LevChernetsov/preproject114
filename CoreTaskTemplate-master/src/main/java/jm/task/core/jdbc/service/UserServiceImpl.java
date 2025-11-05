package jm.task.core.jdbc.service;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.model.User;

import java.util.List;

public class UserServiceImpl implements UserService {

    private UserDao userDao;

    public UserServiceImpl() {
    }

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }
    @Override
    public void createUsersTable() {
        userDao.createUsersTable(); // Вызываем метод DAO для создания таблицы
    }

    @Override
    public void dropUsersTable() {

        userDao.dropUsersTable();
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        userDao.saveUser(name, lastName, age); // Вызываем метод DAO для добавления пользователя
    }

    @Override
    public void removeUserById(long id) {
        userDao.removeUserById(id); // Вызываем метод DAO для удаления пользователя по id
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers(); // Вызываем метод DAO для получения всех пользователей
    }

    @Override
    public void cleanUsersTable() {
        userDao.cleanUsersTable(); // Вызываем метод DAO для очистки таблицы
    }
}
