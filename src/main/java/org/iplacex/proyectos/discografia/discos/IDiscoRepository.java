package org.iplacex.proyectos.discografia.discos;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface IDiscoRepository extends MongoRepository<Disco, String> {
  
  // Método personalizado para buscar discos por idArtista
  @Query("{ 'idArtista': ?0 }")
  List<Disco> findDiscosByIdArtista(String idArtista);
}

