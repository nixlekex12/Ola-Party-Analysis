package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class gb {

    @NotNull
    public final t6 a;

    public gb(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "sharePrefFile");
        this.a = t6.b.a(r2, r3);
    }

    @WorkerThread
    @Nullable
    public final String a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        return this.a.a(r3, null);
    }

    @WorkerThread
    public final void a() {
        SharedPreferences.Editor r0 = this.a.a.edit();
        r0.clear();
        r0.apply();
    }

    public final void a(long r3) {
        this.a.b("last_ts", r3);
    }

    public final void a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.a.b(r2, r3);
    }

    public final void a(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.a.b(r2, r3);
    }

    @WorkerThread
    public final long b() {
        return this.a.a("last_ts", 0);
    }

    public final void b(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "value");
        this.a.b(r3, r4);
        a(System.currentTimeMillis() / ((long) 1000));
    }

    @WorkerThread
    public final boolean b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.a(r2);
    }

    @WorkerThread
    public final boolean c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.b(r2);
    }
}
