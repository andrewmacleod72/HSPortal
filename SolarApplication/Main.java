public class Main {
    public static void main(String[] args) {
        DbConnect database = new DbConnect();
        database.initializeConnection();
        Controller controller = new Controller(database);
        database.closeConnection();



    }
}
