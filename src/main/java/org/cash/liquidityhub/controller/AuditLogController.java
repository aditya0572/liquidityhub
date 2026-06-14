package org.cash.liquidityhub.controller;


import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.service.AuditLogService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
    @RequestMapping("/api/audit")
    @RequiredArgsConstructor
    public class AuditLogController {

        private final AuditLogService service;

        @PostMapping
        public String log(@RequestParam String action,
                          @RequestParam Long userId,
                          @RequestParam String entityType,
                          @RequestParam Long recordId) {

            service.log(action, userId, entityType, recordId);
            return "Logged successfully";
        }

}
