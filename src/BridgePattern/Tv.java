package BridgePattern;

public class Tv implements Device{

     Boolean onOff;
     int volume;
     int channel;

    public Tv() {
        this.onOff = false;
        this.volume = 50;
        this.channel = 1;
    }

    @Override
    public Boolean isEnabled() {
        return onOff;
    }

    @Override
    public void disable() {
        onOff = false;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int percent) {
        if (percent < 0) percent = 0;
        if (percent > 100) percent = 100;
        volume = percent;
    }

    @Override
    public int getChannel() {
        return channel;
    }

    @Override
    public void setChannel(int channel) {
        this.channel = channel;
    }

    @Override
    public void printStatus() {
        System.out.println("On: " + onOff);
        System.out.println("Volume: " + volume);
        System.out.println("Channel: " + channel);
    }
}
