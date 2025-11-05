package data1.domain.service;

import data1.domain.infraestructure.repository.HistorialContraseniasRepository;
import data1.domain.infraestructure.repository.UsuarioRepository;
import data1.domain.model.HistorialContrasenias;
import data1.domain.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;
    @Autowired
    HistorialContraseniasRepository historialContraseniasRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public List<Usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario createUsuario(Usuario Usuario) {
        if (!Usuario.getPassword().startsWith("$2a$")) {
            Usuario.setPassword(encoder.encode(Usuario.getPassword()));
        }

        Usuario saved = usuarioRepository.save(Usuario);

        HistorialContrasenias history = new HistorialContrasenias();
        history.setUser(saved);
        history.setPassword(saved.getPassword());
        historialContraseniasRepository.save(history);

        return saved;
    }

    public boolean deleteUsuario(Integer id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean blockUsuario(Integer id) {
        Optional<Usuario> opt = usuarioRepository.findById(id);
        if (opt.isPresent()) {
            Usuario u = opt.get();
            u.setStatus(3);
            usuarioRepository.save(u);
            return true;
        }
        return false;
    }
}