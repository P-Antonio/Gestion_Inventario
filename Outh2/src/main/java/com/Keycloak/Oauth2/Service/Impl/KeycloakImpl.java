package com.Keycloak.Oauth2.Service.Impl;

import com.Keycloak.Oauth2.Controller.UserDTO;
import com.Keycloak.Oauth2.Service.IKeycloakService;
import com.Keycloak.Oauth2.Util.KeycloackProvider;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class KeycloakImpl implements IKeycloakService {

    private final Logger log = LoggerFactory.getLogger(KeycloakImpl.class);
    @Override
    public List<UserRepresentation> findAllUsers() {
        return KeycloackProvider.realmResource().users().list();
    }

    @Override
    public List<UserRepresentation> findUsersByUsername(String username) {
        return KeycloackProvider.realmResource().users().searchByUsername(username, true);
    }

    @Override
    public String crearUsuario(@NonNull UserDTO userDTO) {
        int status;
        UsersResource userResource = KeycloackProvider.usersResource();

        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setFirstName(userDTO.firstName());
        userRepresentation.setLastName(userDTO.lastName());
        userRepresentation.setEmail(userDTO.email());
        userRepresentation.setUsername(userDTO.username());
        userRepresentation.setEmailVerified(true);
        userRepresentation.setEnabled(true);

        try (Response response = userResource.create(userRepresentation)) {
            status = response.getStatus();

            if (status == 201) {
                String path = response.getLocation().getPath();
                String userId = path.substring(path.lastIndexOf("/") + 1);

                CredentialRepresentation credentialRepresentation = new CredentialRepresentation();
                credentialRepresentation.setTemporary(false);
                credentialRepresentation.setType(OAuth2Constants.PASSWORD);//Tipo de contraseña;
                credentialRepresentation.setValue(userDTO.password());

                userResource.get(userId).resetPassword(credentialRepresentation);

                RealmResource realmResource = KeycloackProvider.realmResource();
                List<RoleRepresentation> representations = null;

                if (userDTO.roles() == null || userDTO.roles().isEmpty()) {
                    representations = List.of(realmResource.roles().get("user").toRepresentation());
                } else {
                    representations = realmResource.roles().list().stream()
                            .filter(role -> userDTO.roles()
                                    .stream()
                                    .anyMatch(roleName -> roleName.equalsIgnoreCase(role.getName())))
                            .toList();
                }

                realmResource.users()
                        .get(userId)
                        .roles()
                        .realmLevel()
                        .add(representations);

                return "Usuario creado exitosamente";

            } else if (status == 409) {
                log.error("El usuario ya existe");
                return "El usuario ya existe";
            } else {
                log.error("Error creando el usuario");
                return "Error creando el usuario";
            }
        }catch (RuntimeException e){
            throw new RuntimeException("Algo salio mal");
        }
    }

    @Override
    public void elminiarUsuarioById(String userId) {
        KeycloackProvider.usersResource().get(userId).remove();
    }

    @Override
    public void actualizarUsuarioById(@NonNull String userId, UserDTO userDTO) {
        CredentialRepresentation credentialRepresentation = new CredentialRepresentation();
        credentialRepresentation.setTemporary(false);
        credentialRepresentation.setType(OAuth2Constants.PASSWORD);
        credentialRepresentation.setValue(userDTO.password());

        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setFirstName(userDTO.firstName());
        userRepresentation.setLastName(userDTO.lastName());
        userRepresentation.setEmail(userDTO.email());
        userRepresentation.setUsername(userDTO.username());
        userRepresentation.setEmailVerified(true);
        userRepresentation.setEnabled(true);
        userRepresentation.setCredentials(Collections.singletonList(credentialRepresentation));

        UserResource userResource = KeycloackProvider.usersResource().get(userId);
        userResource.update(userRepresentation);
    }
}

