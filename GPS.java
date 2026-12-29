interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playmusic();
}
class car implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("GPS navigation started");
    }
    public void playmusic(){
        System.out.println("Music started");
    }
    public static void main(String[] args){
        car obj = new car();
        obj.navigate();
        obj.playmusic();
    }
}