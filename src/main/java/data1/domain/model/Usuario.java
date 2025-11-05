package data1.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "USUARIOS")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "el nombre de usuario no puede ser nulo")
    private String username;
    @NotBlank(message = "la contraseña no puede ser vacia")
    private String password;
    private Integer status;

    @Temporal(TemporalType.TIMESTAMP)
    private Date created_at;
    @Temporal(TemporalType.TIMESTAMP)
    private Date updated_at;

    @OneToMany(mappedBy = "Usuario",cascade = CascadeType.ALL)
    private List<HistorialContrasenias> historialContrasenias;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public @NotBlank(message = "el nombre de usuario no puede ser nulo") String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank(message = "el nombre de usuario no puede ser nulo") String username) {
        this.username = username;
    }

    public @NotBlank(message = "la contraseña no puede ser vacia") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "la contraseña no puede ser vacia") String password) {
        this.password = password;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }

    public List<HistorialContrasenias> getHistorialContrasenias() {
        return historialContrasenias;
    }

    public void setHistorialContrasenias(List<HistorialContrasenias> historialContrasenias) {
        this.historialContrasenias = historialContrasenias;
    }
}
