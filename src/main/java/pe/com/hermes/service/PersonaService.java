package pe.com.hermes.service;

import pe.com.hermes.model.Persona;
import java.util.List;
import java.util.Optional;

public interface PersonaService {
    List<Persona> listarTodas();
    Persona guardar(Persona persona);
    Optional<Persona> buscarPorId(Long id);
    void eliminarPorId(Long id);
}
