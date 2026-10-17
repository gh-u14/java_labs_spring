package ru.narseev.MySecondTestSpringBoot.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Request {

    /** Уникальный идентификатор запроса*/
    @NotBlank(message = "UID не может быть пустым")
    @Size(max = 32)
    private String uid;

    /** Уникальный идентификатор операции*/
    @NotBlank
    @Size(max = 32)
    private String operationUid;

//    private Systems systemName;
    /** Наименование системы-источника запроса*/
    private String systemName;

    /** Время формирования запроса*/
    @NotBlank
    private String systemTime;

    /** Источник запроса. Перед отправкой в Service 2 заменяется на Service 1*/
    private String source;

    /** Должность сотрудника*/
    private Positions position;

    /** Оклад сотрудника*/
    private Double salary;

    /** Коэффициент премии*/
    private Double bonus;

    /** Количество рабочих дней в году*/
    private Integer workDays;

    /** Идентификатор коммуникации*/
    private Integer communicationId;

    /** Идентификатор шаблона сообщения*/
    private Integer templateId;

    /** Код продукта*/
    private Integer productCode;

    /** Код SMS*/
    private Integer smsCode;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemName='" + systemName + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", source='" + source + '\'' +
                ", position=" + position +
                ", salary=" + salary +
                ", bonus=" + bonus +
                ", workDays=" + workDays +
                ", communicationId=" + communicationId +
                ", templateId=" + templateId +
                ", productCode=" + productCode +
                ", smsCode=" + smsCode +
                '}';
    }
}
