package com.yy.appbase.push;

import android.widget.RemoteViews;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    @Nullable
    private RemoteViews a;

    @Nullable
    private RemoteViews b;

    @Nullable
    private RemoteViews c;

    public e0() {
    }

    @Nullable
    public final RemoteViews a() {
        return this.b;
    }

    @Nullable
    public final RemoteViews b() {
        return this.a;
    }

    @Nullable
    public final RemoteViews c() {
        return this.c;
    }

    public final void d(@Nullable RemoteViews r1) {
        this.b = r1;
    }

    public final void e(@Nullable RemoteViews r1) {
        this.a = r1;
    }

    public final void f(@Nullable RemoteViews r1) {
        this.c = r1;
    }
}
