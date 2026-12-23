package com.jiubaiji.insp.console.domain;

import java.util.List;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class BlogInfoVo {
  private List<String> coverImages;
  private String content;
  private String sourceUrl;
  // 新增：格式化后的时间字符串
  private String createTime;
  private String updateTime;
}
