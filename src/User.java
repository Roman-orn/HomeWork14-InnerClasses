public class User implements Printer {

    @Override
    public void print(Message message) {
        if(message.sender == null && message.text == null){

            Printer printer = new Printer() {
                @Override
                public void print(Message message) {
                    System.out.println("Processing empty notification from anonymous user...");
               }
            };
            printer.print(message);
            return;
        }

        if(message.sender == null || message.sender.isEmpty()){
            System.out.println("Anonymous user sent message: <" + message.text + ">");
            return;
        }

        System.out.println("User <" + message.sender + "> sent message: <" + message.text + ">");
    }

    public static class Message{
        private String text;
        private String sender;

        public Message(String sender, String text){
            this.text = text;
            this.sender = sender;
        }

        public String getText(){
            return this.text;
        }

        public void setText(String text){
            this.text = text;
        }

        public String getSender(){
            return this.sender;
        }

        public void setSender(String sender){
            this.sender = sender;
        }
    }
}
