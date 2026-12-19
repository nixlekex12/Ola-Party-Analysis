package com.yy.hiyo.appopenad;

import android.app.Activity;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class WaitSplashAppOpenAd implements t {

    @NotNull
    private final Activity a;
    private final long b;

    @NotNull
    private final j c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ View a;

        public a(View r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l.E = false;
            this.a.invalidate();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ WaitSplashAppOpenAd a;

        public b(WaitSplashAppOpenAd r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().t(com.yy.appbase.notify.a.c1, this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ WaitSplashAppOpenAd a;

        public c(WaitSplashAppOpenAd r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("WaitSplashAppOpenAd", "waitAppOpenAd() timeOut, finishWait", new Object[0]);
            m.l("WaitSplashAppOpenAd", "waitAppOpenAd() timeOut, appOpenAdShowing, showAd", new Object[0]);
            WaitSplashAppOpenAd r3 = this.a;
            WaitSplashAppOpenAd.d(r3, WaitSplashAppOpenAd.b(r3), l.F, 0, 4, null);
        }
    }

    public WaitSplashAppOpenAd(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        this.a = r3;
        if (g.f == false) goto L5;
        long r0 = 20000;
    L6:
        this.b = r0;
        this.c = k.b(new WaitSplashAppOpenAd$rootView$2(this));
        z.i().p(com.yy.appbase.notify.a.c1, this);
        return;
    L5:
        r0 = 5000;
        goto L6
    }

    public static final /* synthetic */ Activity a(WaitSplashAppOpenAd r0) {
        return r0.a;
    }

    public static final /* synthetic */ View b(WaitSplashAppOpenAd r0) {
        return r0.e();
    }

    private final void c(View r4, boolean r5, int r6) {
        m.l("WaitSplashAppOpenAd", "finishWait() isWaitAd " + l.E + ", " + r5, new Object[0]);
        if (r5 == false) goto L5;
        u.X(new a(r4), 2000);
        return;
    L5:
        l.E = false;
        r4.invalidate();
    }

    static /* synthetic */ void d(WaitSplashAppOpenAd r0, View r1, boolean r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        r0.c(r1, r2, r3);
    }

    private final View e() {
        return (View) this.c.getValue();
    }

    public final void f() {
        int r0 = d1.l("app_open_ad_wait_time", 0);
        m.l("WaitSplashAppOpenAd", "waitAppOpenAd() timeOut = %s ms, maxTimeOut %s, waitAd %s", new Object[]{Integer.valueOf(r0), Long.valueOf(this.b), Boolean.valueOf(l.E)});
        if (r0 > 0) goto L5;
    L7:
        l.E = false;
        d(this, e(), false, 0, 4, null);
        return;
    L5:
        if (l.E == false) goto L7;
        u.X(new c(this), Math.min(r0, this.b));
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.NOTIFICATION);
        if (r6.a != com.yy.appbase.notify.a.c1) goto L24;
        int r0 = 0;
        m.l("WaitSplashAppOpenAd", "notify() APP_OPEN_AD_SHOWED", new Object[0]);
        Object r7 = r6.b;
        Integer r2 = null;
        if ((r7 instanceof Map) == false) goto L7;
        Map r8 = (Map) r7;
    L8:
        if (r8 != null) goto L10;
        r8 = j0.h();
    L10:
        View r1 = e();
        Object r3 = r8.get("isSuccess");
        if ((r3 instanceof Boolean) == false) goto L13;
        Boolean r4 = (Boolean) r3;
    L14:
        if (r4 == null) goto L16;
        boolean r5 = r4.booleanValue();
    L17:
        Object r9 = r8.get("platformId");
        if ((r9 instanceof Integer) == false) goto L20;
        r2 = (Integer) r9;
    L20:
        if (r2 == null) goto L22;
        r0 = r2.intValue();
    L22:
        c(r1, r5, r0);
        u.X(new b(this), 0);
        return;
    L16:
        r5 = false;
        goto L17
    L13:
        r4 = null;
        goto L14
    L7:
        r8 = null;
        goto L8
    }
}
