import com.portal.lms.Service.StorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/files")
public class FileController {

    private final Path uploadDir;
    private final StorageService storageService;

    public FileController(
            @Value("${file.upload-dir}") String uploadDir,
            StorageService storageService
    ) throws IOException {
        this.uploadDir = Paths.get(uploadDir);
        this.storageService = storageService;
        Files.createDirectories(this.uploadDir);
    }

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam MultipartFile file) throws IOException {
        String original = StringUtils.cleanPath(file.getOriginalFilename());
        String filename = UUID.randomUUID() + "-" + original;

        Path target = uploadDir.resolve(filename);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        return ResponseEntity.ok(filename);
    }

    @GetMapping
    public ResponseEntity<List<String>> getAllFiles() {
        return ResponseEntity.ok(storageService.getAllFiles(uploadDir));
    }
}