package pe.com.hermes.service;

import org.springframework.stereotype.Service;
import pe.com.hermes.model.Persona;
import pe.com.hermes.repository.PersonaRepository;


import java.util.List;
import java.util.Optional;

@Service
public class PersonaServiceImpl implements PersonaService{
    private final PersonaRepository personaRepository;

    public PersonaServiceImpl(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @Override
    public List<Persona> listarTodas() {
        List<Persona> lista = personaRepository.findAll();
        System.out.println("LISTAR TODAS -> " + lista.size());
        return lista;
    }

    @Override
    public Persona guardar(Persona persona) {
        Persona guardada = personaRepository.save(persona);
        System.out.println("GUARDADA -> " + guardada.getId() + " - " + guardada.getNombres());
        return guardada;
    }

    @Override
    public Optional<Persona> buscarPorId(Long id) {
        return  personaRepository.findById(id);
    }

    @Override
    public void eliminarPorId(Long id) {
        personaRepository.deleteById(id);
    }
}
