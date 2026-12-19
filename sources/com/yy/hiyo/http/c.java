package com.yy.hiyo.http;

import com.yy.base.env.l;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final void a(long r3) {
        if (r3 == 170403) goto L5;
        return;
    L5:
        if (l.F() == true) goto L10;
        if (com.yy.base.utils.g.e() == true) goto L10;
        m.e("HGHttp", new RuntimeException("HGHttp, reportTokenFail"));
        return;
    L10:
        throw new RuntimeException("HGHttp, reportTokenFail");
    }
}
