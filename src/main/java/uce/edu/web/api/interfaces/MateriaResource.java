package uce.edu.web.api.interfaces;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.web.api.application.MateriaService;
import uce.edu.web.api.domain.Materia;

@Path("/materias")
public class MateriaResource {

    @Inject
    private MateriaService materiaService;

    @GET
    @Path("/todos")
    public List<Materia> listarTodos(){
        return this.materiaService.listarTodos();
    }

    @GET
    @Path("/consultarPorCodigo/{codigo}")
    public Materia consultarPorCodigo(@PathParam("codigo") String codigo){
        return this.materiaService.consultarPorCodigo(codigo);
    }

    @POST
    @Path("/crear")
    public void guardar(Materia materia){
        this.materiaService.crear(materia);
    }

    @PUT
    @Path("/actualizar/{id}")
    public void actualizarParcialMateria(@PathParam("id") Integer id, Materia materia){
        this.materiaService.actualizarParcialMateria(id, materia);
    }

    @DELETE
    @Path("/borrar/{id}")
    public void borrar(@PathParam("id") Integer id){
        this.materiaService.eliminar(id);
    }

    @DELETE
    @Path("/borrarPorNombre/{nombre}")
    public void borrarPorNombre(@PathParam("nombre") String nombre){
        this.materiaService.eliminarPorNombre(nombre);
    }
}
