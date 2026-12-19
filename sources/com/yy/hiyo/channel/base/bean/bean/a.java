package com.yy.hiyo.channel.base.bean.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    private int a;
    private final int b;
    private final int c;
    private final int d;

    @NotNull
    private final String e;

    public a(int r2, int r3, int r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.COLOR);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof a) == true) goto L5;
        return false;
    L5:
        a r5 = (a) r4;
        if (r5.a == this.a) goto L8;
        return false;
    L8:
        if (r5.b == this.b) goto L10;
        return false;
    L10:
        if (r5.c == this.c) goto L12;
        return false;
    L12:
        if (r5.d == this.d) goto L14;
        return false;
    L14:
        if (Intrinsics.c(r5.e, this.e) == false) goto L21;
        return true;
    L21:
        return false;
    }

    public int hashCode() {
        return (((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "CountDownItem(cur=" + this.a + ", total=" + this.b + ", stepSeconds=" + this.c + ", stepCnt=" + this.d + ", color=" + this.e + ')';
    }
}
