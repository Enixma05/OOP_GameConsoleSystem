class SwitchOLED extends GameConsole {
    SwitchOLED(String nama, int tahunRilis) {
        super(nama, tahunRilis);
    }

    @Override
    void mainkanGame(String game) {
        System.out.println(getNama() + " memainkan " + game + " dalam mode portable.");
    }

    @Override
    public void connectOnline() {
        System.out.println(getNama() + " terhubung ke Nintendo Online.");
    }
}