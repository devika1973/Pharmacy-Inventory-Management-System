import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MedicineDAO {

    private Connection connection;

    public MedicineDAO(Connection connection) {
        this.connection = connection;
    }

    // ==========================================
    // ADD MEDICINE
    // ==========================================

    public void addMedicine(Medicine medicine)
            throws Exception {

        String sql =
                "INSERT INTO medicines " +
                "(name, category, price, quantity, expiry_date) " +
                "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(
                1,
                medicine.getName()
        );

        statement.setString(
                2,
                medicine.getCategory()
        );

        statement.setDouble(
                3,
                medicine.getPrice()
        );

        statement.setInt(
                4,
                medicine.getQuantity()
        );

        statement.setString(
                5,
                medicine.getExpiryDate()
        );

        statement.executeUpdate();

        statement.close();
    }


    // ==========================================
    // GET ALL MEDICINES
    // ==========================================

    public List<Medicine> getAllMedicines()
            throws Exception {

        List<Medicine> medicines =
                new ArrayList<>();

        String sql =
                "SELECT * FROM medicines";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        ResultSet resultSet =
                statement.executeQuery();

        while (resultSet.next()) {

            Medicine medicine =
                    new Medicine(
                            resultSet.getInt(
                                    "medicine_id"
                            ),

                            resultSet.getString(
                                    "name"
                            ),

                            resultSet.getString(
                                    "category"
                            ),

                            resultSet.getDouble(
                                    "price"
                            ),

                            resultSet.getInt(
                                    "quantity"
                            ),

                            resultSet.getString(
                                    "expiry_date"
                            )
                    );

            medicines.add(medicine);
        }

        resultSet.close();
        statement.close();

        return medicines;
    }


    // ==========================================
    // SEARCH MEDICINE
    // ==========================================

    public List<Medicine> searchMedicine(
            String name) throws Exception {

        List<Medicine> medicines =
                new ArrayList<>();

        String sql =
                "SELECT * FROM medicines " +
                "WHERE name LIKE ?";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(
                1,
                "%" + name + "%"
        );

        ResultSet resultSet =
                statement.executeQuery();

        while (resultSet.next()) {

            Medicine medicine =
                    new Medicine(
                            resultSet.getInt(
                                    "medicine_id"
                            ),

                            resultSet.getString(
                                    "name"
                            ),

                            resultSet.getString(
                                    "category"
                            ),

                            resultSet.getDouble(
                                    "price"
                            ),

                            resultSet.getInt(
                                    "quantity"
                            ),

                            resultSet.getString(
                                    "expiry_date"
                            )
                    );

            medicines.add(medicine);
        }

        resultSet.close();
        statement.close();

        return medicines;
    }


    // ==========================================
    // GET MEDICINE BY ID
    // ==========================================

    public Medicine getMedicineById(
            int id) throws Exception {

        String sql =
                "SELECT * FROM medicines " +
                "WHERE medicine_id = ?";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, id);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            Medicine medicine =
                    new Medicine(
                            resultSet.getInt(
                                    "medicine_id"
                            ),

                            resultSet.getString(
                                    "name"
                            ),

                            resultSet.getString(
                                    "category"
                            ),

                            resultSet.getDouble(
                                    "price"
                            ),

                            resultSet.getInt(
                                    "quantity"
                            ),

                            resultSet.getString(
                                    "expiry_date"
                            )
                    );

            resultSet.close();
            statement.close();

            return medicine;
        }

        resultSet.close();
        statement.close();

        return null;
    }


    // ==========================================
    // UPDATE STOCK
    // ==========================================

    public boolean updateStock(
            int id,
            int quantity) throws Exception {

        String sql =
                "UPDATE medicines " +
                "SET quantity = ? " +
                "WHERE medicine_id = ?";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, quantity);
        statement.setInt(2, id);

        int rows =
                statement.executeUpdate();

        statement.close();

        return rows > 0;
    }


    // ==========================================
    // DELETE MEDICINE
    // ==========================================

    public boolean deleteMedicine(
            int id) throws Exception {

        String sql =
                "DELETE FROM medicines " +
                "WHERE medicine_id = ?";

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, id);

        int rows =
                statement.executeUpdate();

        statement.close();

        return rows > 0;
    }
}