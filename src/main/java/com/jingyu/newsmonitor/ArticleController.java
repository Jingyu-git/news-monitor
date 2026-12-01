package com.jingyu.newsmonitor;

import org.springframework.web.bind.annotation.*;
import java.util.List;

// @RestController:这个类处理 HTTP 请求,返回值自动转成 JSON
@RestController
// 这个类里所有接口的路径都以 /articles 开头
@RequestMapping("/articles")
public class ArticleController {

    // Controller 现在依赖的是 Service,不再直接接触 Repository。
    // 这样 Controller 只负责"HTTP",业务逻辑都交给 Service。
    private final ArticleService service;

    // 构造方法注入:Spring 自动把 ArticleService 传进来
    public ArticleController(ArticleService service) {
        this.service = service;
    }

    // 处理 GET /articles?q=climat
    @GetMapping
    // @RequestParam:从网址的查询参数 ?q=... 里取值,没传就是空字符串(匹配所有文章)
    public List<Article> search(@RequestParam(defaultValue = "") String q) {
        // 把查询交给 Service,Controller 自己不做任何业务处理
        return service.search(q);
    }
}
