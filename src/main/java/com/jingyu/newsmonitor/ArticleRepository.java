package com.jingyu.newsmonitor;

// JpaRepository:Spring Data JPA 提供的接口,自带增删改查方法
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// 这是一个"接口"(interface),不是类,而且我们不用写它的实现:
// Spring 启动时会自动生成一个实现类,并把它放进容器里供其他类使用。
//
// JpaRepository<Article, Long> 的两个类型参数:
//   Article = 这个 Repository 管理哪种实体(对应 articles 表)
//   Long    = 这个实体的主键是什么类型(Article 里的 id 是 Long)
//
// 继承后,不用写任何代码就已经有了这些方法:
//   save(article)  保存(新增或更新)
//   findAll()      查询全部
//   findById(id)   按主键查询
//   deleteById(id) 按主键删除
public interface ArticleRepository extends JpaRepository<Article, Long> {

    // 派生查询(derived query):Spring 会根据"方法名"自动生成 SQL。
    // 方法名拆开读:
    //   findBy         → 查询(SELECT)
    //   Title          → 按 Article 的 title 字段
    //   Containing     → 包含(SQL 里的 LIKE '%xxx%')
    //   IgnoreCase     → 忽略大小写
    // 大致生成的 SQL:
    //   SELECT * FROM articles WHERE LOWER(title) LIKE LOWER('%q%')
    // 参数 q 就是要搜索的关键词,返回匹配的文章列表。
    List<Article> findByTitleContainingIgnoreCase(String q);

    // 判断某个 URL 是否已经存在,返回 true 或 false。
    // 方法名拆开读:
    //   existsBy → 判断是否存在
    //   Url      → 按 Article 的 url 字段
    // 之后做采集去重时会用到:先问一句"这个链接存过吗",存过就跳过。
    boolean existsByUrl(String url);
}