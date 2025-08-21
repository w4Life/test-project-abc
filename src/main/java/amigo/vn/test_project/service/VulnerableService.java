package amigo.vn.test_project.service;

import org.springframework.stereotype.Service;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Collectors;

@Service
public class VulnerableService {
    // VULNERABLE: Command Injection - user input ghep thang vao lenh shell
    public String pingHost(String host) throws IOException {
        Process p = Runtime.getRuntime().exec(new String[]{"sh", "-c", "ping -c 1 " + host});
        try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
            return br.lines().collect(Collectors.joining("\n"));
        }
    }

    // VULNERABLE: Path Traversal - doc file theo duong dan nguoi dung dua vao
    public String readAny(String path) throws IOException {
        return Files.readString(Paths.get(path));
    }

}


