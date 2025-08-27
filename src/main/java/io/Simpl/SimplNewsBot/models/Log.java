package io.Simpl.SimplNewsBot.models;

import lombok.Getter;
import lombok.Setter;

/**
 * Новость
 */
@Getter
@Setter
public class Log {

    private Long id;

    private String detailText;

    private String datePublish;

}
