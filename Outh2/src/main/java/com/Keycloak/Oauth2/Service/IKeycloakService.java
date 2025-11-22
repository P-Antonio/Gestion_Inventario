package com.Keycloak.Oauth2.Service;

import com.Keycloak.Oauth2.Controller.UserDTO;
import org.keycloak.representations.idm.UserRepresentation;

import java.util.List;

public interface IKeycloakService {

    List<UserRepresentation> findAllUsers();
    List<UserRepresentation> findUsersByUsername(String username);
    String crearUsuario(UserDTO userDTO);
    void elminiarUsuarioById (String userId);
    void actualizarUsuarioById (String userId, UserDTO userDTO);


}
