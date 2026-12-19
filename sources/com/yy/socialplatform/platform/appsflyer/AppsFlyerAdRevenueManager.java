package com.yy.socialplatform.platform.appsflyer;

import android.app.Application;
import android.content.Context;
import com.appsflyer.adrevenue.AppsFlyerAdRevenue;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdRevenueWrapperType;
import com.appsflyer.adrevenue.adnetworks.admob.AppsFlyerAdMobWrapper;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class AppsFlyerAdRevenueManager {

    @NotNull
    public static final AppsFlyerAdRevenueManager a = null;

    @NotNull
    private static final j b = null;
    private static boolean c;

    @NotNull
    private static final List<Function1<AppsFlyerAdMobWrapper, Unit>> d = null;

    static {
        a = new AppsFlyerAdRevenueManager();
        b = k.b(AppsFlyerAdRevenueManager$adMod$2.INSTANCE);
        d = new ArrayList();
    }

    private AppsFlyerAdRevenueManager() {
    }

    public static /* synthetic */ void a() {
        e();
    }

    public static /* synthetic */ void b(Function1 r0) {
        d(r0);
    }

    private static final void d(Function1 r2) {
        Intrinsics.checkNotNullParameter(r2, "$callBackAsync");
        AppsFlyerAdMobWrapper r0 = a.f();
        Intrinsics.checkNotNullExpressionValue(r0, "adMod");
        r2.invoke(r0);
    }

    private static final void e() {
        a.g();
        Iterator r0 = r.U0(d).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Function1 r1 = (Function1) r0.next();
        AppsFlyerAdMobWrapper r2 = a.f();
        Intrinsics.checkNotNullExpressionValue(r2, "adMod");
        r1.invoke(r2);
        goto L4
    L6:
        d.clear();
    }

    private final AppsFlyerAdMobWrapper f() {
        return (AppsFlyerAdMobWrapper) b.getValue();
    }

    private final void g() {
        Context r0 = com.yy.base.g.b;
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Application");
        AppsFlyerAdRevenue.initialize(new AppsFlyerAdRevenue.Builder((Application) r0).addNetworks(new AppsFlyerAdRevenueWrapperType[]{AppsFlyerAdRevenueWrapperType.GOOGLE_ADMOB}).build());
    }

    public final void c(@NotNull final Function1<? super AppsFlyerAdMobWrapper, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callBackAsync");
        if (c == false) goto L5;
        u.q(new a(r2));
        return;
    L5:
        c = true;
        d.add(r2);
        u.q(new b());
    }
}
