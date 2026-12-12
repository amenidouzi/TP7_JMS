import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSProducer {

    public static void main(String[] args) throws JMSException {
        ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
        Connection connection = factory.createConnection();
        connection.start();

        // Session transactionnelle
        Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);
        Destination topic = session.createTopic("monTopic");

        MessageProducer producer = session.createProducer(topic);
        producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

        TextMessage message = session.createTextMessage("Hello World! From: Ameni Douzi");
        producer.send(message);
        session.commit();   // obligatoire : sans commit, le message n'est jamais livre
        System.out.println("Message envoye : " + message.getText());

        session.close();
        connection.close();
    }
}
