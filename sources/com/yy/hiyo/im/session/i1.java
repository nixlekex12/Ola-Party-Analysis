package com.yy.hiyo.im.session;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 {
    public static final boolean a(@NotNull ChatSession<?> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "session");
        return b(r2, r3, System.currentTimeMillis());
    }

    private static final boolean b(ChatSession<?> r4, boolean r5, long r6) {
        int r0 = r4.g();
        if (r0 == 3) goto L9;
        if (r0 == 0) goto L6;
    L7:
        return false;
    L6:
        if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).pf(r4.getUid()) == false) goto L7;
    L9:
        if ((!r5 ? 1 : 0) != r4.M()) goto L12;
        return false;
    L12:
        if (r5 == false) goto L14;
    L16:
        if (r5 == true) goto L18;
    L20:
        r4.e0(!r5);
        r4.l0(r6);
        r4.k0(!r5 ? 1 : 0);
        return true;
    L18:
        if (r4.v() == 1) goto L20;
        return false;
    L14:
        if (r4.v() <= 1) goto L16;
        return false;
    }

    public static final boolean c(@NotNull List<?> r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "sessions");
        if (r8.isEmpty() == false) goto L6;
        return false;
    L6:
        if ((r.h0(r8) instanceof ChatSession) == true) goto L8;
        return false;
    L8:
        Iterator<?> r10 = r8.iterator();
        boolean r0 = false;
        int r2 = 0;
    L10:
        if (r10.hasNext() == false) goto L18;
        if (b((ChatSession) r10.next(), r9, System.currentTimeMillis() + ((long) r2)) == true) goto L16;
        if (r0 == true) goto L16;
        r0 = false;
    L17:
        r2 = r2 - 1;
    L16:
        r0 = true;
        goto L17
    L18:
        return r0;
    }
}
