package org.iplacex.proyectos.discografia.discos;

import java.util.List;

import org.iplacex.proyectos.discografia.artistas.IArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DiscoController {
  
  @Autowired
  private IDiscoRepository discoRepository;
  
  @Autowired
  private IArtistaRepository artistaRepository;
  
  @PostMapping(
    value = "/disco",
    consumes = MediaType.APPLICATION_JSON_VALUE,
    produces = MediaType.APPLICATION_JSON_VALUE
  )
  public ResponseEntity<Disco> HandlePostDiscoRequest(@RequestBody Disco disco) {
    // Verificar que el artista existe antes de crear el disco
    if (!artistaRepository.existsById(disco.getIdArtista())) {
      return ResponseEntity.badRequest().build();
    }
    
    Disco newDisco = discoRepository.save(disco);
    return ResponseEntity.status(HttpStatus.CREATED).body(newDisco);
  }
  
  @GetMapping(
    value = "/discos",
    produces = MediaType.APPLICATION_JSON_VALUE
  )
  public ResponseEntity<List<Disco>> HandleGetDiscosRequest() {
    List<Disco> discos = discoRepository.findAll();
    return ResponseEntity.ok(discos);
  }
  
  @GetMapping(
    value = "/disco/{id}",
    produces = MediaType.APPLICATION_JSON_VALUE
  )
  public ResponseEntity<Disco> HandleGetDiscoRequest(@PathVariable String id) {
    Disco disco = discoRepository.findById(id).orElse(null);
    if (disco == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(disco);
  }
  
  @GetMapping(
    value = "/artista/{id}/discos",
    produces = MediaType.APPLICATION_JSON_VALUE
  )
  public ResponseEntity<List<Disco>> HandleGetDiscosByArtistaRequest(@PathVariable String id) {
    // Verificar que el artista existe
    if (!artistaRepository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }
    
    List<Disco> discos = discoRepository.findDiscosByIdArtista(id);
    return ResponseEntity.ok(discos);
  }
  
  @PutMapping(
    value = "/disco/{id}",
    consumes = MediaType.APPLICATION_JSON_VALUE,
    produces = MediaType.APPLICATION_JSON_VALUE
  )
  public ResponseEntity<Disco> HandleUpdateDiscoRequest(
    @PathVariable String id,
    @RequestBody Disco disco
  ) {
    // Verificar que el disco existe
    if (!discoRepository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }
    
    // Verificar que el artista existe
    if (!artistaRepository.existsById(disco.getIdArtista())) {
      return ResponseEntity.badRequest().build();
    }
    
    disco.setId(id);
    Disco updatedDisco = discoRepository.save(disco);
    return ResponseEntity.ok(updatedDisco);
  }
  
  @DeleteMapping(
    value = "/disco/{id}",
    produces = MediaType.APPLICATION_JSON_VALUE
  )
  public ResponseEntity<Void> HandleDeleteDiscoRequest(@PathVariable String id) {
    // Verificar que el disco existe
    if (!discoRepository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }
    
    discoRepository.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}

