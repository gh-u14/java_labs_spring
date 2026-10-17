package ru.narseev.MySecondTestSpringBoot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.narseev.MySecondTestSpringBoot.exception.UnsupportedCodeException;
import ru.narseev.MySecondTestSpringBoot.model.*;
import ru.narseev.MySecondTestSpringBoot.exception.ValidationFailedException;
import ru.narseev.MySecondTestSpringBoot.service.AnnualBonusService;
import ru.narseev.MySecondTestSpringBoot.service.ModifyRequestService;
import ru.narseev.MySecondTestSpringBoot.service.ModifyResponseService;
import ru.narseev.MySecondTestSpringBoot.service.ValidationService;

import jakarta.validation.Valid;
import ru.narseev.MySecondTestSpringBoot.util.DateTimeUtil;

import java.util.Date;

@Slf4j
@RestController
public class MyController {

    private final ValidationService validationService;

    private final ModifyResponseService modifyResponseService;

    private final ModifyRequestService modifyRequestService;

    private final AnnualBonusService annualBonusService;

    public MyController(ValidationService validationService,
                        @Qualifier("ModifySystemTimeResponseService")
                        ModifyResponseService modifyResponseService,
                        @Qualifier("ModifySourceRequestService")
                        ModifyRequestService modifyRequestService,
                        AnnualBonusService annualBonusService) {
        this.validationService = validationService;
        this.modifyResponseService = modifyResponseService;
        this.modifyRequestService = modifyRequestService;
        this.annualBonusService = annualBonusService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request,
                                             BindingResult bindingResult) {

        String systemTime = DateTimeUtil.getCustomDateFormat().format(new Date());
        request.setSystemTime(systemTime);
        log.info("Входящий request: {}", request);

        Response response = successResponse(request, systemTime);
        log.info("Сформирован initial response: {}", response);

        try {
            validationService.isValid(bindingResult);
            if ("123".equals(request.getUid())) {
                throw new UnsupportedCodeException("Unsupported uid: " + request.getUid());
            }
        } catch (ValidationFailedException e) {
            return failed(response, ErrorCodes.VALIDATION_EXCEPTION, ErrorMessages.VALIDATION,
                    HttpStatus.BAD_REQUEST, "Ошибка валидации: " + e.getMessage());
        } catch (UnsupportedCodeException e) {
            return failed(response, ErrorCodes.UNSUPPORTED_EXCEPTION, ErrorMessages.UNSUPPORTED,
                    HttpStatus.BAD_REQUEST, "UnsupportedCodeException: " + e.getMessage());
        } catch (Exception e) {
            return failed(response, ErrorCodes.UNKNOWN_EXCEPTION, ErrorMessages.UNKNOWN,
                    HttpStatus.INTERNAL_SERVER_ERROR, "Непредвиденная ошибка: " + e.getMessage());
        }

        double annualBonus = annualBonusService.calculate(
                request.getPosition(),
                request.getSalary(),
                request.getBonus(),
                request.getWorkDays()
        );
        double quarterlyBonus = annualBonusService.calculateQuarterlyBonus(
                request.getPosition(),
                request.getSalary(),
                request.getBonus(),
                request.getWorkDays()
        );
        annualBonus = annualBonus + quarterlyBonus;

        Response modifiedResponse = modifyResponseService.modify(response);
        modifiedResponse.setAnnualBonus(annualBonus);
        modifyRequestService.modify(request);
        log.info("Итоговый response: {}", modifiedResponse);

        return new ResponseEntity<>(modifiedResponse, HttpStatus.OK);
    }

    private Response successResponse(Request request, String systemTime) {
        return Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(systemTime)
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
    }

    private ResponseEntity<Response> failed(Response response,
                                            ErrorCodes errorCode,
                                            ErrorMessages errorMessage,
                                            HttpStatus status,
                                            String logMessage) {
        log.error(logMessage);
        response.setCode(Codes.FAILED);
        response.setErrorCode(errorCode);
        response.setErrorMessage(errorMessage);
        log.info("Изменен response: {}", response);
        return new ResponseEntity<>(response, status);
    }
}
