package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements p {

    @Nullable
    private Context a;
    private long b;

    @Nullable
    private q c;

    public a() {
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void c() {
        p.a.c(this);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void e(boolean r1) {
        p.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void f() {
        p.a.a(this);
    }

    @Nullable
    public final Context g() {
        return this.a;
    }

    public void h(long r2, @NotNull Context r4, @Nullable q r5) {
        Intrinsics.checkNotNullParameter(r4, "ctx");
        this.b = r2;
        this.a = r4;
        this.c = r5;
    }
}
