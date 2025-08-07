package br.com.api.controle;

import br.com.api.entidade.Usuario;
import br.com.api.servico.UsuarioServico;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioControle {

    private final UsuarioServico usuarioServico;

    @PostMapping
    public ResponseEntity<Usuario>listarUsuarios(@RequestBody Usuario usuario){
        return ResponseEntity.status(HttpStatus.OK).body(usuarioServico.salvarUsuario(usuario));
    }

    @GetMapping
    public ResponseEntity<List<Usuario>>listarUsuarios(){
        return ResponseEntity.status(HttpStatus.OK).body(usuarioServico.listarTodos());
    }
}
