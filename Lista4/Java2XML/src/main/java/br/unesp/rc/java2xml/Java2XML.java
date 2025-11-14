package br.unesp.rc.java2xml;

import br.unesp.rc.java2xml.modelo.Person;
import br.unesp.rc.java2xml.modelo.PhoneNumber;
import br.unesp.rc.java2xml.serilizador.SerializadorMaker;
import br.unesp.rc.java2xml.serilizador.SerializadorXML;
import br.unesp.rc.java2xml.serilizador.SerializadorJSON;

/**
 *
 * @author aluno
 */
public class Java2XML {

    public static void main(String[] args) {
        Person joe = new Person("Joe",
                "Walnes",
                new PhoneNumber(123, "1234-456"),
                new PhoneNumber(123, "9999-999")
        );
        
        Class[] classes = new Class[]{
            Person.class,
            PhoneNumber.class
        };
        
        SerializadorMaker maker = new SerializadorMaker(new SerializadorJSON());
        String json = maker.objectToString(joe);
        System.out.println(json);
        System.out.println("---");
        Person person = (Person) maker.stringToObject(json, classes);
        System.out.println(person);
        
        System.out.println("---");
        SerializadorMaker maker2 = new SerializadorMaker(new SerializadorXML(classes));
        String xml = maker2.objectToString(joe);
        System.out.println(xml);
        System.out.println("---");
        Person person2 = (Person) maker2.stringToObject(xml, classes);
        System.out.println(person2);
    }
}
