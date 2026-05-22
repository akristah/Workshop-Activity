package com.orderms.services;

import com.orderms.models.Order;
import com.orderms.utils.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderService {

    // =========================
    // GET ALL ORDERS
    // =========================
    public static List<Order> getAll() {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders ORDER BY id DESC";

        try (

                Connection conn = Database.connect();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()

        ) {

            while (rs.next()) {

                orders.add(

                        new Order(

                                rs.getLong("id"),
                                rs.getString("customer_name"),
                                rs.getString("product"),
                                rs.getInt("quantity"),
                                rs.getDouble("price"),
                                rs.getString("status")

                        )

                );

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orders;
    }

    // =========================
    // ADD ORDER
    // =========================
    public static void add(

            String customer,
            String product,
            int quantity,
            double price,
            String status

    ) {

        String sql = """

                INSERT INTO orders(

                    customer_name,
                    product,
                    quantity,
                    price,
                    status

                )

                VALUES (?, ?, ?, ?, ?)

                """;

        try (

                Connection conn = Database.connect();
                PreparedStatement stmt = conn.prepareStatement(sql)

        ) {

            stmt.setString(1, customer);
            stmt.setString(2, product);
            stmt.setInt(3, quantity);
            stmt.setDouble(4, price);
            stmt.setString(5, status);

            stmt.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // =========================
    // UPDATE ORDER
    // =========================
    public static void update(

            long id,
            String customer,
            String product,
            int quantity,
            double price,
            String status

    ) {

        String sql = """

                UPDATE orders

                SET

                    customer_name = ?,
                    product = ?,
                    quantity = ?,
                    price = ?,
                    status = ?

                WHERE id = ?

                """;

        try (

                Connection conn = Database.connect();
                PreparedStatement stmt = conn.prepareStatement(sql)

        ) {

            stmt.setString(1, customer);
            stmt.setString(2, product);
            stmt.setInt(3, quantity);
            stmt.setDouble(4, price);
            stmt.setString(5, status);
            stmt.setLong(6, id);

            stmt.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // =========================
    // DELETE ORDER
    // =========================
    public static void delete(long id) {

        String sql = """

                DELETE FROM orders

                WHERE id = ?

                """;

        try (

                Connection conn = Database.connect();
                PreparedStatement stmt = conn.prepareStatement(sql)

        ) {

            stmt.setLong(1, id);

            stmt.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}