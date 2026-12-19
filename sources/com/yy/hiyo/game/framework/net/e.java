package com.yy.hiyo.game.framework.net;

import com.hiyo.grace.Grace;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    public static c a(int r0, Grace r1, boolean r2) {
        if (r0 != 0) goto L5;
        return new com.yy.hiyo.game.framework.net.direct.a(r1, r2);
    L5:
        if (r0 == 1) goto L10;
        return null;
    L10:
        return new com.yy.hiyo.game.framework.net.proxy.a();
    }
}
