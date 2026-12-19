package com.yy.hiyo.channel.cbase.guide.queue;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    private final String a;
    private final int b;
    private final long c;
    private final long d;
    private long e;

    public d(@NotNull String r2, int r3, long r4, long r6) {
        Intrinsics.checkNotNullParameter(r2, "taskId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        if (r4 <= 0) goto L6;
        this.e = System.currentTimeMillis() + r4;
        return;
    }

    public /* synthetic */ d(String r11, int r12, long r13, long r15, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 4) == 0) goto L5;
        long r6 = 0;
    L7:
        if ((r17 & 8) == 0) goto L9;
        long r8 = 0;
    L10:
        this(r11, r12, r6, r8);
        return;
    L9:
        r8 = r15;
        goto L10
    L5:
        r6 = r13;
        goto L7
    }

    public final long a() {
        return this.e;
    }

    public final long b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final d e(long r11) {
        return new d(this.a, this.b, r11, 0, 8, null);
    }

    @NotNull
    public String toString() {
        return "MutualTaskParam(taskId='" + this.a + "', priority=" + this.b + ", delay=" + this.c + ')';
    }
}
