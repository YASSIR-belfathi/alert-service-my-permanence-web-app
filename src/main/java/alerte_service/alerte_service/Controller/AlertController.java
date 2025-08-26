package alerte_service.alerte_service.Controller;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import alerte_service.alerte_service.entity.Alert;
import alerte_service.alerte_service.service.AlertService;
import alerte_service.alerte_service.service.CalculService;

@RestController
@RequestMapping("/api/alert")
public class AlertController {

    @Autowired
    private AlertService alertService;

    @Autowired
    private CalculService calculService;

    @PostMapping("/createAlerts")
    public List<Alert> createAlert(@RequestBody List<Alert> alert) {
        alertService.createAlerts(alert);
        return alert;
    }

    @GetMapping("/getAllAlerts")
    public List<Alert> getAllAlerts() {
        return alertService.getAllAlerts();
    }

    @GetMapping("/getInProgressCards")
    public List<Alert> getInProgressCards() {
        return alertService.getInProgressAlerts();
    }

    @GetMapping("/getActualCards/{date}")
    // try to use redis in this case, this function helps to get all the cards
    // created,
    // by user, update the function to make sure that it displays only the cards
    // created in
    // the actual post.
    public ResponseEntity<List<Alert>> getActualCards(@PathVariable LocalDate date) {
        List<Alert> listCards = alertService.getActualCards(date);

        if (listCards != null) {
            return ResponseEntity.ok(listCards);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/updateAlert/{id_alert}")
    public ResponseEntity<Alert> updateAlert(@PathVariable("id_alert") String id_alert, @RequestBody Alert alert) {
        Alert updateAlert = alertService.updateInfoAlert(id_alert, alert);

        if (updateAlert != null) {
            return ResponseEntity.ok(alert);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/getAlertBetween/{start_date}/{end_date}")
    public Map<Month, Map<String, Integer>> getAlertsBetweenDates(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end) {
        return alertService.getAlertBetweeDate(start, end);
    }

    @GetMapping("/getListEnginNumber")
    public Map<String, List<Integer>> getEnginsInfo() {
        return alertService.getInfoEngin();
    }

    @GetMapping("/getHeureArret/{start_date}/{end_date}")
    public Map<String, Double> getHeureArret(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end) {
        return alertService.getHeureArret(start, end);
    }

    @GetMapping("/getInProgressAlertsByTypeEngin/{type_engin}")
    public List<Alert> getInProgressAlertsByTypeEngin(@PathVariable("type_engin") String name) {
        return alertService.getInProgressAlertsByTypeEngin(name);
    }

    @GetMapping("/getTimeInProgessEnginBytype/{start_date}/{end_date}/{type_engin}")
    public Map<String, Double> getTimeInProgessEnginBytype(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end,
            @PathVariable("type_engin") String type) {
        return alertService.getTimeInProgessEnginBytype(start, end, type);
    }

    @GetMapping("/getTimeSystemEngin/{start_date}/{end_date}/{type_engin}")
    public Map<String, Double> getTimeSystemEngin(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end, @PathVariable("type_engin") String type) {
        return alertService.getTimeSystemEngin(start, end, type);
    }

    @GetMapping("/calculMTBF/{start_date}/{end_date}/{type_engin}")
    public Map<String, List<Double>> calculMTBF(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end,
            @PathVariable("type_engin") String type) {
        return calculService.calculMTBF(start, end, type);
    }

    @GetMapping("/calculMTTR/{start_date}/{end_date}/{type_engin}")
    public Map<String, List<Double>> calculMTTR(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end,
            @PathVariable("type_engin") String type) {
        return calculService.calculMTTR(start, end, type);
    }

    @GetMapping("/calculDiponibility/{start_date}/{end_date}/{type_engin}")
    public Map<String, List<Double>> calculDiponibility(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end,
            @PathVariable("type_engin") String type) {
        return calculService.calculDiponibility(start, end, type);
    }

    @GetMapping("/calculIndicateurPerformance/{start_date}/{end_date}/{type_engin}")
    public Map<String, List<Double>> calculIndicateurPerformance(@PathVariable("start_date") LocalDate start,
            @PathVariable("end_date") LocalDate end,
            @PathVariable("type_engin") String type) {
        return calculService.calculIndicateurPerformance(start, end, type);
    }
}
