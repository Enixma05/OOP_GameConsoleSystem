class Playstation5 extends GameConsole {

    public Playstation5(String nama, int tahunRilis) {
        super(nama, tahunRilis);
    }

    @Override
    void mainkanGame(String game) {
        System.out.println(getNama() + " memainkan " + game + " dengan grafis 4K HDR.");
    }
    
    @Override
    public void connectOnline() {
        System.out.println(getNama() + " terhubung ke PlayStation Network.");
    }
}
