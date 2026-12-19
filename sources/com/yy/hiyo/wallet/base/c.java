package com.yy.hiyo.wallet.base;

import com.yy.base.utils.p1;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class c {
    @Nullable
    @Deprecated
    public static com.yy.hiyo.wallet.base.action.b a(e r1, List r2, String r3, com.yy.hiyo.wallet.base.action.c r4) {
        Iterator r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        com.yy.hiyo.wallet.base.action.b r6 = (com.yy.hiyo.wallet.base.action.b) r5.next();
        if (p1.k(r3, r6.a) == false) goto L4;
        if (com.yy.hiyo.wallet.base.action.c.i(r4, r6.c) == false) goto L4;
        return r6;
    L10:
        return null;
    }

    @Nullable
    public static com.yy.hiyo.wallet.base.action.b b(e r1, List r2, String r3, com.yy.hiyo.wallet.base.action.c r4, int r5) {
        Iterator r6 = r2.iterator();
    L4:
        if (r6.hasNext() == false) goto L12;
        com.yy.hiyo.wallet.base.action.b r7 = (com.yy.hiyo.wallet.base.action.b) r6.next();
        if (p1.k(r3, r7.a) == false) goto L4;
        if (com.yy.hiyo.wallet.base.action.c.i(r4, r7.c) == false) goto L4;
        if (r5 != r7.b) goto L4;
        return r7;
    L12:
        return null;
    }
}
