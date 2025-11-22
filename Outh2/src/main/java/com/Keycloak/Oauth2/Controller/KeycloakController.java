package com.Keycloak.Oauth2.Controller;

import com.Keycloak.Oauth2.Service.IKeycloakService;
import org.keycloak.jose.jwk.JWK;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Controller
@RestController ("auth")
@PreAuthorize("hasRole('admin')")
public class KeycloakController {

    @Autowired
    private IKeycloakService iKeycloakService;

    @GetMapping("/users")
    public ResponseEntity<?> obtenerUsuarios (){
        return ResponseEntity.ok(iKeycloakService.findAllUsers());
    }

    @GetMapping("/users/{userrname}")
    public ResponseEntity<?> obtenerUsuariosByUsername (@PathVariable String username){
        return ResponseEntity.ok(iKeycloakService.findUsersByUsername(username));
    }

    @PostMapping
    public ResponseEntity <?> crearUsuario (@RequestBody UserDTO userDTO, UriComponentsBuilder uriComponets){
        String nuevoUsuario = iKeycloakService.crearUsuario(userDTO);
        URI uri = uriComponets.path("Oauth/log-in/{username}").buildAndExpand(userDTO.username()).toUri();

        return ResponseEntity.created(uri).body(nuevoUsuario);
    }

    @PutMapping ("actualizar/usuario/{userId}")
    public ResponseEntity actualizarUsuario (@PathVariable String userId, @RequestBody UserDTO userDTO){
        iKeycloakService.actualizarUsuarioById(userId, userDTO);
        return ResponseEntity.ok("Usuario actualizado ");
    }

    @DeleteMapping ("eliminar-Usuario/{userId}")
    public ResponseEntity eliminarUsario (@PathVariable String userId){
        iKeycloakService.elminiarUsuarioById(userId);
        return ResponseEntity.noContent().build();
    }

}
