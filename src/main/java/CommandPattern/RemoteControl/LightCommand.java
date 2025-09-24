package CommandPattern.RemoteControl;

public class LightCommand {

    public static class LightOnCommand implements Command {

        private ReceiverLight light;

        public LightOnCommand(ReceiverLight light) {
            this.light = light;
        }

        @Override
        public void execute(){
            light.turnOn();
        }


    }

    public static class LightOffCommand implements Command {

        private ReceiverLight light;

        public LightOffCommand(ReceiverLight light) {
            this.light = light;
        }

        @Override
        public void execute(){
            light.turnOff();
        }

    }
}
