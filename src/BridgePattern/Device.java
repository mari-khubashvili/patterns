package BridgePattern;

public interface Device {
    Boolean isEnabled();

    void disable();

    int getVolume();

    void setVolume(int percent);

    int getChannel();

    void setChannel(int channel);

    void printStatus();

}
