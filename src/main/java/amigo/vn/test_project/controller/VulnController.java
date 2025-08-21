package amigo.vn.test_project.controller;

import amigo.vn.test_project.service.VulnerableService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vuln")
public class VulnController {

    private final VulnerableService service;

    public VulnController(VulnerableService service) {
        this.service = service;
    }

    // GET /diag/ping?host=...
    @GetMapping("/ping")
    public ResponseEntity<String> ping(@RequestParam String host) throws Exception {
        return ResponseEntity.ok(service.pingHost(host));
    }

    @GetMapping("/read")
    public ResponseEntity<String> read(@RequestParam String path) throws Exception {
        return ResponseEntity.ok(service.readAny(path));
    }
}

