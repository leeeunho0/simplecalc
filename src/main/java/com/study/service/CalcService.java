package com.study.service;

import org.springframework.stereotype.Service;

@Service
public class CalcService {
  public double calculate(double a, double b, String op) {
    double result = 0;

    if (op.equals("+")) {
      result = a + b;
    } else if (op.equals("-")) {
      result = a - b;
    } else if (op.equals("/")) {
      result = a / b;
    }
    return result;
  }
}
