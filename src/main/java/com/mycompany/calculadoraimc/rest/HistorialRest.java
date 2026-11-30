package com.mycompany.calculadoraimc.rest;

import com.mycompany.calculadoraimc.dao.MedicionDAO;
import com.mycompany.calculadoraimc.modelo.MedicionIMC;
import java.util.List;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/historial")
public class HistorialRest {

    private MedicionDAO dao = new MedicionDAO();

    @GET
    @Path("/{idUsuario}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<MedicionIMC> obtenerHistorial(
            @PathParam("idUsuario") int idUsuario) {

        return dao.obtenerHistorial(idUsuario);
    }
}