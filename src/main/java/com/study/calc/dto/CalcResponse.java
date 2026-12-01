package com.study.calc.dto;

import lombok.Getter;

@Getter
public class CalcResponse {
  private final double result;

  public CalcResponse(double result) {
    this.result = result;
  }
}
