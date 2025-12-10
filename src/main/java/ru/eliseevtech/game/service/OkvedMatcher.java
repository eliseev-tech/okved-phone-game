package ru.eliseevtech.game.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.eliseevtech.game.model.OkvedFlatEntry;
import ru.eliseevtech.game.model.OkvedMatch;
import ru.eliseevtech.game.model.OkvedNode;
import ru.eliseevtech.game.repository.OkvedRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OkvedMatcher {

    private final OkvedRepository repository;

    private List<OkvedFlatEntry> flatEntries = Collections.emptyList();

    @PostConstruct
    public void buildFlatIndex() {
        List<OkvedFlatEntry> result = new ArrayList<>();
        for (OkvedNode node : repository.getRootNodes()) {
            traverse(node, result);
        }
        this.flatEntries = List.copyOf(result);
    }

    private void traverse(OkvedNode node, List<OkvedFlatEntry> target) {
        if (node.getCode() != null && node.getCode().matches("\\d[\\d.]*")) {
            String digits = node.getCode().replaceAll("\\D", "");
            target.add(new OkvedFlatEntry(node.getCode(), node.getName(), digits));
        }
        if (node.getItems() != null) {
            for (OkvedNode child : node.getItems()) {
                traverse(child, target);
            }
        }
    }

    public Optional<OkvedMatch> findBestSuffixMatch(String phoneDigits) {
        OkvedFlatEntry best = null;
        int bestLen = 0;

        for (OkvedFlatEntry entry : flatEntries) {
            String d = entry.digits();
            if (phoneDigits.endsWith(d) && d.length() > bestLen) {
                best = entry;
                bestLen = d.length();
            }
        }

        if (best == null) {
            return Optional.empty();
        }

        return Optional.of(new OkvedMatch(
                best.code(),
                best.name(),
                bestLen,
                false
        ));
    }

    /**
     * Резервная стратегия: детерминированный выбор по хэшу номера.
     */
    public OkvedMatch fallbackByHash(String phoneDigits) {
        int size = flatEntries.size();
        int idx = Math.floorMod(phoneDigits.hashCode(), size);
        OkvedFlatEntry entry = flatEntries.get(idx);

        return new OkvedMatch(
                entry.code(),
                entry.name(),
                0,
                true
        );
    }

}
