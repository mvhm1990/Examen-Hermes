package pe.com.hermes.controller;

import pe.com.hermes.model.Persona;
import pe.com.hermes.service.PersonaService;

import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import javax.validation.Valid;
import java.io.Serializable;
import java.util.Map;
import java.util.Optional;

@Named("formController")
@RequestScoped
public class FormController implements Serializable {

    private final PersonaService personaService;
    private Persona persona;
    private Long id;

    public FormController(PersonaService personaService) {
        this.personaService = personaService;
    }

    public void init() {
        Map<String, String> params = FacesContext.getCurrentInstance()
                .getExternalContext()
                .getRequestParameterMap();

        String idParam = params.get("id");

        if (idParam != null && !idParam.trim().isEmpty()) {
            id = Long.valueOf(idParam);

            Optional<Persona> personaOpt = personaService.buscarPorId(id);
            if (personaOpt.isPresent()) {
                persona = personaOpt.get();
            } else {
                persona = new Persona();
            }
        } else {
            id = null;
            persona = new Persona();
        }
    }

    public String guardar() {
        personaService.guardar(persona);
        return "table.xhtml?faces-redirect=true";
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(@Valid Persona persona) {
        this.persona = persona;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}