package com.yy.hiyo.channel.base;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class x {

    @NotNull
    public static final x a = null;

    static {
        a = new x();
    }

    private x() {
    }

    @NotNull
    public final String a(@Nullable EnterParam r1) {
        if (r1 == null) goto L4;
        String r2 = r1.joinMemberFrom;
    L5:
        if (r2 != null) goto L8;
        return "0";
    L8:
        return r2;
    L4:
        r2 = null;
        goto L5
    }
}
