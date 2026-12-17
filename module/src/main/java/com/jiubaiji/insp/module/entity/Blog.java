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
  private Integer createTime;
  private Integer updateTime;
  private Integer isDeleted;
}
