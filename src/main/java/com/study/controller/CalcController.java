package com.study.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.study.calc.dto.CalcRequest;
import com.study.calc.dto.CalcResponse;
import com.study.calc.dto.ErrorResponse;
import com.study.service.CalcService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class CalcController {

  private final CalcService calcService;

  @PostMapping
  public ResponseEntity<Object> calc(@RequestBody CalcRequest data) {
    // 1. 값이 빠졌으면 400
    if (data.getA() == null || data.getB() == null || data.getOp() == null) {
      return ResponseEntity.status(400)
          .body(new ErrorResponse(400, "숫자 2개와 연산자를 모두 보내주세요."));
    }

    // 2. 지원하는 연산자인지 확인
    String op = data.getOp();
    boolean validOp = op.equals("+") || op.equals("-") || op.equals("/");

    // 3. 0으로 나누기 막기
    if (!validOp) {
      return ResponseEntity.status(400)
          .body(new ErrorResponse(400, "지원하지 않는 연산자 입니다."));
    }

    // 4. 통과했으면 Service 에게 계산을 맡기고 DTO로 응답
    double result = calcService.calculate(data.getA(), data.getB(), op);
    return ResponseEntity.ok(new CalcResponse(result));
  }
}
