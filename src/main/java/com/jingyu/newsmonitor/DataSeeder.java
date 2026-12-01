package com.jingyu.newsmonitor;

// CommandLineRunner:实现它的 Bean,会在应用启动完成后自动运行一次 run 方法
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.List;

// @Component:让 Spring 把它创建成 Bean,启动时才会被发现并执行
@Component
public class DataSeeder implements CommandLineRunner {

    // 现在通过 Service 保存数据,去重规则由 Service 负责
    private final ArticleService service;

    // 构造方法注入:Spring 自动传入 ArticleService
    public DataSeeder(ArticleService service) {
        this.service = service;
    }

    // 应用启动完成后,Spring 自动调用这个方法
    @Override
    public void run(String... args) {
        // 三篇虚构的示例文章。example.com 是专门保留给示例用的域名
        List<Article> samples = List.of(
                new Article("Climat : le débat reprend", "https://example.com/a1", "Exemple", LocalDate.of(2026, 11, 28)),
                new Article("Budget 2027 : les enjeux", "https://example.com/a2", "Exemple", LocalDate.of(2026, 11, 29)),
                new Article("Énergie et climat : nouvelles mesures", "https://example.com/a3", "Exemple", LocalDate.of(2026, 11, 30))
        );

        // 逐篇交给 Service。重复的 URL 会被 Service 自动跳过,
        // 所以每次重启应用都不会因为 UNIQUE 约束而报错
        for (Article a : samples) {
            service.addIfAbsent(a);
        }
    }
}