package ru.narseev.MySecondTestSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.narseev.MySecondTestSpringBoot.model.Response;
import ru.narseev.MySecondTestSpringBoot.util.DateTimeUtil;

import java.util.Date;

@Slf4j
@Service
@Qualifier("ModifySystemTimeResponseService")
public class ModifySystemTimeResponseService
        implements ModifyResponseService {
    @Override
    public Response modify(Response response) {

        response.setSystemTime(DateTimeUtil.getCustomDateFormat()
                .format(new Date()));
        log.info("Изменен response.systemTime: {}", response);

        return response;
    }
}
