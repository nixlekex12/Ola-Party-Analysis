package com.yy.base.taskexecutor.monitor;

import java.util.concurrent.ThreadPoolExecutor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    void a(@NotNull String r1, @NotNull Runnable r2, @NotNull ThreadPoolExecutor r3, long r4);

    void b(@NotNull String r1, @NotNull Throwable r2);

    void c(@NotNull ThreadPoolExecutor r1, @NotNull String r2);
}
