package org.example.advancedexceptionhandlinginspringboottopicdemo.controller;

import jakarta.validation.Valid;
import org.example.advancedexceptionhandlinginspringboottopicdemo.exception.CustomErrorMessage;
import org.example.advancedexceptionhandlinginspringboottopicdemo.exception.FlightNotFoundException;
import org.example.advancedexceptionhandlinginspringboottopicdemo.model.FlightInfo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
public class FlightController {

    private final List<FlightInfo> flightInfoList = Collections.synchronizedList(
            new ArrayList<>());

    public FlightController() {
        flightInfoList.add(
                new FlightInfo(
                        1,
                        "Delhi Indira Gandhi",
                        "Stuttgart",
                        "D80"));
        flightInfoList.add(
                new FlightInfo(
                        2,
                        "Tokyo Haneda",
                        "Frankfurt",
                        "110"));
    }

    @GetMapping("flights/{id}")
    public FlightInfo getFlightInfo(@PathVariable long id) {
        for (var flightInfo : flightInfoList) {
            if (flightInfo.getId() == id) {
                return flightInfo;
            }
        }

        throw new FlightNotFoundException("Flight info not found id=" + id);
    }

    @PostMapping("/flights/new")
    public void addNewFlightInfo(@Valid @RequestBody FlightInfo flightInfo) {
        flightInfoList.add(flightInfo);
    }

    // Перехватывает исключения только внутри этого класса

//    @ExceptionHandler(FlightNotFoundException.class)
//    public ResponseEntity<CustomErrorMessage> handleFlightNotFound(
//            FlightNotFoundException e, WebRequest request) {
//
//        CustomErrorMessage body = new CustomErrorMessage(
//                HttpStatus.NOT_FOUND.value(),
//                LocalDateTime.now(),
//                e.getMessage(),
//                request.getDescription(false));
//
//        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
//    }
}
