import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SaleDAO {

    private Connection connection;


    public SaleDAO(Connection connection) {
        this.connection = connection;
    }


    // ==========================================
    // ADD SALE
    // ==========================================

    public void addSale(Sale sale)
            throws Exception {

        String sql =
                "INSERT INTO sales " +
                "(medicine_id, medicine_name, quantity, price, total) " +
                "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(
                1,
                sale.getMedicineId()
        );

        statement.setString(
                2,
                sale.getMedicineName()
        );

        statement.setInt(
                3,
                sale.getQuantity()
        );

        statement.setDouble(
                4,
                sale.getPrice()
        );

        statement.setDouble(
                5,
                sale.getTotal()
        );

        statement.executeUpdate();

        statement.close();
    }


    // ==========================================
    // GET ALL SALES
    // ==========================================

    public List<Sale> getAllSales()
            throws Exception {

        List<Sale> sales =
                new ArrayList<>();

        String sql =
                "SELECT * FROM sales " +
                "ORDER BY sale_id DESC";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        ResultSet resultSet =
                statement.executeQuery();

        while (resultSet.next()) {

            Sale sale =
                    new Sale(
                            resultSet.getInt(
                                    "sale_id"
                            ),

                            resultSet.getInt(
                                    "medicine_id"
                            ),

                            resultSet.getString(
                                    "medicine_name"
                            ),

                            resultSet.getInt(
                                    "quantity"
                            ),

                            resultSet.getDouble(
                                    "price"
                            ),

                            resultSet.getDouble(
                                    "total"
                            ),

                            resultSet.getString(
                                    "sale_date"
                            )
                    );

            sales.add(sale);
        }

        resultSet.close();
        statement.close();

        return sales;
    }
}