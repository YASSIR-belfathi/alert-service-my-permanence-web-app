package alerte_service.alerte_service.service;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import alerte_service.alerte_service.DTO.AlertDTO;
import alerte_service.alerte_service.constants.Engins;
import alerte_service.alerte_service.constants.SystemEngin;
import alerte_service.alerte_service.entity.Alert;
import alerte_service.alerte_service.entity.Engin;
import alerte_service.alerte_service.repository.AlertRepository;

@Service
public class AlertService {

    @Autowired
    private AlertRepository alertRepository;

    public List<Alert> createAlerts(List<Alert> alerts) {
        for (Alert alert : alerts) {
            if (Stream.of(alert.getEngin(), alert.getDemandeur(), alert.getNom_panne(),
                    alert.getPermanencier(), alert.getPoste(), alert.getRetour_avise(), alert.getRetour_sortie(),
                    alert.getSysteme(), alert.getType()).anyMatch(Objects::isNull)) {
                throw new RuntimeException("there is an error here");
            } else {
                alert.setStatut(true);
            }
        }
        alertRepository.insert(alerts);
        return alerts;
    }

    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public List<Alert> getInProgressAlerts() {
        try {
            List<Alert> inProgressCards = alertRepository.findInProgressCards("en-cours");
            return inProgressCards;
        } catch (Exception e) {
            throw new RuntimeException("there is an error here");
        }
    }

    public List<Alert> getInProgressAlertsInRealTime(Boolean getAlerts) {
        if (getAlerts) {
            try {
                List<Alert> inProgressCards = alertRepository.findInProgressCards("en-cours");
                return inProgressCards;
            } catch (Exception e) {
                throw new RuntimeException("there is an error here");
            }
        } else {
            return null;
        }
    }

    public Alert updateInfoAlert(String id_alert, Alert alert) {
        Optional<Alert> optionalAlert = alertRepository.findById(id_alert);

        if (optionalAlert.isPresent()) {
            alert.setId_alert(id_alert);
            return alertRepository.save(alert);
        } else {
            return alert;
        }
    }

    public List<Alert> getActualCards(LocalDate date) {
        List<Alert> listCards = alertRepository.findByDate_arret(date);

        if (!listCards.isEmpty()) {
            return listCards;
        } else {
            return null;
        }
    }

    public Map<Month, Map<String, Integer>> getAlertBetweeDate(LocalDate start, LocalDate end) {
        List<Alert> listCards = alertRepository.findByDateBetween(start, end);
        List<List<String>> listEngins = Engins.Engins;

        if (!listCards.isEmpty()) {
            Map<Month, List<Alert>> listCardsByMonth = listCards.stream()
                    .collect(Collectors.groupingBy(t -> t.getDate_arret().getMonth()));

            Map<Month, Map<String, Integer>> resultFilter = new EnumMap<>(Month.class);
            for (Month month : Month.values()) {
                List<Alert> listAlerts = listCardsByMonth.getOrDefault(month, List.of());
                String type = "Iconnue";
                Map<String, Integer> typeDuration = new HashMap<>();
                for (Alert alert : listAlerts) {
                    for (List<String> engin : listEngins) {
                        if (alert.getEngin().equals(engin.get(0))) {
                            type = engin.get(1);
                            break;
                        }
                    }
                    typeDuration.merge(type, 1, Integer::sum);
                }
                resultFilter.put(month, typeDuration);
            }

            return resultFilter;
        } else {
            return Map.of();
        }
    }

    public Map<Month, Map<String, Integer>> getAlertBetweeDateInRealTime(LocalDate start, LocalDate end,
            Boolean sendData) {
        if (sendData) {
            Map<Month, Map<String, Integer>> listCards = getAlertBetweeDate(start, end);
            return listCards;
        } else {
            return null;
        }
    }

    public Map<String, List<Integer>> getInfoEngin() {
        List<Alert> listInProgress = getInProgressAlerts();
        List<List<String>> listEngins = Engins.Engins;

        List<AlertDTO> SetListInProgress = listInProgress.stream().map(alert -> {
            AlertDTO alertDTO = new AlertDTO();
            alertDTO.setEngin(alert.getEngin());
            alertDTO.setDate_arret(alert.getDate_arret());
            alertDTO.setDate_sortie(alert.getDate_sortie());
            alertDTO.setDemandeur(alert.getDemandeur());
            alertDTO.setDescription_pannes(alert.getDescription_pannes());
            alertDTO.setDuree_arret(alert.getDuree_arret());
            alertDTO.setHeure_arret(alert.getHeure_arret());
            alertDTO.setHeure_sortie(alert.getHeure_sortie());
            alertDTO.setNom_panne(alert.getNom_panne());
            alertDTO.setPermanencier(alert.getPermanencier());
            alertDTO.setPosition(alert.getPosition());
            alertDTO.setPoste(alert.getPoste());

            return alertDTO;
        }).collect(Collectors.toList());

        Set<AlertDTO> listInProgressSet = new HashSet<>(SetListInProgress);

        if (!listInProgress.isEmpty()) {
            Map<String, Integer> resultFilter = new HashMap<>();
            for (AlertDTO alert : listInProgressSet) {
                String engin = alert.getEngin();

                String type = "Inconnue";
                for (List<String> enginType : listEngins) {
                    if (enginType.get(0).equalsIgnoreCase(engin)) {
                        type = enginType.get(1);
                        break;
                    }
                }
                resultFilter.merge(type, 1, Integer::sum);
            }
            for (List<String> enginType : listEngins) {
                if (!resultFilter.containsKey(enginType.get(1))) {
                    resultFilter.put(enginType.get(1), 0);
                }
            }

            Map<String, List<Integer>> result = new HashMap<>();
            List<Engin> listEngin = Engins.EnginDisp;
            for (Map.Entry<String, Integer> entry : resultFilter.entrySet()) {
                Boolean find = false;
                for (Engin engin : listEngin) {
                    if (engin.getName_engin() == entry.getKey()) {
                        result.put(engin.getName_engin(),
                                List.of((engin.getDisponibility() - entry.getValue()), entry.getValue()));
                        find = true;
                        break;
                    }
                }

                if (!find) {
                    result.put(entry.getKey(), List.of(0, entry.getValue()));
                } else if (find) {
                    find = false;
                }
            }

            return result;
        } else {
            return null;
        }
    }

    public Map<String, List<Integer>> getInfoEnginRealTime(Boolean send) {
        if (send) {
            List<Alert> listInProgress = getInProgressAlerts();
            List<List<String>> listEngins = Engins.Engins;

            List<AlertDTO> SetListInProgress = listInProgress.stream().map(alert -> {
                AlertDTO alertDTO = new AlertDTO();
                alertDTO.setEngin(alert.getEngin());
                alertDTO.setDate_arret(alert.getDate_arret());
                alertDTO.setDate_sortie(alert.getDate_sortie());
                alertDTO.setDemandeur(alert.getDemandeur());
                alertDTO.setDescription_pannes(alert.getDescription_pannes());
                alertDTO.setDuree_arret(alert.getDuree_arret());
                alertDTO.setHeure_arret(alert.getHeure_arret());
                alertDTO.setHeure_sortie(alert.getHeure_sortie());
                alertDTO.setNom_panne(alert.getNom_panne());
                alertDTO.setPermanencier(alert.getPermanencier());
                alertDTO.setPosition(alert.getPosition());
                alertDTO.setPoste(alert.getPoste());

                return alertDTO;
            }).collect(Collectors.toList());

            Set<AlertDTO> listInProgressSet = new HashSet<>(SetListInProgress);

            if (!listInProgress.isEmpty()) {
                Map<String, Integer> resultFilter = new HashMap<>();
                for (AlertDTO alert : listInProgressSet) {
                    String engin = alert.getEngin();

                    String type = "Inconnue";
                    for (List<String> enginType : listEngins) {
                        if (enginType.get(0).equalsIgnoreCase(engin)) {
                            type = enginType.get(1);
                            break;
                        }
                    }
                    resultFilter.merge(type, 1, Integer::sum);
                }
                for (List<String> enginType : listEngins) {
                    if (!resultFilter.containsKey(enginType.get(1))) {
                        resultFilter.put(enginType.get(1), 0);
                    }
                }

                Map<String, List<Integer>> result = new HashMap<>();
                List<Engin> listEngin = Engins.EnginDisp;
                for (Map.Entry<String, Integer> entry : resultFilter.entrySet()) {
                    Boolean find = false;
                    for (Engin engin : listEngin) {
                        if (engin.getName_engin() == entry.getKey()) {
                            result.put(engin.getName_engin(),
                                    List.of((engin.getDisponibility() - entry.getValue()), entry.getValue()));
                            find = true;
                            break;
                        }
                    }

                    if (!find) {
                        result.put(entry.getKey(), List.of(0, entry.getValue()));
                    } else if (find) {
                        find = false;
                    }
                }

                return result;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public Map<String, Double> getHeureArret(LocalDate start, LocalDate end) {
        List<Alert> listAlertBetweenDate = alertRepository.findByDateBetween(start, end);

        if (listAlertBetweenDate.isEmpty()) {
            return Map.of();
        }

        Map<String, Double> result = new HashMap<>();
        List<List<String>> engins = Engins.Engins;

        for (Alert alert : listAlertBetweenDate) {
            String type = "Inconnue";
            if (alert.getDuree_arret().equalsIgnoreCase("en-cours")) {
                continue;
            }
            for (List<String> engin : engins) {
                if (alert.getEngin().equalsIgnoreCase(engin.get(0))) {
                    type = engin.get(1);
                    break;
                }
            }
            result.merge(type, Double.parseDouble(alert.getDuree_arret().split("h")[0]), Double::sum);
        }

        List<String> typeEngins = Engins.typeEngins;

        for (String engin : typeEngins) {
            Boolean find = false;
            for (String keyResult : result.keySet()) {
                if (engin.equalsIgnoreCase(keyResult)) {
                    find = true;
                }
            }
            if (!find) {
                result.put(engin, Double.parseDouble("0"));
            }
        }

        return result;
    }

    public List<Alert> getInProgressAlertsByTypeEngin(String name) {
        Boolean find = false;
        List<String> typeEngins = Engins.typeEngins;

        for (String type : typeEngins) {
            if (name.equalsIgnoreCase(type)) {
                find = true;
                break;
            }
        }

        if (!find) {
            return List.of();
        }

        List<List<String>> listEngins = Engins.Engins.stream().filter(engin -> engin.get(1).equalsIgnoreCase(name))
                .collect(Collectors.toList());

        List<Alert> result = new ArrayList<>();

        for (List<String> engin : listEngins) {

            // This way prevent to get a multiple engin with the same alert infomartions
            Alert alert = alertRepository.findByNameEngin(engin.get(0), "en-cours");

            if (alert == null) {
                continue;
            }

            result.add(alert);
        }

        return result;
    }

    public Map<String, Double> getTimeInProgessEnginBytype(LocalDate start, LocalDate end, String type) {
        List<List<String>> listEngins = Engins.Engins.stream().filter(engin -> engin.get(1).equalsIgnoreCase(type))
                .collect(Collectors.toList());
        Map<String, Double> result = new HashMap<>();
        for (List<String> engin : listEngins) {
            List<Alert> listAlerts = alertRepository.findByDateAndByName(start, end, engin.get(0),
                    Arrays.asList("en-cours"));
            // make if the list is empty
            if (!listAlerts.isEmpty()) {
                for (Alert alert : listAlerts) {
                    result.merge(engin.get(0), Double.parseDouble(alert.getDuree_arret().split("h")[0]), Double::sum);
                }
            } else {
                result.put(engin.get(0), 0.0);
            }
        }

        return result;
    }

    public Map<String, Double> getTimeSystemEngin(LocalDate start, LocalDate end, String type) {
        List<String> listEngins = Engins.Engins.stream().filter(engin -> engin.get(1).equalsIgnoreCase(type))
                .map(engin -> {
                    return engin.get(0);
                })
                .collect(Collectors.toList());
        List<String> listSystem = SystemEngin.listSystem;
        Map<String, Double> result = new HashMap<>();

        for (String system : listSystem) {
            List<Alert> listAlerts = alertRepository.findByDateAndBySystem(start, end, system).stream()
                    .filter(engin -> listEngins.contains(engin.getEngin())).collect(Collectors.toList());
            if (!listAlerts.isEmpty()) {
                for (Alert alert : listAlerts) {
                    result.merge(system, Double.parseDouble(alert.getDuree_arret().split("h")[0]), Double::sum);
                }
            } else {
                result.put(system, 0.0);
            }
        }

        return result;
    }
}
