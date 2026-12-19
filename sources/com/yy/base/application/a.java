package com.yy.base.application;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    void a(@NotNull Context r1, @NotNull Application r2);

    void onConfigurationChanged(@Nullable Configuration r1);

    void onCreate();

    void onTrimMemory(int r1);
}
