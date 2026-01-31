package BridgePattern;

public class Main {
    public static void main(String[] args) {
        Device tv = new Tv();
        Device radio = new Radio();

        BasicRemote basicRemote = new BasicRemote(tv);
        AdvancedRemote advancedRemote = new AdvancedRemote(radio);


        tv.printStatus();
        System.out.println(" ");
        basicRemote.volumeUp();
        basicRemote.channelUp();
        tv.printStatus();

        System.out.println(" ");

        radio.printStatus();
        System.out.println(" ");
        advancedRemote.volumeUp();
        advancedRemote.mute();
        radio.printStatus();
    }

}
