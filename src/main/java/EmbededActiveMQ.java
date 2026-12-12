import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {

    public static void main(String[] args) throws Exception {
        BrokerService broker = new BrokerService();
        broker.setPersistent(false);                  // messages gardes en memoire
        broker.addConnector("tcp://0.0.0.0:61616");   // toutes les interfaces, port 61616
        broker.start();
        System.out.println("Broker ActiveMQ demarre sur le port 61616");
        broker.waitUntilStopped();
    }
}
