package com.stackly.disasterrecoverysystem.controller;

import com.stackly.disasterrecoverysystem.dto.RestoreRequest;
import com.stackly.disasterrecoverysystem.entity.RestoreLog;
import com.stackly.disasterrecoverysystem.repository.RestoreLogRepository;
import com.stackly.disasterrecoverysystem.service.RestoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restore")
@RequiredArgsConstructor
public class RestoreController {

    private final RestoreService restoreService;
    private final RestoreLogRepository restoreRepository;

    @PostMapping
    public String restore(@RequestBody RestoreRequest request) {
        return restoreService.restore(request);
    }

    @GetMapping
    public List<RestoreLog> getAllRestores() {
        return restoreRepository.findAll();
    }
}