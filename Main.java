public class Main {
    public static void main(String[] args) {
        GameConsole[] konsolList = new GameConsole[3];

        konsolList[0] = new Playstation5("PlayStation 5", 2020);
        konsolList[1] = new SwitchOLED("Nintendo Switch OLED", 2021);
        konsolList[2] = new XboxSeriesX("Xbox Series X", 2020);

        System.out.println("=== Daftar Konsol ===");
        for (GameConsole g : konsolList) {
            System.out.println("- " + g.getNama() + " (Rilis " + g.getTahunRilis() + ")");
        }
        
        System.out.println("\n===Koneksikan Online ===");
        for (GameConsole g : konsolList) {
            g.connectOnline();
        }
        
        System.out.println("\n===Mainkan Game ===");
        for (GameConsole g : konsolList) {
            g.mainkanGame("Metal Gear Solid Master Collection");
        }
    }
}