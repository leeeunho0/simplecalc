package com.study.calc.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CalcRequest {
  private Double a;
  private Double b;
  private String op;
}
