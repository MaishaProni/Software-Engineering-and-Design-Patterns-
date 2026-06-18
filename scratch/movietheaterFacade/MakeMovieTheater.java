class Projector{
        public void on(){
            System.out.println("Projector is on");
        }
        
        public void off(){
            System.out.println("Projector is off");
        }
}

class SoundSystem{
    public void on(){
        System.out.println("Sound System is on");
    }
    
    public void off(){
        System.out.println("Sound System is off");
    }
}

class DVDPlayer{
    public void on(){
        System.out.println("DVD Player is on");
    }
    
    public void off(){
        System.out.println("DVD Player is off");
    }
}

class MovieTheaterFacade{

    private Projector projector;
    private SoundSystem soundSystem;
    private DVDPlayer dvdPlayer;

    public MovieTheaterFacade(){
        this.projector = new Projector();
        this.soundSystem = new SoundSystem();
        this.dvdPlayer = new DVDPlayer();
    }

    public void watchMovie(){
        System.out.println("Get ready to watch a movie...");
        projector.on();
        soundSystem.on();
        dvdPlayer.on();
    }

    public void endMovie(){
        System.out.println("Shutting down the movie theater...");
        projector.off();
        soundSystem.off();
        dvdPlayer.off();

}
}

public class MakeMovieTheater {

    public static void main(String[] args) {
        MovieTheaterFacade movieTheater = new MovieTheaterFacade();
        movieTheater.watchMovie();

       try{
        Thread.sleep(10000);
       } catch(InterruptedException e){
        System.out.println("Movie interrupted: " + e.getMessage());
       }

        movieTheater.endMovie();
    }
}