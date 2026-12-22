public class aadp_AdapterPattern
{
    public static void main(String[] args)
    {
        MediaPlayer p1;
        p1 = new ModernPlayer();
        p1.play("song.mp3");
        MediaPlayer p2;
        p2 = new LegacyAdapter(new LegacyAudioPlayer());
        p2.play("old_song.mp3");
        MediaPlayer p3;
        p3 = new LegacyAdapter(new LegacyAudioPlayer());
        p3.play("video.mp4");
    }
}
interface MediaPlayer
{
    void play(String fileName);
}
class ModernPlayer implements MediaPlayer
{
    public void play(String fileName)
    {
        System.out.println("ModernPlayer playing: " + fileName);
    }
}
class LegacyAudioPlayer
{
    void playMp3(String track)
    {
        System.out.println("LegacyAudioPlayer playing mp3 track: " + track);
    }
}
class LegacyAdapter implements MediaPlayer
{
    LegacyAudioPlayer legacy;
    LegacyAdapter(LegacyAudioPlayer legacy)
    {
        this.legacy = legacy;
    }
    public void play(String fileName)
    {
        if (fileName.endsWith(".mp3"))
        {
            legacy.playMp3(fileName);
        }
        else
        {
            System.out.println("LegacyAdapter cannot play: " + fileName);
        }
    }
}
