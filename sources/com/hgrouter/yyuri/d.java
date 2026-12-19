package com.hgrouter.yyuri;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.hgrouter.generated.m1;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final com.hgrouter.navigate.utils.a<com.hgrouter.yyuri.handler.a> b = null;

    @NotNull
    private static final List<c> c = null;
    private static volatile boolean d;
    private static boolean e;

    @NotNull
    private static final List<String> f = null;

    @NotNull
    private static final List<String> g = null;

    @Nullable
    private static b h;

    @NotNull
    private static List<a> i;

    static {
        a = new d();
        b = new com.hgrouter.navigate.utils.a();
        c = new ArrayList();
        f = new ArrayList();
        g = new ArrayList();
        i = new ArrayList();
    }

    private d() {
    }

    @JvmStatic
    public static final void a(@NotNull Intent r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        b r0 = h;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L9:
        if (r1 == false) goto L13;
        com.yy.base.a.l("UriHandlerService", "handleIntent: intent intercepted", new Object[0]);
        return;
    L13:
        if (r3.getData() != null) goto L16;
        com.yy.base.a.c("UriHandlerService", "handleIntent: intent data is null", new Object[0]);
        return;
    L16:
        b(r3.getData());
        return;
    L5:
        if (r0.a(r3) != true) goto L7;
        goto L7
    }

    @JvmStatic
    public static final void b(@Nullable Uri r1) {
        c(r1, null);
    }

    @JvmStatic
    public static final void c(@Nullable Uri r11, @Nullable Object r12) {
        if (r11 != null) goto L6;
        com.yy.base.a.c("UriHandlerService", "handleUri: uri is null", new Object[0]);
        return;
    L6:
        String r2 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "uri.toString()");
        com.yy.base.a.l("UriHandlerService", "handleUri uri: " + r2, new Object[0]);
        if (TextUtils.isEmpty(r2) == true) goto L50;
        List<String> r3 = g;
        if (r.Y(r3, r11.getScheme()) == true) goto L14;
        if (r.Y(f, r11.getScheme()) == true) goto L14;
        return;
    L14:
        if (d == true) goto L16;
        d = true;
        m1.f();
    L16:
        c r4 = new c(r11, r12);
        if (r.Y(r3, r11.getScheme()) == false) goto L19;
        String r13 = e.a.b("", r4.a(), r4.b());
    L20:
        com.hgrouter.navigate.utils.a<com.hgrouter.yyuri.handler.a> r5 = b;
        com.hgrouter.yyuri.handler.a r6 = r5.a(r13);
        if (r6 != null) goto L41;
        Collection<com.hgrouter.yyuri.handler.a> r7 = r5.b().values();
        Intrinsics.checkNotNullExpressionValue(r7, "handlerMap.data.values");
        Iterator<T> r8 = r7.iterator();
    L24:
        if (r8.hasNext() == false) goto L38;
        com.hgrouter.yyuri.handler.a r9 = (com.hgrouter.yyuri.handler.a) r8.next();
        if ((r9 instanceof com.hgrouter.yyuri.handler.b) == false) goto L24;
        com.hgrouter.yyuri.handler.b r10 = (com.hgrouter.yyuri.handler.b) r9;
        if (r10.d(r13) == false) goto L24;
        com.yy.base.a.l("UriHandlerService", "handleIntent: match regex: " + r10.c() + ", key: " + r13, new Object[0]);
        if (r9.b() == false) goto L34;
        if (e == true) goto L34;
        c.add(r4);
        com.yy.base.a.q("UriHandlerService", "handleIntent: no login, defer uri " + r4, new Object[0]);
    L34:
        com.hgrouter.yyuri.handler.a.C0481a.a(r9, r4, false, r12, 2, null);
        Iterator<T> r14 = i.iterator();
    L36:
        if (r14.hasNext() == false) goto L24;
        ((a) r14.next()).a(r4, false);
        goto L36
    L38:
        com.yy.base.a.c("UriHandlerService", "handleIntent: no handler for " + r13, new Object[0]);
        return;
    L41:
        if (r6.b() == true) goto L43;
    L46:
        r6.a(r4, false, r12);
        Iterator<T> r15 = i.iterator();
    L48:
        if (r15.hasNext() == false) goto L64;
        ((a) r15.next()).a(r4, false);
        goto L48
    L64:
        return;
    L43:
        if (e == true) goto L46;
        c.add(r4);
        com.yy.base.a.q("UriHandlerService", "handleIntent: no login, defer uri " + r4, new Object[0]);
        return;
    L19:
        r13 = e.a.b(r4.c(), r4.a(), r4.b());
        goto L20
    }
}
