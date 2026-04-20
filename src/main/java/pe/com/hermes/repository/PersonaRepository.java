package pe.com.hermes.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.com.hermes.model.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
}