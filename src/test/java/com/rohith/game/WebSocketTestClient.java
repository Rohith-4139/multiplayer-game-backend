package com.rohith.game;

import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class WebSocketTestClient {

    public static void main(String[] args) throws Exception {

        StandardWebSocketClient webSocketClient =
                new StandardWebSocketClient();

        WebSocketStompClient stompClient =
                new WebSocketStompClient(webSocketClient);

        stompClient.setMessageConverter(
                new MappingJackson2MessageConverter()
        );

        StompSession session = stompClient
                .connectAsync(
                        "ws://localhost:8080/ws/game",
                        new StompSessionHandlerAdapter() {

                            @Override
                            public void afterConnected(
                                    StompSession session,
                                    StompHeaders headers) {

                                System.out.println(
                                        "CONNECTED TO GAME SERVER"
                                );

                                session.subscribe(
                                        "/topic/game-state",
                                        new StompFrameHandler() {

                                            @Override
                                            public Type getPayloadType(
                                                    StompHeaders headers) {
                                                return Map.class;
                                            }

                                            @Override
                                            public void handleFrame(
                                                    StompHeaders headers,
                                                    Object payload) {

                                                System.out.println(
                                                        "GAME UPDATE RECEIVED: "
                                                                + payload
                                                );
                                            }
                                        }
                                );

                                Map<String, String> message =
                                        new HashMap<>();

                                message.put(
                                        "roomId",
                                        "room-235a586c"
                                );

                                message.put(
                                        "player",
                                        "Player1"
                                );

                                message.put(
                                        "action",
                                        "MOVE"
                                );

                                session.send(
                                        "/app/game/update",
                                        message
                                );

                                System.out.println(
                                        "GAME UPDATE SENT: Player1 -> MOVE"
                                );
                            }
                        })
                .get();

        Thread.sleep(5000);

        session.disconnect();
        stompClient.stop();

        System.out.println("TEST COMPLETED");
    }
}