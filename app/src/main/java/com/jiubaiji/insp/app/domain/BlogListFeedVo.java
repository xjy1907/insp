package com.jiubaiji.insp.app.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
@Data
@Accessors(chain = true)
public class BlogListFeedVo {
    private List<BlogListVo> list;

}
