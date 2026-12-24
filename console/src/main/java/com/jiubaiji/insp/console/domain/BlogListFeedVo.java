package com.jiubaiji.insp.console.domain;

import java.util.List;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class BlogListFeedVo {
  private List<BlogListVo> blogList;
  private Long total;
  private Integer pageSize = 10;
}
