import org.sqlite.SQLiteDataSource;
import java.sql.*;

public class Database {

    final String url = "jdbc:sqlite:Contacts.db";
    final SQLiteDataSource dataSource;
    final Connection connection;

    public Database() throws SQLException {
        dataSource = new SQLiteDataSource();
        dataSource.setUrl(url);
        connection = dataSource.getConnection();

        try (Statement statement = connection.createStatement()) {
            if (connection.isValid(5)) {
                System.out.println("Database connected");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS CONTACTS(" +
                        "NAME TEXT NOT NULL," +
                        "SURNAME TEXT NOT NULL," +
                        "EMAIL TEXT PRIMARY KEY)");
            }
        } catch (SQLException e) {
            System.out.println(" Database initialization failed:");
            e.printStackTrace();

        }
    }

    public void sortContacts() throws SQLException{
        String sortBy = "SELECT * FROM \"CONTACTS\" "+
                "ORDER BY NAME";
        try(Statement statement = connection.createStatement()){
            try (ResultSet resultSet = statement.executeQuery(sortBy)) {
                while (resultSet.next()) {
                    String name = resultSet.getString("NAME");
                    String surname = resultSet.getString("SURNAME");
                    String email = resultSet.getString("EMAIL");

                    System.out.print("Name: " + name + "\nSurname: " + surname + "\nEmail: " + email + "\n");
                    System.out.println("-------------------------------------");

                } System.out.println("Sorted by Name.");
                System.out.println("-------------------------------------");
            }

        } catch (SQLException e){
            e.printStackTrace();
        }


    }

    public void deleteContact(String input) throws SQLException {
        String deleteValue = "DELETE FROM CONTACTS WHERE EMAIL = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(deleteValue)) {
            preparedStatement.setString(1, input);

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Contact with Email '" + input + "' deleted.");
                System.out.println("-------------------------------------");
            } else {
                System.out.println("No Contact with '" + input + " found.");
                System.out.println("-------------------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong - try again");
            System.out.println("-------------------------------------");
        }
    }



    public void searchContact(String input) throws SQLException{
        String search = "SELECT * FROM  \"CONTACTS\" "+
                "WHERE NAME LIKE ? OR SURNAME LIKE ? OR EMAIL LIKE ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(search)){

            preparedStatement.setString(1, "%" + input + "%");
            preparedStatement.setString(2, "%" + input + "%");
            preparedStatement.setString(3, "%" + input + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                boolean contains = false;
                while(resultSet.next()){
                    contains = true;
                    String name = resultSet.getString("NAME");
                    String surname = resultSet.getString("SURNAME");
                    String email = resultSet.getString("EMAIL");

                    System.out.print("Name: " + name + "\nSurname: " + surname + "\nEmail: " + email + "\n");
                    System.out.println("-------------------------------------");
                }

                if(!contains){
                    System.out.println("Nothing found");
                    System.out.println("-------------------------------------");
                }
            }catch (SQLException e){
                e.printStackTrace();
            }
        }

    }

    public void outputFromDatabase() throws SQLException {
        String outputDatabase = "SELECT * FROM CONTACTS";

        try (Statement statement = connection.createStatement()) {
            try (ResultSet resultSet = statement.executeQuery(outputDatabase)) {
                while (resultSet.next()) {
                    String name = resultSet.getString("NAME");
                    String surname = resultSet.getString("SURNAME");
                    String email = resultSet.getString("EMAIL");

                    System.out.print("Name: " + name + "\nSurname: " + surname + "\nEmail: " + email + "\n");
                    System.out.println("-------------------------------------");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void insertContact(Contact contact) throws SQLException {
        String insertContact ="INSERT INTO \"CONTACTS\" "+
                "(NAME, SURNAME, EMAIL) VALUES (?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(insertContact)){
            connection.setAutoCommit(false);


            Savepoint savepoint = connection.setSavepoint();

            preparedStatement.setString(1, contact.getName());
            preparedStatement.setString(2, contact.getSurname());
            preparedStatement.setString(3, contact.getEmail());

            preparedStatement.executeUpdate();
            System.out.println("Contact added to the Database");
            System.out.println("-------------------------------------");

            connection.commit();

        } catch (SQLException e) {
            connection.rollback();
            System.out.println("The Contact is already in the Database");
            System.out.println("-------------------------------------");

        }
    }

    public Connection getConnection() {
        return connection;
    }

    public SQLiteDataSource getDataSource() {
        return dataSource;
    }
    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
