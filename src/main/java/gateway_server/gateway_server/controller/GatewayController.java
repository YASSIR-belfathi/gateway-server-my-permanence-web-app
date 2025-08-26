package gateway_server.gateway_server.controller;

import java.util.Map;

import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class GatewayController {

    @GetMapping("/getInfo")
    @CrossOrigin
    public Map<String, Object> getInfor(JwtAuthenticationToken jwtAuthenticationToken) {
        return Map.of(
                "role", jwtAuthenticationToken.getTokenAttributes().get("resource_access"));
    }

    @GetMapping("value")
    @CrossOrigin
    public String value() {
        return "bonjour tout le monde";
    }
}
