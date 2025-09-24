package CommandPattern.RemoteControl;

public class FanCommand {

    public static class FanOnCommand implements Command {

        private ReceiverFan fan;
        public FanOnCommand(ReceiverFan fan) {
            this.fan = fan;
        }
        @Override
        public void execute(){
            fan.turnOn();
        }

    }

    public static class FanOffCommand implements Command {

        private ReceiverFan fan;
        public FanOffCommand(ReceiverFan fan) {
            this.fan = fan;
        }
        @Override
        public void execute(){
            fan.turnOff();
        }

    }

}
