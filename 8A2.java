// Interface Playable
interface Playable {
    void play();
    void pause();
}

// Class MusicPlayer implementing Playable
class MusicPlayer implements Playable {
    private String song;

    MusicPlayer(String song) {
        this.song = song;
    }

    @Override
    public void play() {
        System.out.println("Playing music: " + song);
    }

    @Override
    public void pause() {
        System.out.println("Music paused: " + song);
    }
}

// Class VideoPlayer implementing Playable
class VideoPlayer implements Playable {
    private String video;

    VideoPlayer(String video) {
