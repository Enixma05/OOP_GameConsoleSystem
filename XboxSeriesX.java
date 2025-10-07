class XboxSeriesX extends GameConsole {
    XboxSeriesX(String nama, int tahunRilis) {
        super(nama, tahunRilis);
    }

    @Override
    void mainkanGame(String game) {
        System.out.println(getNama() + " memainkan " + game + " dengan performa stabil 120 FPS.");
    }

    @Override
    public void connectOnline() {
        System.out.println(getNama() + " terhubung ke Xbox Live.");
    }
}
