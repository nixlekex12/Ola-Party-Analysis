package com.yy.socialplatform.platform.google.ad;

import android.content.Context;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.yy.base.utils.d1;
import com.yy.socialplatform.platform.AppOpenAdExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class GoogleAdInitor {

    @NotNull
    public static final GoogleAdInitor a = null;

    @Nullable
    private static Boolean b;

    @NotNull
    private static final List<Function1<Boolean, Unit>> c = null;

    @Nullable
    private static w.g d;
    private static volatile boolean e;

    static {
        a = new GoogleAdInitor();
        c = new ArrayList();
    }

    private GoogleAdInitor() {
    }

    public static /* synthetic */ void a(Context r0) {
        h(r0);
    }

    public static /* synthetic */ void b() {
        j();
    }

    public static /* synthetic */ void c(long r0, InitializationStatus r2) {
        l(r0, r2);
    }

    public static /* synthetic */ void d(Context r0) {
        i(r0);
    }

    public static final /* synthetic */ List e() {
        return c;
    }

    private static final void h(Context r1) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        a.k(r1);
    }

    private static final void i(Context r1) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        a.k(r1);
    }

    private static final void j() {
        if (b != null) goto L6;
        b = Boolean.FALSE;
        a.m(false);
        return;
    }

    private final void k(Context r7) {
        final long r0 = System.currentTimeMillis();
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdInitor", "initSdkInternal", new Object[0]);
        MobileAds.initialize(r7, new f(r0));     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.yy.base.logger.m.e("FTAdvGoogle.GoogleAdInitor", th);
        b = Boolean.FALSE;
        m(false);
        w.g r1 = d;
        if (r1 == null) goto L12;
        r1.onError(th);
        return;
    }

    private static final void l(long r6, InitializationStatus r8) {
        Intrinsics.checkNotNullParameter(r8, "initializationStatus");
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdInitor", "initSdkInternal cost " + (System.currentTimeMillis() - r6) + " ms", new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L10;
        Map<String, AdapterStatus> r7 = r8.getAdapterStatusMap();
        Intrinsics.checkNotNullExpressionValue(r7, "initializationStatus.adapterStatusMap");
        Iterator<String> r9 = r7.keySet().iterator();
    L6:
        if (r9.hasNext() == false) goto L10;
        String r2 = r9.next();
        AdapterStatus r3 = r7.get(r2);
        if (r3 == null) goto L6;
        d0 r4 = d0.a;
        String r5 = String.format("Adapter name: %s, Description: %s, Latency: %d", Arrays.copyOf(new Object[]{r2, r3.getDescription(), Integer.valueOf(r3.getLatency())}, 3));
        Intrinsics.checkNotNullExpressionValue(r5, "format(format, *args)");
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdInitor", r5, new Object[0]);
    L10:
        b = Boolean.TRUE;
        a.m(true);
    }

    private final void m(final boolean r2) {
        com.yy.weight.extensions.k.w(this, new GoogleAdInitor$notifyListeners$1(r2));
    }

    public final void f(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "next");
        Boolean r0 = b;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r2.invoke(r0);
        return;
    L5:
        c.add(r2);
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        g(r3);
    }

    public final void g(@NotNull final Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        if (e == false) goto L5;
        return;
    L5:
        e = true;
        if (d1.g("gp_ad_init_main_thread", false) == false) goto L8;
        com.yy.base.taskexecutor.u.U(new c(r8));
    L9:
        com.yy.base.taskexecutor.u.X(new e(), 15000);
        return;
    L8:
        AppOpenAdExecutor.b(AppOpenAdExecutor.a, 0, new d(r8), 1, null);
        goto L9
    }

    public final void n(@Nullable w.g r1) {
        d = r1;
    }
}
