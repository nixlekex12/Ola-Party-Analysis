package com.yy.hiyo.bbs.base.service;

import com.yy.appbase.data.BbsTagEditCacheDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @Nullable
    public final BbsTagEditCacheDBBean a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "tid");
        o r0 = (o) ServiceManagerProxy.c().U(o.class);
        if (r0 == null) goto L9;
        com.yy.appbase.data.j r1 = r0.Pk(BbsTagEditCacheDBBean.class);
        if (r1 == null) goto L9;
        ArrayList r5 = r1.J(r.g(new String[]{r4}));
        if (r5 == null) goto L9;
        Object r6 = r.j0(r5);
    L11:
        return (BbsTagEditCacheDBBean) r6;
    L9:
        r6 = null;
        goto L11
    }

    public final void b(@NotNull BbsTagEditCacheDBBean r3) {
        Intrinsics.checkNotNullParameter(r3, "dbBean");
        o r0 = (o) ServiceManagerProxy.c().U(o.class);
        if (r0 == null) goto L8;
        com.yy.appbase.data.j r1 = r0.Pk(BbsTagEditCacheDBBean.class);
        if (r1 == null) goto L9;
        r1.U(r3, true);
        return;
    L9:
        return;
    }
}
