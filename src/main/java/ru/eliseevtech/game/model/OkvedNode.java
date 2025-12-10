package ru.eliseevtech.game.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

/**
 * Узел дерева ОКВЭД.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OkvedNode {

    private String code;
    private String name;
    private List<OkvedNode> items;

}
