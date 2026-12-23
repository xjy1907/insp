package com.jiubaiji.insp.console.domain;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class BlogListVo {
  private String wallImage;
  private String content;
  private Long blogId;
}
