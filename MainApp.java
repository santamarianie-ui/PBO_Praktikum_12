public class MainApp {

    public static void main(String[] args) {

        HeroDAO heroDAO = new HeroDAO();

        // UPDATE
        heroDAO.updateLevel(1, 100);

        // DELETE
        heroDAO.hapusHero(2);
    }
}