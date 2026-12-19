package com.yy.appbase.push;

import android.app.PendingIntent;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class u {

    @Nullable
    private PendingIntent a;

    @Nullable
    private PendingIntent b;

    @Nullable
    private PendingIntent c;

    public u() {
    }

    @Nullable
    public final PendingIntent a() {
        return this.b;
    }

    @Nullable
    public final PendingIntent b() {
        return this.a;
    }

    public final void c(@Nullable PendingIntent r1) {
        this.c = r1;
    }

    public final void d(@Nullable PendingIntent r1) {
        this.b = r1;
    }

    public final void e(@Nullable PendingIntent r1) {
        this.a = r1;
    }
}
