package com.yy.hiyo.videorecord.video.preload;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    public final boolean a(int r4, int r5) {
        if (r4 == (-1)) goto L13;
        if (r5 == (-1)) goto L13;
        if (r5 != 100) goto L9;
        return true;
    L9:
        if (r5 <= r4) goto L13;
        if ((r5 - r4) <= 10) goto L13;
        return true;
    L13:
        return false;
    }
}
