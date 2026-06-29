import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HeroDAO {

    // UPDATE
    public void updateLevel(int id_target, int level_baru) {

        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, level_baru);
            ps.setInt(2, id_target);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Hero berhasil di-update");
            } else {
                System.out.println("Hero tidak ditemukan");
            }

        } catch (SQLException e) {
            System.out.println("Error update hero: " + e.getMessage());
        }
    }

    // DELETE
    public void hapusHero(int id_target) {

        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = KoneksiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id_target);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Hero berhasil dihapus");
            } else {
                System.out.println("Hero tidak ditemukan");
            }

        } catch (SQLException e) {
            System.out.println("Error hapus hero: " + e.getMessage());
        }
    }
}