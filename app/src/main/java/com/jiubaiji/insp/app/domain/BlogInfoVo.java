package com.jiubaiji.insp.app.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
@Data
@Accessors(chain = true)
public class BlogInfoVo {

    private List<String> coverImages;
    private String content;
    private String sourceUrl;

}
