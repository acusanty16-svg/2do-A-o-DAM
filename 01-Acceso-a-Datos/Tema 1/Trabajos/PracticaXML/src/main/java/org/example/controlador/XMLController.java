package org.example.controlador;

import org.example.model.*;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class XMLController {

    public List<Comunidad> lecturaXML(Path path) {
        List<Comunidad> comunidades = new ArrayList<>();
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();

            Buscador handler = new Buscador();

            parser.parse(path.toFile(), handler);

            comunidades = handler.getComunidades();
        } catch (Exception e) {
            System.out.println("ERROR al leer el archivo XML");
            e.printStackTrace();
        }
        return comunidades;
    }

}
