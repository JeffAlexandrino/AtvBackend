package AtividadeBackend.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EventDTO> create(@Valid @RequestBody EventDTO dto) {
        var created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/events/" + created.getId())).body(created);
    }

    @GetMapping
    public List<EventDTO> listAll() {
        return service.listAll();
    }
}