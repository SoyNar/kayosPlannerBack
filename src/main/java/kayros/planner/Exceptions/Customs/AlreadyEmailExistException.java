package kayros.planner.Exceptions.Customs;

public class AlreadyEmailExistException extends RuntimeException {
    public AlreadyEmailExistException(String message) {
        super(message);
    }
}
