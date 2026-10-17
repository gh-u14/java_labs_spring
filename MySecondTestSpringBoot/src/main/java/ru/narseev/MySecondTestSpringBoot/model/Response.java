package ru.narseev.MySecondTestSpringBoot.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Response {

    /** Уникальный идентификатор запроса из Request*/
    private String uid;

    /** Уникальный идентификатор операции из Request*/
    private String operationUid;

    /** Время формирования ответа*/
    private String systemTime;

    /** Результат обработки: success или failed*/
    private Codes code;

    /** Код ошибки (при успешной обработке пустой)*/
    private ErrorCodes errorCode;

    /** Текст ошибки (при успешной обработке пустой)*/
    private ErrorMessages errorMessage;

    /** Итоговая премия: годовая и, для управленцев, квартальная*/
    private Double annualBonus;
}