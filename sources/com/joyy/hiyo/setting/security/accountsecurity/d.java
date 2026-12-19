package com.joyy.hiyo.setting.security.accountsecurity;

import com.yy.base.utils.z0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final /* synthetic */ String a(String r0) {
        return d(r0);
    }

    private static final String b(String r1, String r2, String r3, long r4) {
        return com.yy.base.utils.k.b(r1 + ':' + r3 + ':' + r4, z0.g(r2));
    }

    static /* synthetic */ String c(String r0, String r1, String r2, long r3, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r2 = "ikxd";
    L6:
        if ((r5 & 8) == 0) goto L9;
        r3 = com.yy.appbase.account.b.n();
    L9:
        return b(r0, r1, r2, r3);
    }

    private static final String d(String r2) {
        String r3 = z0.g(r2);
        String r4 = com.yy.base.utils.k.b(String.valueOf(System.currentTimeMillis()), r3);
        Intrinsics.checkNotNullExpressionValue(r4, "encrypt(\"${System.curren…illis()}\", sessionSecret)");
        return r4;
    }

    private static final String e(String r1, String r2, String r3, long r4) {
        return com.yy.base.utils.k.b(r1 + ':' + r3 + ':' + r4, z0.g(r2));
    }

    static /* synthetic */ String f(String r0, String r1, String r2, long r3, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r2 = "ikxd";
    L6:
        if ((r5 & 8) == 0) goto L9;
        r3 = com.yy.appbase.account.b.n();
    L9:
        return e(r0, r1, r2, r3);
    }
}
