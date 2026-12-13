package com.sflex.sflex_azar.usuarios.infrastructure.persistence;

import com.sflex.sflex_azar.usuarios.application.port.out.UsuarioRepositoryPort;
import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador que implementa el puerto de repositorio de usuarios utilizando JPA.
 */
@Repository
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    /**
     * Repositorio JPA para la entidad Usuario.
     */
    private final UsuarioJpaRepository usuarioJpaRepository;

    /**
     * Mapper para convertir entre la entidad JPA y el dominio.
     */
    private final UsuarioPersistenceMapper usuarioPersistenceMapper;

    /**
     * Constructor que inyecta el repositorio JPA y el mapper.
     *
     * @param usuarioJpaRepository Repositorio JPA para la entidad Usuario.
     * @param usuarioPersistenceMapper Mapper para convertir entre la entidad JPA y el dominio.
     */
    public UsuarioRepositoryAdapter(UsuarioJpaRepository usuarioJpaRepository,
            UsuarioPersistenceMapper usuarioPersistenceMapper) {
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.usuarioPersistenceMapper = usuarioPersistenceMapper;
    }

    /**
     * Guarda un usuario en el repositorio.
     *
     * @param usuario Usuario a guardar.
     * @return Usuario guardado.
     */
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