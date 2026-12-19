package com.yy.hiyo.bbs.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 {

    @NotNull
    public static final x0 a = null;

    static {
        a = new x0();
    }

    private x0() {
    }

    public final boolean a(long r2, long r4) {
        if ((r2 & r4) <= 0) goto L5;
        return true;
    L5:
        return false;
    }
}
