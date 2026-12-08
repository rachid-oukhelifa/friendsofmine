package friendsofmine.m2.repositories;

import friendsofmine.m2.domain.Activite;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ActiviteRepository extends CrudRepository<Activite,Long> {
    @Query("select a from Activite a JOIN FETCH a.responsable order by a.titre ")
    List<Activite> findAllWithResponsable();
}
