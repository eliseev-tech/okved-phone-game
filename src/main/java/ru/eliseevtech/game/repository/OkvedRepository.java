package ru.eliseevtech.game.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import ru.eliseevtech.game.model.OkvedNode;

import java.io.IOException;
import java.net.URL;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class OkvedRepository {

    private final ObjectMapper objectMapper;

    @Value("${okved.url:https://github.com/bergstar/testcase/raw/master/okved.json}")
    private String okvedUrl;

    @Getter
    private List<OkvedNode> rootNodes;

    @PostConstruct
    public void init() throws IOException {
        reload();
    }

    public synchronized void reload() throws IOException {
        log.info("Loading OKVED data from {}", okvedUrl);
        URL url = new URL(okvedUrl);
        this.rootNodes = objectMapper.readValue(url, new TypeReference<>() {
        });
        log.info("OKVED data loaded: {} root nodes", rootNodes.size());
    }

}
