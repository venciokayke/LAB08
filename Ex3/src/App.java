
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        ArrayList<Notificacao> array = new ArrayList<>();

        EmailNotificacao email = new EmailNotificacao("kayko@gmail.com");
        SMSNotificacao sms = new SMSNotificacao("62981743968");
        PushNotificacao push = new PushNotificacao("as151615we12391s2");

        array.add(email);
        array.add(sms);
        array.add(push);

        for (int i = 0; i < array.size(); i++) {
            array.get(i).enviar("Olá mundo!");
        }

    }
}
