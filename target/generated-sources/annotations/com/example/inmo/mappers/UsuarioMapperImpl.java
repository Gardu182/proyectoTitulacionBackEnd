package com.example.inmo.mappers;

import com.example.inmo.dto.UsuarioDTO;
import com.example.inmo.models.TipoUsuario;
import com.example.inmo.models.Usuario;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-12T20:25:10-0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.41.0.v20250213-1140, environment: Java 21.0.6 (Eclipse Adoptium)"
)
@Component
public class UsuarioMapperImpl implements UsuarioMapper {

    @Override
    public UsuarioDTO toDto(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }

        UsuarioDTO usuarioDTO = new UsuarioDTO();

        usuarioDTO.setTipoUsuarioId( usuarioTipoUsuarioId( usuario ) );
        usuarioDTO.setTipoUsuarioDescripcion( usuarioTipoUsuarioDescripcion( usuario ) );
        usuarioDTO.setId( usuario.getId() );
        usuarioDTO.setNombre( usuario.getNombre() );
        usuarioDTO.setApellidos( usuario.getApellidos() );
        usuarioDTO.setEmail( usuario.getEmail() );
        usuarioDTO.setCel( usuario.getCel() );
        usuarioDTO.setPwd( usuario.getPwd() );

        return usuarioDTO;
    }

    @Override
    public Usuario toEntity(UsuarioDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Usuario usuario = new Usuario();

        usuario.setId( dto.getId() );
        usuario.setApellidos( dto.getApellidos() );
        usuario.setCel( dto.getCel() );
        usuario.setEmail( dto.getEmail() );
        usuario.setNombre( dto.getNombre() );
        usuario.setPwd( dto.getPwd() );

        return usuario;
    }

    private Long usuarioTipoUsuarioId(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }
        TipoUsuario tipoUsuario = usuario.getTipoUsuario();
        if ( tipoUsuario == null ) {
            return null;
        }
        Long id = tipoUsuario.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String usuarioTipoUsuarioDescripcion(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }
        TipoUsuario tipoUsuario = usuario.getTipoUsuario();
        if ( tipoUsuario == null ) {
            return null;
        }
        String descripcion = tipoUsuario.getDescripcion();
        if ( descripcion == null ) {
            return null;
        }
        return descripcion;
    }
}
