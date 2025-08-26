package alerte_service.alerte_service.Controller;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RestController;

import alerte_service.alerte_service.entity.Alert;
import alerte_service.alerte_service.service.AlertService;

@RestController
public class WebSocketController {

    @Autowired
    private AlertService alertService;

    @MessageMapping("/getInProgress")
    @SendTo("/topic/getInProgress")
    public List<Alert> getInProgressAlerts(Boolean getAlerts) {
        return alertService.getInProgressAlertsInRealTime(getAlerts);
    }

    @MessageMapping("/getCardsBetweenDate/{start_date}/{end_date}")
    @SendTo("/topic/getCardsBetweenDate")
    public Map<Month, Map<String, Integer>> getCardsBetweenDate(@DestinationVariable("start_date") LocalDate start,
            @DestinationVariable("end_date") LocalDate end, Boolean sendData) {
        return alertService.getAlertBetweeDateInRealTime(start, end, sendData);
    }

    @MessageMapping("/getEnginInfo")
    @SendTo("/topic/getEnginInfo")
    public Map<String, List<Integer>> getInfoEnginRealTime(Boolean send) {
        return alertService.getInfoEnginRealTime(send);
    }
}
