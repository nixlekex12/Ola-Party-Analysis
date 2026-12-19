package com.yy.hiyo.record.common.mtv.musiclib.data;

import net.ihago.ktv.api.search.ErrCode;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public static <T> void a(a.InterfaceC2258a<T> r0, int r1, String r2) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.onError(r1, r2);
    }

    public static <T> void b(a.InterfaceC2258a<T> r0, T r1) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.onSuccess(r1);
    }

    public static boolean c(long r0) {
        return !d(r0);
    }

    public static boolean d(long r3) {
        if (r3 != ErrCode.kErrCodeSuccess.getValue()) goto L5;
        return true;
    L5:
        return false;
    }
}
