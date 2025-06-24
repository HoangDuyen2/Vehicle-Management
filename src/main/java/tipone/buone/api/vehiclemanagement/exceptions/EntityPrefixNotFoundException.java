package tipone.buone.api.vehiclemanagement.exceptions;

public class EntityPrefixNotFoundException extends RuntimeException {
    public EntityPrefixNotFoundException(String message){
        super(message);
    }
}
