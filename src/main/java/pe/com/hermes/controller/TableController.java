package pe.com.hermes.controller;

import pe.com.hermes.model.Persona;
import pe.com.hermes.service.PersonaService;

import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

@Named("tableController")
@RequestScoped
public class TableController implements Serializable {

    @Inject
    private PersonaService personaService;

    private List<Persona> personas;
    private Long idEliminar;

    private String filtroNombres;
    private String filtroApellidos;

    public void init() {
        personas = personaService.listarTodas();
    }

    public void buscar() {
        List<Persona> todas = personaService.listarTodas();

        personas = todas.stream()
                .filter(p -> filtroNombres == null || filtroNombres.trim().isEmpty()
                        || p.getNombres().toLowerCase().contains(filtroNombres.toLowerCase().trim()))
                .filter(p -> filtroApellidos == null || filtroApellidos.trim().isEmpty()
                        || p.getApellidos().toLowerCase().contains(filtroApellidos.toLowerCase().trim()))
                .collect(Collectors.toList());
    }

    public void limpiarFiltros() {
        filtroNombres = "";
        filtroApellidos = "";
        personas = personaService.listarTodas();
    }

    public void prepararEliminar(Long id) {
        this.idEliminar = id;
    }

    public void eliminar() {
        if (idEliminar != null) {
            personaService.eliminarPorId(idEliminar);
            buscar();

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Eliminado",
                            "Persona eliminada correctamente"));

            idEliminar = null;
        }
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    public void setPersonas(List<Persona> personas) {
        this.personas = personas;
    }

    public Long getIdEliminar() {
        return idEliminar;
    }

    public void setIdEliminar(Long idEliminar) {
        this.idEliminar = idEliminar;
    }

    public String getFiltroNombres() {
        return filtroNombres;
    }

    public void setFiltroNombres(String filtroNombres) {
        this.filtroNombres = filtroNombres;
    }

    public String getFiltroApellidos() {
        return filtroApellidos;
    }

    public void setFiltroApellidos(String filtroApellidos) {
        this.filtroApellidos = filtroApellidos;
    }
}