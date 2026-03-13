package com.xcx.article.vo;

import com.xcx.common.vo.MyPage;
import lombok.Data;

@Data
public class ArticleQuery extends MyPage {
    private String title;
    private Integer categoryId;
}
