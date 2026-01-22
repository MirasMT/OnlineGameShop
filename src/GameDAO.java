import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GameDAO {
    private boolean isTitleExists(String title) {
        String sql = "SELECT count(*) FROM games WHERE title = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, title);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void createGame(String title, String genre, double price, String developer, int year, double rating) {
        if (isTitleExists(title)) {
            System.out.println("Ошибка: Игра с таким названием уже существует!");
            return;
        }
        if (price < 0 || rating < 0) {
            System.out.println("Ошибка: Цена и рейтинг не могут быть отрицательными!");
            return;
        }

        String sql = "INSERT INTO games (title, genre, price, developer, release_year, rating) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, title);
            stmt.setString(2, genre);
            stmt.setDouble(3, price);
            stmt.setString(4, developer);
            stmt.setInt(5, year);
            stmt.setDouble(6, rating);
            stmt.executeUpdate();
            System.out.println("Игра успешно добавлена!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Game> getAllGames() {
        List<Game> games = new ArrayList<>();
        String sql = "SELECT * FROM games ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                games.add(new Game(
                        rs.getInt("id"), rs.getString("title"), rs.getString("genre"),
                        rs.getDouble("price"), rs.getString("developer"),
                        rs.getInt("release_year"), rs.getDouble("rating")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return games;
    }

    public Game getGameById(int id) {
        String sql = "SELECT * FROM games WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Game(
                        rs.getInt("id"), rs.getString("title"), rs.getString("genre"),
                        rs.getDouble("price"), rs.getString("developer"),
                        rs.getInt("release_year"), rs.getDouble("rating")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateGame(int id, double newPrice) {
        if (newPrice < 0) {
            System.out.println("Цена не может быть меньше 0!");
            return;
        }
        String sql = "UPDATE games SET price = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, newPrice);
            stmt.setInt(2, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("Цена обновлена!");
            else System.out.println("Игра с таким ID не найдена.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteGame(int id) {
        String sql = "DELETE FROM games WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("Игра удалена!");
            else System.out.println("Игра с таким ID не найдена.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}