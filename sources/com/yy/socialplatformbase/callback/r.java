package com.yy.socialplatformbase.callback;

import android.app.Activity;
import android.app.Application;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface r {

    public interface a {
        void a(int r1);

        void b(int r1, @Nullable Map<String, String> r2);

        void c(int r1, @Nullable Map<String, ? extends Object> r2);
    }

    void a(@NotNull Activity r1);

    void b(int r1, @NotNull String r2, @Nullable Map<String, ? extends Object> r3);

    void c(@NotNull String r1, @NotNull String r2, double r3, @NotNull String r5);

    void d(@NotNull Application r1, @Nullable String r2, @Nullable String r3, @Nullable a r4);

    void e(@Nullable String r1);
}
