package br.unesp.rc.java2xml.serilizador;

/**
 *
 * @author aluno
 */
public interface Serializadora {

    String serializar(Object object);

    Object deserializar(String string, Class<?> classes[]);
}
