abstract class GameConsole implements OnlineService{
    private String nama;
    private int tahunRilis;

    GameConsole(String nama, int tahunRilis) {
        this.nama = nama;
        this.tahunRilis = tahunRilis;
    }

    public String getNama(){
        return nama;
    }

    public int getTahunRilis(){
        return tahunRilis;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public void setTahunRilis(int tahunRilis){
        this.tahunRilis = tahunRilis;
    }

    abstract void mainkanGame(String game);

    @Override
    public abstract void connectOnline();
}