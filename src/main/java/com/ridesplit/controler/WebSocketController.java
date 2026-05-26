package com.ridesplit.controler;

import com.ridesplit.dto.LocationMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/driver-location")
    public void receiveAndBroadcastDriverLocation(@Payload LocationMessage message) {
        messagingTemplate.convertAndSend("/topic/ride/" + message.getRideId(), message);
    }
}