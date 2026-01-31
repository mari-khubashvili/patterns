package BridgePattern;

public class BasicRemote implements Remote{
    protected Device d;

    public BasicRemote(Device device) {
        this.d = device;
    }

    @Override
    public void power() {
        if (d.isEnabled()) {
            d.disable();
        } else {
            System.out.println("Device is on");
        }
    }

    @Override
    public void volumeUp() {
        d.setVolume(d.getVolume() + 10);
    }

    @Override
    public void volumeDown() {
        d.setVolume(d.getVolume() - 10);
    }

    @Override
    public void channelUp() {
        d.setChannel(d.getChannel() + 1);
    }

    @Override
    public void channelDown() {
        d.setChannel(d.getChannel() - 1);
    }
}
