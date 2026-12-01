// 这个类所在的包(文件夹)。必须和文件的实际位置对得上
package com.jingyu.newsmonitor;

// 引入 JPA 的所有注解(@Entity、@Id、@Column 等),它们来自 jakarta.persistence
import jakarta.persistence.*;
// 引入"日期"类型,只有年月日,没有时分秒
import java.time.LocalDate;

// 告诉 JPA:这个类是一个"实体",对应数据库里的一张表
@Entity
// 指定表名叫 articles(不写的话默认用类名)
@Table(name = "articles")
public class Article {

    // 这个字段是主键(primary key),每篇文章的唯一编号
    @Id
    // 主键的值由数据库自动递增生成(1, 2, 3 ...),插入时不用自己设置
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 标题:不能为空(NOT NULL),最长 1000 个字符
    @Column(nullable = false, length = 1000)
    private String title;

    // 链接:不能为空,而且不能重复(UNIQUE)。去重就靠这一条约束
    @Column(nullable = false, unique = true, length = 2000)
    private String url;

    // 来源(如 Le Monde)。没有注解,Spring 按默认规则建成普通的列
    private String source;

    // 发布日期。数据库里的列名会自动变成 published_date
    private LocalDate publishedDate;

    // 无参构造方法。JPA 从数据库读出一行、还原成对象时需要它
    // 用 protected,表示不让外部代码随便调用
    protected Article() {
    }

    // 有参构造方法。我们自己创建一篇新文章时用这个
    // id 没有出现在参数里,因为它由数据库自动生成
    public Article(String title, String url, String source, LocalDate publishedDate) {
        this.title = title;
        this.url = url;
        this.source = source;
        this.publishedDate = publishedDate;
    }

    // 下面是 getter 方法:读取字段的值
    // Spring 把对象转成 JSON 返回给网页时,要靠它们读数据
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getUrl() { return url; }
    public String getSource() { return source; }
    public LocalDate getPublishedDate() { return publishedDate; }
}
