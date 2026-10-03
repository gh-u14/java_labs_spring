package ru.narseev.MySecondTestSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.narseev.MySecondTestSpringBoot.model.Response;

@Service
public interface ModifyResponseService {

    Response modify(Response response);

}
