package br.unesp.rc.java2xml.serilizador;

import com.google.gson.Gson;

/**
 *
 * @author aluno
 */
public class SerializadorJSON implements Serializadora {

    private Gson gson;

    public SerializadorJSON() {
        gson = new Gson();
    }

    @Override
    public String serializar(Object object) {

        return gson.toJson(object);
    }

    @Override
    public Object deserializar(String string, Class<?> classes[]) {

        return gson.fromJson(string, classes[0]);
    }
}
