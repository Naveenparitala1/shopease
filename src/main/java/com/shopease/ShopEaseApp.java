package com.shopease;

import com.shopease.ui.ConsoleMenu;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ShopEaseApp {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {
            ConsoleMenu menu = context.getBean(ConsoleMenu.class);
            menu.start();
        }
    }
}