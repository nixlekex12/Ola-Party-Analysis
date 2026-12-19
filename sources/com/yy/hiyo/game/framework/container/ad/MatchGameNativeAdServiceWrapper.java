package com.yy.hiyo.game.framework.container.ad;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.newab.d;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.match.ad.MatchGameNativeAdService;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MatchGameNativeAdServiceWrapper {

    @NotNull
    private final t<Boolean> a;

    @NotNull
    private final RelativeLayout b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ MatchGameNativeAdServiceWrapper a;

        public a(MatchGameNativeAdServiceWrapper r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RelativeLayout r0 = MatchGameNativeAdServiceWrapper.a(this.a);
            if (r0.getParent() != null) goto L5;
            return;
        L5:
            if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        L18:
            return;
        }
    }

    public MatchGameNativeAdServiceWrapper() {
        this.a = new t();
        this.b = new RelativeLayout(g.b);
    }

    public static final /* synthetic */ RelativeLayout a(MatchGameNativeAdServiceWrapper r0) {
        return r0.b;
    }

    public static final /* synthetic */ t b(MatchGameNativeAdServiceWrapper r0) {
        return r0.a;
    }

    public final void c() {
        m.l("MatchGameNativeAdServiceWrapper", "hideAd", new Object[0]);
        k.E(this.b);
        u.X(new a(this), 0);
    }

    @NotNull
    public final LiveData<Boolean> d() {
        return this.a;
    }

    public final void e(@NotNull List<String> r9, boolean r10, @Nullable AbsGameWindow r11) {
        Intrinsics.checkNotNullParameter(r9, "icons");
        StringBuilder r0 = new StringBuilder();
        r0.append("showAd, window ");
        r0.append(r11);
        r0.append(", isPkGame ");
        r0.append(r10);
        r0.append(", ");
        ABConfig<i> r1 = d.m0;
        r0.append(r1);
        m.l("MatchGameNativeAdServiceWrapper", r0.toString(), new Object[0]);
        if (r11 != null) goto L5;
    L12:
        this.a.q(Boolean.TRUE);
        return;
    L5:
        if (r11.getBarLayer() == null) goto L12;
        if (r1.matchB() == false) goto L10;
        if (r10 == true) goto L12;
    L10:
        r11.getBarLayer().addView(this.b, new RelativeLayout.LayoutParams(-1, -1));
        MatchGameNativeAdService r12 = new MatchGameNativeAdService(false, 0, 2, null);
        r12.g(this.b, r9);
        r12.h(new MatchGameNativeAdServiceWrapper$showAd$1(this));
    }
}
