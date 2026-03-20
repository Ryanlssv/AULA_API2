package br.com.fatec.apiaula;

import br.com.fatec.apiaula.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository                                     // Adicione isto: <Classe, Tipo do ID>
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
