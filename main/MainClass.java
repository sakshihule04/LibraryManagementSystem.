package LibraryManagementSystem.main;

import LibraryManagementSystem.login.LoginService;

import java.sql.SQLException;

public class MainClass {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        System.out.println("*************** Welcome to College Library! ***************");
        System.out.println("Please do login first accessing menu.");

        LoginService loginService = new LoginService();
        loginService.doLogin();
    }
}
