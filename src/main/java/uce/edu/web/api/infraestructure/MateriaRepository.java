package uce.edu.web.api.infraestructure;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.web.api.domain.Materia;


@ApplicationScoped
public class MateriaRepository implements PanacheRepository<Materia>{

}
