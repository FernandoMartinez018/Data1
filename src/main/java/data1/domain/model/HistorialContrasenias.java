package data1.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "HISTORIAL_CONTRASENIAS")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class HistorialContrasenias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties
    private Usuario user;

    private String password;

    @Temporal(TemporalType.TIMESTAMP)
    private Date changed_at;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Usuario getUser() {
        return user;
    }

    public void setUser(Usuario user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getChanged_at() {
        return changed_at;
    }

    public void setChanged_at(Date changed_at) {
        this.changed_at = changed_at;
    }
}
