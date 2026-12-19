package com.yy.mobile.framework.revenuesdk.payservice;

import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m {

    @NotNull
    public static final m a = null;

    @NotNull
    private static final Set<String> b = null;
    private static volatile boolean c;

    static {
        a = new m();
        b = new LinkedHashSet();
    }

    private m() {
    }

    @JvmStatic
    public static final synchronized boolean a(@Nullable PurchaseInfo r5) {
        monitor-enter(m.class);
    L32:
        th = move-exception;
        throw th;
    L6:
        if (c == true) goto L9;
        monitor-exit(m.class);
        return false;
    L9:
        if (r5 == null) goto L11;
        String r6 = r5.data;     // Catch: Throwable -> L32
    L12:
        if (r6 != null) goto L15;
        r6 = "";
    L15:
        boolean r3 = true;
        if (r6.length() != 0) goto L18;
        boolean r1 = true;
    L19:
        if (r1 == false) goto L22;
        monitor-exit(m.class);
        return false;
    L22:
        String r7 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r6);     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r7, "gpOrderId");     // Catch: Throwable -> L32
        if (r7.length() == 0) goto L26;
        r3 = false;
    L26:
        if (r3 == false) goto L29;
        monitor-exit(m.class);
        return false;
    L29:
        boolean r2 = b.contains(r7);     // Catch: Throwable -> L32
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("OrderReportFilter", "filter: gpOrderId = " + r7 + ", result = " + r2);     // Catch: Throwable -> L32
        monitor-exit(m.class);
        return r2;
    L18:
        r1 = false;
        goto L19
    L11:
        r6 = null;
        goto L12
    }

    @JvmStatic
    public static final void b(boolean r2) {
        c = r2;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("OrderReportFilter", "initialization: enable = " + r2);
    }

    @JvmStatic
    public static final synchronized void c(@Nullable com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r3, @Nullable com.yy.mobile.framework.revenuesdk.payapi.callbackresult.h r4) {
        monitor-enter(m.class);
    L26:
        th = move-exception;
        throw th;
    L5:
        if (c == true) goto L8;
        monitor-exit(m.class);
        return;
    L8:
        if (r3 == null) goto L24;
        if (r4 == null) goto L24;
        if (r3.getResponseCode() != (-10)) goto L22;
        String r5 = r4.a();     // Catch: Throwable -> L26
        if (r5 != null) goto L16;
        r5 = "";
    L16:
        String r6 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r5);     // Catch: Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r6, "gpOrderId");     // Catch: Throwable -> L26
        if (r6.length() <= 0) goto L19;
        boolean r7 = true;
    L20:
        if (r7 == false) goto L22;
        b.add(r6);     // Catch: Throwable -> L26
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("OrderReportFilter", "onReportPurchase: gpOrderId = " + r6);     // Catch: Throwable -> L26
        goto L22
    L19:
        r7 = false;
    L22:
        monitor-exit(m.class);
        return;
    L24:
        monitor-exit(m.class);
    }
}
