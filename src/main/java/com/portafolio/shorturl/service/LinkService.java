package com.portafolio.shorturl.service;
import com.portafolio.shorturl.entity.*;
import com.portafolio.shorturl.repository.*;
import com.portafolio.shorturl.dto.*;
import com.portafolio.shorturl.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.*;
import java.net.*;

@Service
public class LinkService {
 private final LinkRepository repository;
 public LinkService(LinkRepository repository){this.repository=repository;}
 public LinkResponse create(CreateLinkRequest request) { String code; do { code = UUID.randomUUID().toString().substring(0, 7); } while (repository.findByCode(code).isPresent()); Link link = repository.save(new Link(request.originalUrl(), code)); return response(link); }
    public LinkResponse get(String code) { return response(repository.findByCode(code).orElseThrow(() -> new ResourceNotFoundException("Enlace no encontrado"))); }
    public String visit(String code) { Link link = repository.findByCode(code).orElseThrow(() -> new ResourceNotFoundException("Enlace no encontrado")); link.setVisits(link.getVisits()+1); repository.save(link); return link.getOriginalUrl(); }
    public List<LinkResponse> all() { return repository.findAll().stream().map(this::response).toList(); }
    private LinkResponse response(Link l) { return new LinkResponse(l.getId(), l.getOriginalUrl(), l.getCode(), l.getVisits(), "http://localhost:8080/api/links/"+l.getCode()+"/visit"); }
}
