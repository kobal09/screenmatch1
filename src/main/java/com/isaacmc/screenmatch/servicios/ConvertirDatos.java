package com.isaacmc.screenmatch.servicios;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.isaacmc.screenmatch.modelo.DatosSerie;

public class ConvertirDatos implements IConvierteDatos{
    private ObjectMapper objm = new ObjectMapper();

    @Override
    public <T> T obtenerDatos(String json, Class<T> clase) {
        try {
            return objm.readValue(json,clase);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
