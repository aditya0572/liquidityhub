package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.DailyPosition;
import org.cash.liquidityhub.service.DailyPositionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


    @RestController
    @RequestMapping("/api/cash")
    @RequiredArgsConstructor
    public class DailyPositionController {

        private final DailyPositionService service;

        @PostMapping
        public DailyPosition create(@RequestBody DailyPosition dp) {
            return service.create(dp);
        }

}
