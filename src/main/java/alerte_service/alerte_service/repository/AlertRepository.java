package alerte_service.alerte_service.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import alerte_service.alerte_service.entity.Alert;
import java.time.LocalDate;

public interface AlertRepository extends MongoRepository<Alert, String> {

    @Query("{'durée_arrêt':?0}")
    List<Alert> findInProgressCards(String value);

    @Query("{'date_arrêt':?0}")
    List<Alert> findByDate_arret(LocalDate date_arret);

    @Query("{'date_arrêt':{$gte:?0, $lte:?1}}")
    List<Alert> findByDateBetween(LocalDate start, LocalDate end);

    @Query("{'nom_engin':?0,'durée_arrêt':?1}")
    Alert findByNameEngin(String name, String etat);

    @Query("{'date_arrêt':{$gte:?0, $lte:?1}, 'nom_engin':?2, durée_arrêt:{$nin:?3}}")
    List<Alert> findByDateAndByName(LocalDate start, LocalDate end, String name, List<String> type);

    @Query("{'date_arrêt':{$gte:?0, $lte:?1}, 'système':?2}")
    List<Alert> findByDateAndBySystem(LocalDate start, LocalDate end, String system);
}