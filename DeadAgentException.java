// File 1: Custom Exception untuk mendeteksi agen yang gugur
public class DeadAgentException extends Exception {
    public DeadAgentException(String message) {
        super(message);
    }
}
