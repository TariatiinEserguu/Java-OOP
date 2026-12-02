package main;

import java.sql.SQLException;
import java.util.List;

import dao.CategoryDAO;
import dao.ProductDAO;
import dao.UserDAO;
import model.Category;
import model.Product;
import model.User;

public class Main {
    public static void main(String[] args) {
        try {
            for (Category category : new CategoryDAO().findAll()) {
                System.out.println(category.getId() + ":" + category.getName());
            }
        } catch (SQLException e) {
            System.err.println("Failed to get the category list.");
            e.printStackTrace();
        }

        try {
            UserDAO userDAO = new UserDAO();
            printUser(userDAO.findByNameAndPassword("admin", "admin"));
            printUser(userDAO.findByNameAndPassword("user", "user"));
            printUser(userDAO.findByNameAndPassword("admin", "wrong"));

            List<Product> products = new ProductDAO().findInStock();
            System.out.println(products.size() + " products in stock");
            for (Product product : products) {
                System.out.println(product.getName());
            }
        } catch (SQLException e) {
            System.err.println("Failed to check users and products in stock.");
            e.printStackTrace();
        }
    }

    private static void printUser(User user) {
        System.out.println(user == null ? "There is no user with the name and password."
                : "role:" + user.getRole());
    }
}
