package br.com.api.servico;

import br.com.api.entidade.Usuario;
import br.com.api.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServico {

    private final UsuarioRepositorio usuarioRepositorio;

    public Usuario salvarUsuario(Usuario usuario){
        return  usuarioRepositorio.save(usuario);
    }

    public List<Usuario>listarTodos(){
        return usuarioRepositorio.findAll();
    }

}
