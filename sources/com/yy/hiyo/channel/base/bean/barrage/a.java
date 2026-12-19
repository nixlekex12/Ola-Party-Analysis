package com.yy.hiyo.channel.base.bean.barrage;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class a implements Comparable<a> {
    private final int a;
    private long b;
    private long c;

    public a(int r1) {
        this.a = r1;
    }

    public int a(@NotNull a r5) {
        Intrinsics.checkNotNullParameter(r5, "other");
        return (int) (r5.c - this.c);
    }

    public final int b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a r1) {
        return a(r1);
    }

    public final void d(long r1) {
        this.c = r1;
    }

    public final void e(long r1) {
        this.b = r1;
    }
}
