package br.unesp.rc.java2xml.serilizador;

/**
 *
 * @author aluno
 */
public class SerializadorMaker {

    private Serializadora serializadora;

    public SerializadorMaker() {
    }

    public SerializadorMaker(Serializadora serializadora) {
        this.serializadora = serializadora;
    }
    
    public String objectToString(Object object){
        return serializadora.serializar(object);
    }

    public Object stringToObject(String string, Class<?> classes[]){
        return serializadora.deserializar(string, classes);
    }
}
