package com.sflex.sflex_azar.usuarios.infrastructure.persistence;

import com.sflex.sflex_azar.usuarios.application.port.out.UsuarioRepositoryPort;
import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final UsuarioPersistenceMapper usuarioPersistenceMapper;

    public UsuarioRepositoryAdapter(UsuarioJpaRepository usuarioJpaRepository,
            UsuarioPersistenceMapper usuarioPersistenceMapper) {
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.usuarioPersistenceMapper = usuarioPersistenceMapper;
    }

    @Override
    public Usuario save(Usuario usuario) {
        UsuarioJpaEntity entity = usuarioPersistenceMapper.toEntity(usuario);
        UsuarioJpaEntity guardado = usuarioJpaRepository.save(entity);
        return usuarioPersistenceMapper.toDomain(guardado);
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return usuarioJpaRepository.findById(id)
                .map(usuarioPersistenceMapper::toDomain);
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioJpaRepository.findAll().stream()
                .map(usuarioPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        usuarioJpaRepository.deleteById(id);
    }

    @Override
    public Optional<Integer> findMaxEdad() {
    
        Integer maxEdad = usuarioJpaRepository.findMaxEdad();
        return Optional.ofNullable(maxEdad);
    }
}