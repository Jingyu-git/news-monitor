package com.jingyu.newsmonitor;

import org.springframework.stereotype.Service;
// Transactional:事务注解。一组数据库操作要么全成功,要么全失败
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

// @Service:告诉 Spring 把这个类创建成一个 Bean,并标明它是"业务逻辑层"。
// 功能上和 @Component 一样,但名字更能表达这个类的角色。
@Service
public class ArticleService {

    // Service 通过 Repository 访问数据库,所以需要持有一个 Repository
    private final ArticleRepository repository;

    // 构造方法注入:Spring 创建 ArticleService 时,自动把 ArticleRepository 传进来
    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    // 按关键词搜索文章。
    // readOnly = true:告诉数据库这个事务只读不写,可以让数据库和 JPA 做一些优化,
    // 同时也避免在这个方法里不小心修改数据。
    @Transactional(readOnly = true)
    public List<Article> search(String keyword) {
        // 业务规则:关键词可能是 null,或者前后有多余空格。
        // 先清洗,再去查询,这样 Controller 不用关心这些细节。
        String cleaned = (keyword == null) ? "" : keyword.trim();
        // 把真正的查询交给 Repository
        return repository.findByTitleContainingIgnoreCase(cleaned);
    }

    // 保存一篇文章,但如果它的 URL 已经存在,就跳过(去重)。
    // 返回 true 表示真的保存了,false 表示因为重复而跳过。
    // 这就是一条"业务规则":同一个 URL 不重复保存。
    // 之后的 RSS 采集也会调用这个方法。
    @Transactional
    public boolean addIfAbsent(Article article) {
        // existsByUrl:数据库里已经有这个 URL 了吗
        if (repository.existsByUrl(article.getUrl())) {
            return false; // 已存在,什么都不做
        }
        // 不存在,才真正保存(相当于 INSERT)
        repository.save(article);
        return true;
    }
}