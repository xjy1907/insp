package com.jiubaiji.insp.console.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** 全局异常兜底处理器，只处理Controller没有try‑catch漏掉的异常 对外统一返回：网络繁忙，不抛出堆栈给前端 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

  /** 捕获所有未被controller处理的Exception，作为最后兜底 */
  @ExceptionHandler(Exception.class)
  public String handleAllException(Exception e) {
    // 服务端打完整日志，方便后台排查bug
    log.error("全局异常捕获，系统出现未处理异常", e);
    // 前端只返回固定提示，不暴露任何异常信息
    return "网络繁忙";
  }
}
