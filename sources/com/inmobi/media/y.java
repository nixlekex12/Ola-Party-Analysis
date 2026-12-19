package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public interface y {
    @WorkerThread
    int a(@NotNull ub r1);

    @WorkerThread
    void a(int r1, @NotNull ub r2);

    @WorkerThread
    void a(int r1, @NotNull ub r2, @Nullable Context r3);

    @WorkerThread
    void a(@NotNull ub r1, @Nullable Context r2);

    @WorkerThread
    void a(@NotNull String r1);

    @WorkerThread
    long b();

    @WorkerThread
    boolean b(@NotNull ub r1);

    @WorkerThread
    @NotNull
    JSONArray c();

    @WorkerThread
    @Nullable
    String e();

    @WorkerThread
    void f();

    @WorkerThread
    long g();
}
