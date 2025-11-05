package data1.domain.infraestructure.controller;

import data1.domain.model.Usuario;
import data1.domain.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService userService;

    @GetMapping
    public List<Usuario> getAllUsers() {
        return userService.getAllUsuarios();
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody Usuario user) {
        Usuario created = userService.createUsuario(user);
        return ResponseEntity.ok(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        boolean deleted = userService.deleteUsuario(id);
        return deleted ?
                ResponseEntity.ok("Usuario eliminado exitosamente.") :
                ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/block")
    public ResponseEntity<?> blockUser(@PathVariable Integer id) {
        boolean blocked = userService.blockUsuario(id);
        return blocked ?
                ResponseEntity.ok("Usuario bloqueado exitosamente.") :
                ResponseEntity.notFound().build();
    }
}
