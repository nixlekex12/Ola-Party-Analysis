package com.yy.hiyo.ktvtool.videoktv;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private int a;

    public a(int r1) {
        this.a = r1;
    }

    public final int a() {
        return this.a;
    }

    public final boolean b() {
        if (this.a == Integer.MIN_VALUE) goto L5;
        return true;
    L5:
        return false;
    }

    public final void c(int r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "location y: " + this.a + ", isValid " + b();
    }
}
