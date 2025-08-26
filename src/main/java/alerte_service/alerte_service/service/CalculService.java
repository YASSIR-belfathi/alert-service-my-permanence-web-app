package alerte_service.alerte_service.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import alerte_service.alerte_service.constants.Engins;
import alerte_service.alerte_service.entity.Alert;
import alerte_service.alerte_service.repository.AlertRepository;

@Service
public class CalculService {
    @Autowired
    private AlertRepository alertRepository;

    // [sommeheureArrêt, MTBF]
    public Map<String, List<Double>> calculMTBF(LocalDate start, LocalDate end, String type) {
        List<List<String>> listEngins = Engins.Engins.stream().filter(engin -> engin.get(1).equalsIgnoreCase(type))
                .collect(Collectors.toList());

        long dates = ChronoUnit.DAYS.between(start, end);
        long hours = dates * 24;

        Map<String, List<Double>> result = new HashMap<>();
        for (List<String> engin : listEngins) {
            List<Alert> listAlerts = alertRepository.findByDateAndByName(start, end, engin.get(0),
                    Arrays.asList("en-cours"));

            List<Double> listValues = new ArrayList<>();
            Double HeureArret = 0.0;
            if (!listAlerts.isEmpty()) {
                for (Alert alert : listAlerts) {
                    String[] alertHour = alert.getDuree_arret().split("h");
                    if (alertHour.length > 1) {
                        HeureArret += Double.parseDouble(alertHour[0])
                                + (Double.parseDouble(alertHour[1]) / (60));
                    } else {
                        HeureArret += Double.parseDouble(alertHour[0]);
                    }
                }
                listValues.add(HeureArret);
                listValues.add((Double) (hours - HeureArret) / listAlerts.size());
                result.put(engin.get(0), listValues);
            } else {
                listValues.add(0.0);
                listValues.add(0.0);
                result.put(engin.get(0), listValues);
            }
        }

        return result;
    }

    // [heure d'arrêt ,nombre d'arrêt, MTTR ]
    public Map<String, List<Double>> calculMTTR(LocalDate start, LocalDate end, String type) {
        List<List<String>> listEngins = Engins.Engins.stream().filter(engin -> engin.get(1).equalsIgnoreCase(type))
                .collect(Collectors.toList());

        Map<String, List<Double>> result = new HashMap<>();
        for (List<String> engin : listEngins) {
            List<Alert> listAlerts = alertRepository.findByDateAndByName(start, end, engin.get(0),
                    Arrays.asList("en-cours"));

            List<Double> listValues = new ArrayList<>();
            Double HeureArret = 0.0;
            if (!listAlerts.isEmpty()) {
                for (Alert alert : listAlerts) {
                    String[] alertHour = alert.getDuree_arret().split("h");
                    if (alertHour.length > 1) {
                        HeureArret += Double.parseDouble(alertHour[0])
                                + (Double.parseDouble(alertHour[1]) / (60));
                    } else {
                        HeureArret += Double.parseDouble(alertHour[0]);
                    }
                }
                listValues.add(HeureArret);
                listValues.add((double) listAlerts.size());
                listValues.add((Double) HeureArret / listAlerts.size());
                result.put(engin.get(0), listValues);
            } else {
                listValues.add(0.0);
                listValues.add(0.0);
                listValues.add(0.0);
                result.put(engin.get(0), listValues);
            }
        }

        return result;
    }

    // [nombre des heures d'arrêt, MTBF, MTTR, Disponibilité]
    public Map<String, List<Double>> calculDiponibility(LocalDate start, LocalDate end, String type) {
        Map<String, List<Double>> mtbfValue = calculMTBF(start, end, type);
        Map<String, List<Double>> mttrValue = calculMTTR(start, end, type);

        List<List<String>> listEngins = Engins.Engins.stream().filter(engin -> engin.get(1).equalsIgnoreCase(type))
                .collect(Collectors.toList());

        Map<String, List<Double>> result = new HashMap<>();
        for (List<String> engin : listEngins) {
            List<Double> listValues = new ArrayList<>();

            listValues.add(mtbfValue.get(engin.get(0)).get(0));
            listValues.add(mtbfValue.get(engin.get(0)).get(1));
            listValues.add(mttrValue.get(engin.get(0)).get(1));
            if ((!mtbfValue.get(engin.get(0)).get(0).equals(0.0)) && (!mtbfValue.get(engin.get(0)).get(1).equals(0.0))
                    && (!mttrValue.get(engin.get(0)).get(1).equals(0.0))) {
                Double disponibility = mtbfValue.get(engin.get(0)).get(1)
                        / (mttrValue.get(engin.get(0)).get(1) + mtbfValue.get(engin.get(0)).get(1));
                disponibility = disponibility * 100;
                listValues.add(disponibility);
            } else {
                listValues.add(0.0);
            }

            result.put(engin.get(0), listValues);
        }

        return result;
    }

    // [disponibilité, MTBF%, indicateur_performance]
    public Map<String, List<Double>> calculIndicateurPerformance(LocalDate start, LocalDate end, String type) {
        List<List<String>> listEngins = Engins.Engins.stream().filter(engin -> engin.get(1).equalsIgnoreCase(type))
                .collect(Collectors.toList());
        Map<String, List<Double>> mtbfValue = calculMTBF(start, end, type);
        Map<String, List<Double>> disponibility = calculDiponibility(start, end, type);

        Double sommeMTBF = 0.0;

        for (List<Double> value : mtbfValue.values()) {
            sommeMTBF += value.get(1);
        }

        Map<String, List<Double>> result = new HashMap<>();

        for (List<String> engin : listEngins) {
            List<Double> values = new ArrayList<>();

            values.add(disponibility.get(engin.get(0)).get(3));
            if (!sommeMTBF.equals(0.0)) {
                values.add((mtbfValue.get(engin.get(0)).get(1) * 100) / sommeMTBF);
            } else {
                values.add(0.0);
            }
            values.add((disponibility.get(engin.get(0)).get(3) * 0.8) + (mtbfValue.get(engin.get(0)).get(1) * 0.2));

            result.put(engin.get(0), values);
        }

        return result;
    }
}
