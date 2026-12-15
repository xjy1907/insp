package com.jiubaiji.insp.module.entity;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Blog {
  private Long id;
  private String coverImages;
  private String content;
  private String sourceUrl;
  private Long createTime;
  private Long updateTime;
  private Integer isDeleted;
}
