package org.iplacex.proyectos.discografia.artistas;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ArtistaController {
  @Autowired
  private IArtistaRepository artistaRepository;

  @PostMapping(value = "/artistas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<Artista> HandleInsertArtistaRequest(@RequestBody Artista artista) {
    Artista newArtista = artistaRepository.save(artista);
    return new ResponseEntity<>(newArtista, HttpStatus.CREATED);
  }

  @GetMapping(value = "/artistas", produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<List<Artista>> HandleGetArtistasRequest() {
    List<Artista> artistas = artistaRepository.findAll();
    return new ResponseEntity<>(artistas, HttpStatus.OK);
  }

  @GetMapping(value = "/artistas/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<Artista> HandleGetArtistaRequest(@PathVariable String id) {
    Artista artista = artistaRepository.findById(id).orElse(null);
    if (artista == null) {
      return ResponseEntity.notFound().build();
    }
    return new ResponseEntity<>(artista, HttpStatus.OK);
  }

  @PutMapping(value = "/artistas/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<Artista> HandlePutArtistaRequest(@PathVariable String id, @RequestBody Artista artista) {
    if (!artistaRepository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }
    artista.setId(id);
    Artista updatedArtista = artistaRepository.save(artista);
    return new ResponseEntity<>(updatedArtista, HttpStatus.OK);
  }

  @DeleteMapping(value = "/artistas/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<Void> HandleDeleteArtistaRequest(@PathVariable String id) {
    if (!artistaRepository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }
    artistaRepository.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
