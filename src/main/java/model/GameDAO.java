package model;

import java.sql.*;

public class GameDAO {

    // ===== Capability 2: Integrate with a Database =====
    public static void addGame(Game g) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO games(user_id, game_name, character_used, level_completed, score, choices) VALUES(?,?,?,?,?,?)"
            );

            ps.setInt(1, g.getUserId());
            ps.setString(2, g.getGameName());
            ps.setString(3, g.getCharacterUsed());
            ps.setInt(4, g.getLevelCompleted());
            ps.setInt(5, g.getScore());
            ps.setString(6, g.getChoices());

            ps.executeUpdate();

        } catch (Exception e) {
            // ===== Capability 6: Facilitate Error Handling =====
            e.printStackTrace();
        }
    }
}
