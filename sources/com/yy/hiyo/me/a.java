package com.yy.hiyo.me;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.i1;
import com.yy.base.utils.w;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;
    private static volatile long b;

    @Nullable
    private static volatile w c;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public static final w a() {
        if (com.yy.appbase.account.b.n() == b) goto L5;
        a r0 = a;
        monitor-enter(r0);
        b = com.yy.appbase.account.b.n();     // Catch: Throwable -> L23
        c = i1.b.a("ME_RED_" + b);     // Catch: Throwable -> L23
        Unit r1 = Unit.a;     // Catch: Throwable -> L23
    L12:
        monitor-exit(r0);
    L21:
        w r2 = c;
        Intrinsics.e(r2);
        return r2;
    L23:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L21;
        r0 = a;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (c != null) goto L11;
        c = i1.b.a("ME_RED_" + b);     // Catch: Throwable -> L14
    L11:
        Unit r3 = Unit.a;     // Catch: Throwable -> L14
        goto L12
    }

    private final String d(String r3) {
        return "mr_" + r3;
    }

    public final boolean b() {
        Map<String, ?> r0 = a().getAll();
        Intrinsics.checkNotNullExpressionValue(r0, "settingFlag.all");
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> r2 = r0.entrySet().iterator();
    L3:
        boolean r3 = true;
        if (r2.hasNext() == false) goto L16;
        Map.Entry<String, ?> r4 = r2.next();
        String r5 = r4.getKey();
        Intrinsics.checkNotNullExpressionValue(r5, "it.key");
        if (h.P(r5, "mr_", false, 2, null) == true) goto L8;
    L12:
        r3 = false;
    L13:
        if (r3 == false) goto L3;
        r1.put(r4.getKey(), r4.getValue());
        goto L3
    L8:
        if ((r4.getValue() instanceof Boolean) == false) goto L12;
        if (Intrinsics.c(r4.getValue(), Boolean.TRUE) == false) goto L12;
    L16:
        return !r1.isEmpty();
    }

    public final boolean c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "id");
        return a().getBoolean(d(r3), false);
    }

    public final int e() {
        if (b() == false) goto L5;
        return 0;
    L5:
        return -1;
    }

    public final void f(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        m.l("DrawerRedPointManager", "setRedPoint id: " + r4 + ", show: " + r5, new Object[0]);
        if (r5 == false) goto L5;
        a().putBoolean(d(r4), true);
    L6:
        ((com.yy.hiyo.me.base.a) ServiceManagerProxy.getService(com.yy.hiyo.me.base.a.class)).k().getTabStatus().getRedDotData().setRedDotCount(e());
        return;
    L5:
        a().remove(d(r4));
        goto L6
    }
}
