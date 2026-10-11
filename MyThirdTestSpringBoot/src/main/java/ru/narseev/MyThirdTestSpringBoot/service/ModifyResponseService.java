package ru.narseev.MyThirdTestSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.narseev.MyThirdTestSpringBoot.model.Response;

@Service
public interface ModifyResponseService {

    Response modify(Response response);

}
