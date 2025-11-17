package dev.aksifar.mcp.tools;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.aksifar.mcp.record.Conference;
import dev.aksifar.mcp.record.Session;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class SessionTools {

    private final ObjectMapper objectMapper;

    List<Session> sessions = new ArrayList<>();

    public SessionTools(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    private void init() {
        log.info("Loading sessions from json file...");
        try (var inputSream = getClass().getResourceAsStream("/sessions.json")) {
            var conference = objectMapper.readValue(inputSream, Conference.class);
            sessions = conference.sessions();
            log.info("Loaded {} sessions from json file.", sessions.size());
        } catch (IOException e) {
            log.error("Failed to load sessions from json file.", e);
        }
    }

    @Tool(name = "spring-io-sessions", description = "Get all sessions from the Spring I/O 2025 conference.")
    public List<Session> getAllSessions() {
        return sessions;
    }
}
