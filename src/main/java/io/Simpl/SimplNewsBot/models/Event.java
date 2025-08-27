package io.Simpl.SimplNewsBot.models;

import lombok.Getter;
import lombok.Setter;

/**
 * Событие
 */
@Getter
@Setter
public class Event {

    private Long id;

    private String name;

    private String dateFrom;

    private String dateTo;

}
