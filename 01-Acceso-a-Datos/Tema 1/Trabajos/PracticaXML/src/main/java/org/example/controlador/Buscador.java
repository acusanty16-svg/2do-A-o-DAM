package org.example.controlador;

import lombok.Data;
import lombok.Getter;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import org.example.model.*;

import java.util.ArrayList;
import java.util.List;


public class Buscador extends DefaultHandler {
    private Comunidad comunidad;
    private Provincia provincia;
    private Sexo genero;
    private final StringBuilder texto = new StringBuilder();
    @Getter
    private final List<Comunidad> comunidades = new ArrayList<>();

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        switch (qName) {
            case "comunidad" -> {
                comunidad = new Comunidad();
                comunidad.setCodigo(attributes.getValue("codigo"));
                comunidad.setProvincias(new ArrayList<>());
            }
            case "provincia" -> {
                provincia = new Provincia();
                provincia.setCodigo(attributes.getValue("codigo"));
            }
            case "sexo" -> genero = new Sexo();
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        texto.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        String valor = texto.toString().trim();
        switch (qName) {
            case "nombre" -> {
                if (provincia != null) provincia.setNombre(valor);
                else comunidad.setNombre(valor);
            }
            case "poblacionTotal" -> {
                if (provincia != null) provincia.setPoblacionProvincia(Long.parseLong(valor));
                else comunidad.setPoblacionTotal(Long.parseLong(valor));
            }
            case "hombres" -> genero.setMasculino(Long.parseLong(valor));
            case "mujeres" -> genero.setFemenino(Long.parseLong(valor));
            case "sexo" -> {
                if (provincia != null) provincia.setSexo(genero);
                else comunidad.setGenero(genero);
                genero = null;
            }
            case "provincia" -> {
                comunidad.getProvincias().add(provincia);
                provincia = null;
            }
            case "comunidad" -> {
                comunidades.add(comunidad);
                comunidad = null;
            }
        }

        texto.setLength(0);
    }
}
