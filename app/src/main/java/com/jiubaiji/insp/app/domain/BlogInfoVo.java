package com.jiubaiji.insp.app.domain;

import java.util.List;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class BlogInfoVo {

  private List<String> coverImages;
  private String content;
  private String sourceUrl;
}
