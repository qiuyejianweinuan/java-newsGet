package com.yxy.newsget.task;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class TaskStartupRunner {
    private final newsGetTask newsGetTask;

    public TaskStartupRunner(newsGetTask newsGetTask) {
        this.newsGetTask = newsGetTask;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void runTaskOnStartup() throws IOException {
        newsGetTask.executeTask();  // 启动时立即 执行一次
    }
}
