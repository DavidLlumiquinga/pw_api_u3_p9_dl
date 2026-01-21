package uce.edu.web.api.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.domain.Materia;
import uce.edu.web.api.infraestructure.MateriaRepository;

@ApplicationScoped
public class MateriaService {

    @Inject
    private MateriaRepository materiaRepository;

    public List<Materia> listarTodos(){
        return this.materiaRepository.listAll();
    }

    public Materia consultarPorId(Integer id){
        return this.materiaRepository.findById(id.longValue());
    }

    public Materia consultarPorCodigo(String codigo){
        return this.materiaRepository.find("codigoMateria", codigo).firstResult();
    }

    @Transactional
    public void crear(Materia materia){
        this.materiaRepository.persist(materia);
    }

    @Transactional
    public void actualizar(Integer id, Materia materia){
        Materia materia2=this.consultarPorId(id);
        materia2.setNombreMateria(materia.getNombreMateria());
        materia2.setCodigoMateria(materia.getCodigoMateria());
        materia2.setDescripcionMateria(materia.getDescripcionMateria());
    }
    
    @Transactional
    public void actualizarParcialMateria(Integer id, Materia materia){
        Materia materia2=this.consultarPorId(id);

        if(materia.getNombreMateria()!=null){
            materia2.setNombreMateria(materia.getNombreMateria());
        }
        if(materia.getCodigoMateria()!=null){
            materia2.setCodigoMateria(materia.getCodigoMateria());
        }
        if(materia.getDescripcionMateria()!=null){
            materia2.setDescripcionMateria(materia.getDescripcionMateria());
        }
    }

    @Transactional
    public void eliminar(Integer id){
        this.materiaRepository.deleteById(id.longValue());
    }

    @Transactional
    public void eliminarPorNombre(String nombre){
        this.materiaRepository.delete("nombreMateria",nombre);
    }
}
