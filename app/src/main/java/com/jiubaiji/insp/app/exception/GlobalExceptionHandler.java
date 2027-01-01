package com.jiubaiji.insp.app.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

  @ExceptionHandler(Exception.class)
  public String handleAllException(Exception e) {
    log.error("APP接口全局兜底异常", e);
    // 如果APP前端约定别的提示，改成约定文字
    return "网络繁忙";
  }
}
