package com.yy.hiyo.ktvtool.service;

import net.ihago.ktv.api.biz.CommonRetInfo;
import net.ihago.ktv.api.search.ErrCode;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static <T> void a(com.yy.hiyo.ktvtool.base.callback.d<T> r0, int r1, String r2) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.onError(r1, r2);
    }

    public static <T> void b(com.yy.hiyo.ktvtool.base.callback.d<T> r0, T r1) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.onSuccess(r1);
    }

    public static boolean c(CommonRetInfo r0) {
        return !d(r0);
    }

    public static boolean d(CommonRetInfo r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.err_code.intValue() != 0) goto L6;
        return true;
    }

    public static boolean e(long r0) {
        return !f(r0);
    }

    public static boolean f(long r3) {
        if (r3 != ErrCode.kErrCodeSuccess.getValue()) goto L5;
        return true;
    L5:
        return false;
    }
}
