package br.unesp.rc.java2xml.serilizador;

import com.thoughtworks.xstream.XStream;

/**
 *
 * @author aluno
 */
public class SerializadorXML implements Serializadora {

    private XStream xstream;
    
    /**
     * Esta solução está limitada ao código da biblioteca XStream
     * 
     * @param classes 
     */
    public SerializadorXML(Class<?> classes[]) {
        xstream = new XStream();
        xstream.alias("person", classes[0]);
        xstream.alias("phoneNumber", classes[1]);        
    }

    @Override
    public String serializar(Object object) {                
        
        return xstream.toXML(object);
    }

    @Override
    public Object deserializar(String string, Class<?> classes[]) {        
        xstream.allowTypes(classes);
        
        return xstream.fromXML(string);
    }

}
