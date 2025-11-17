package com.example.ComfortableSoft.controller;

import com.example.ComfortableSoft.service.NumberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "number_controller", description = "Единственный контроллер с единственным методом для получения N-ного минимального числа из локального Excel-файла")
@RestController
@RequestMapping("/api/number")
public class NumberController {

    private final NumberService numberService;

    @Autowired
    public NumberController(NumberService numberService) {
        this.numberService = numberService;
    }

    @Operation(
            summary = "Get-метод для получения N-ного минимального числа из локального Excel-файла",
            description = "Принимает путь к файлу и число N в обязательных параметрах запросах и отправляет в сервис для извлечения N-ного минимального числа")
    @GetMapping("/get_nmin_number")
    public ResponseEntity<?> getNMinNumber(@RequestParam String filePath, @RequestParam int n) {
        try {
            int number = numberService.getNMinNumber(filePath, n);
            return ResponseEntity.ok(number);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
