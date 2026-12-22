package com.portafolio.shorturl.controller;
import com.portafolio.shorturl.service.LinkService;
import com.portafolio.shorturl.dto.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import java.util.*;
import java.net.URI;

@RestController
@RequestMapping("/api/links")
public class LinkController {
 private final LinkService service;
 public LinkController(LinkService service){this.service=service;}
 @PostMapping public ResponseEntity<LinkResponse> create(@Valid @RequestBody CreateLinkRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
    @GetMapping public List<LinkResponse> all() { return service.all(); }
    @GetMapping("/{code}") public LinkResponse get(@PathVariable String code) { return service.get(code); }
    @GetMapping("/{code}/visit") public ResponseEntity<Void> visit(@PathVariable String code) { return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(service.visit(code))).build(); }
}
