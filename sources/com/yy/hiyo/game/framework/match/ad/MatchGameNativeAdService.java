package com.yy.hiyo.game.framework.match.ad;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.h;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MatchGameNativeAdService {
    private final boolean a;
    private final long b;

    @Nullable
    private com.yy.hiyo.game.framework.match.ad.a c;

    @Nullable
    private ViewGroup d;

    @Nullable
    private Function0<Unit> e;

    @SourceDebugExtension
    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ MatchGameNativeAdService b;

        public a(View r1, MatchGameNativeAdService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "view");
            this.a.removeOnAttachStateChangeListener(this);
            ViewGroup r5 = MatchGameNativeAdService.b(this.b);
            if (r5 == null) goto L5;
            k.E(r5);
        L5:
            u.X(new b(this.b), 0);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ MatchGameNativeAdService a;

        public b(MatchGameNativeAdService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.game.framework.match.ad.a r0 = MatchGameNativeAdService.a(this.a);
            if (r0 == null) goto L5;
            m.l("MatchGameNativeAdService", "onFinished, destroyAdView", new Object[0]);
            ((h) ServiceManagerProxy.getService(h.class)).oq(r0.a());
        L5:
            ViewGroup r1 = MatchGameNativeAdService.b(this.a);
            if (r1 == null) goto L8;
            r1.removeAllViews();
        L8:
            MatchGameNativeAdService.e(this.a, null);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ MatchGameNativeAdService a;

        public c(MatchGameNativeAdService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("MatchGameNativeAdService", "waitUntilTimeOut, time end", new Object[0]);
            MatchGameNativeAdService.d(this.a);
        }
    }

    public MatchGameNativeAdService(boolean r1, long r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ MatchGameNativeAdService(boolean r1, long r2, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = System.currentTimeMillis();
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.game.framework.match.ad.a a(MatchGameNativeAdService r0) {
        return r0.c;
    }

    public static final /* synthetic */ ViewGroup b(MatchGameNativeAdService r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean c(MatchGameNativeAdService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(MatchGameNativeAdService r0) {
        r0.f();
    }

    public static final /* synthetic */ void e(MatchGameNativeAdService r0, ViewGroup r1) {
        r0.d = r1;
    }

    private final void f() {
        if (this.e != null) goto L5;
        return;
    L5:
        m.l("MatchGameNativeAdService", "onFinished", new Object[0]);
        ViewGroup r0 = this.d;
        if (r0 != null) goto L8;
    L14:
        Function0<Unit> r1 = this.e;
        if (r1 == null) goto L17;
        r1.invoke();
    L17:
        this.e = null;
        return;
    L8:
        if (ViewCompat.a0(r0) == true) goto L13;
        ViewGroup r2 = b(this);
        if (r2 == null) goto L12;
        k.E(r2);
    L12:
        u.X(new b(this), 0);
        goto L14
    L13:
        r0.addOnAttachStateChangeListener(new a(r0, this));
        goto L14
    }

    public final void g(@NotNull final RelativeLayout r4, @NotNull final List<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "contentUrls");
        m.l("MatchGameNativeAdService", "showNativeAd start", new Object[0]);
        final com.yy.hiyo.game.framework.match.ad.a r0 = com.yy.hiyo.game.framework.match.ad.b.b(this.a);
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.game.framework.match.ad.b.c(r0.a(), new MatchGameNativeAdService$showNativeAd$1(r4, this, r0, r5), new MatchGameNativeAdService$showNativeAd$2(this));
        this.c = r0;
    }

    public final void h(@NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r10, "next");
        this.e = r10;
        m.l("MatchGameNativeAdService", "waitUntilTimeOut, start ad " + this.c, new Object[0]);
        com.yy.hiyo.game.framework.match.ad.a r11 = this.c;
        if (r11 != null) goto L6;
        f();
        return;
    L6:
        long r3 = (r11.b().getWaitSeconds() * ((long) 1000)) - (System.currentTimeMillis() - this.b);
        m.l("MatchGameNativeAdService", "waitUntilTimeOut, start, delayTime:%d ms", new Object[]{Long.valueOf(r3)});
        u.X(new c(this), Math.max(0, r3));
    }
}
