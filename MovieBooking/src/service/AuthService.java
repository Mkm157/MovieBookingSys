package service;

import dao.UserDAO;
import model.User;

public class AuthService {

    UserDAO userDAO = new UserDAO();

    public boolean register(User user) {
        return userDAO.registerUser(user);
    }

    public boolean login(
            String email,
            String password
    ) {
        return userDAO.loginUser(email, password);
    }
}