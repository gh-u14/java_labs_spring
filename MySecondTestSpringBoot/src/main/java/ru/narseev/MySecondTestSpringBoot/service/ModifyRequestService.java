package ru.narseev.MySecondTestSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.narseev.MySecondTestSpringBoot.model.Request;

@Service
public interface ModifyRequestService {

    void modify(Request request);
}
