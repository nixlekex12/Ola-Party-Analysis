package com.yy.hiyo.bbs.bussiness.tag.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class s {
    private int a;

    public s() {
        this(0, 1, null);
    }

    public s(int r1) {
        this.a = r1;
    }

    public /* synthetic */ s(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    public final int a() {
        return this.a;
    }

    public final void b(int r1) {
        this.a = r1;
    }
}
