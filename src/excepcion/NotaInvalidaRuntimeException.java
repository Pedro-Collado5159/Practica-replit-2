package excepcion;

public class NotaInvalidaRuntimeException extends Exception {
    public NotaInvalidaRuntimeException(String mensaje, Throwable causa){
        super(mensaje,causa);
    }

// Constructor simple 
public NotaInvalidaRuntimeException(String mensaje) { 
super(mensaje); 
}
}

