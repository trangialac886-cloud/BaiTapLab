package com.lab.lifecycle;
import com.lab.lifecycle.config.AppConfig;
import com.lab.lifecycle.singleton.ServiceA;
import com.lab.lifecycle.managed.ManagedBean;
import com.lab.lifecycle.prototype.RequestProcessor;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Before context ---");
        var ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println("--- After context ---\n");

        // Phần 1: Xem thứ tự dựa trên đồ thị phụ thuộc
        ctx.getBean(ServiceA.class).doWork();

        // Phần 2: Xem vòng đời @PostConstruct & @PreDestroy
        System.out.println("\n=== Vong doi Bean ===");
        var bean = ctx.getBean(ManagedBean.class);
        bean.doWork();

        // Phần 3: So sánh Singleton và Prototype
        System.out.println("\n=== Singleton ===");
        var a1 = ctx.getBean(ServiceA.class);
        var a2 = ctx.getBean(ServiceA.class);
        System.out.println("a1 == a2 ? " + (a1 == a2));

        System.out.println("\n=== Prototype ===");
        var p1 = ctx.getBean(RequestProcessor.class);
        var p2 = ctx.getBean(RequestProcessor.class);
        var p3 = ctx.getBean(RequestProcessor.class);
        p1.process("Request A");
        p2.process("Request B");
        p3.process("Request C");
        System.out.println("p1 == p2 ? " + (p1 == p2));
        System.out.println("p1 == p3 ? " + (p1 == p3));

        System.out.println("\n--- Dong context (ctx.close()) ---");
        ctx.close();
    }
}