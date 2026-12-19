package com.yy.socialplatform.platform.topon.ad;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.base.featurelog.d;
import com.yy.base.logger.m;
import com.yy.base.utils.a1;
import com.yy.socialplatformbase.callback.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TopOnAdManager {

    @NotNull
    private final Context a;

    public TopOnAdManager(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    public static final /* synthetic */ void a(TopOnAdManager r0, String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3) {
        r0.g(r1, r2, r3);
    }

    public static final /* synthetic */ void b(TopOnAdManager r0, String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3) {
        r0.h(r1, r2, r3);
    }

    public static final /* synthetic */ void c(TopOnAdManager r0, String r1, ViewGroup r2, c r3, int r4, com.yy.socialplatformbase.a.b r5) {
        r0.k(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void d(TopOnAdManager r0, com.yy.socialplatformbase.data.a r1, String r2, c r3) {
        r0.l(r1, r2, r3);
    }

    public static final /* synthetic */ void e(TopOnAdManager r0, com.yy.socialplatformbase.data.a r1, c r2, String r3, String r4) {
        r0.m(r1, r2, r3, r4);
    }

    private final void g(String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3) {
        if (r3 == null) goto L5;
        r3.onError(0, "remove topon");
        return;
    }

    private final void h(String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3) {
        if (r3 == null) goto L5;
        r3.onError(0, "remove topon");
        return;
    }

    private final void k(String r2, ViewGroup r3, c r4, int r5, com.yy.socialplatformbase.a.b r6) {
        if (a1.f().m() > 480) goto L7;
        if (r4 == null) goto L15;
        r4.onError(100000002, "small screen");
        return;
    L15:
        return;
    L7:
        if (r3 != null) goto L11;
        if (r4 == null) goto L16;
        r4.onError(99999994, "loadBannerAd adContainer is null");
        return;
    L16:
        return;
    L11:
        m.l("FTAdvGoogle.TopOnAdManager", "loadBannerAd placementId:" + r2 + " adBannerSize:" + r5, new Object[0]);
        if (r4 == null) goto L17;
        r4.onError(0, "remove topon");
        return;
    }

    private final void l(com.yy.socialplatformbase.data.a r1, String r2, c r3) {
        if (r3 == null) goto L5;
        r3.onError(0, "remove topon");
        return;
    }

    private final void m(com.yy.socialplatformbase.data.a r2, c r3, String r4, String r5) {
        d.b("FTAdvGoogle.TopOnAdManager", "showRewardedAd start", new Object[0]);
        if (r3 == null) goto L6;
        r3.onError(0, "remove topon");
        return;
    }

    public final void f(@Nullable final String r9, final int r10, @Nullable final com.yy.socialplatformbase.a.b r11, @Nullable final com.yy.socialplatformbase.callback.a r12) {
        a.a.a(new TopOnAdManager$cacheAd$1(r12, r10, this, r9, r11));
    }

    public final boolean i(@Nullable com.yy.socialplatformbase.data.a r1) {
        return false;
    }

    public final void j(@Nullable final String r12, @Nullable final com.yy.socialplatformbase.data.a r13, final int r14, @Nullable final ViewGroup r15, @Nullable final c r16, final int r17, @Nullable final com.yy.socialplatformbase.a.b r18) {
        a.a.a(new TopOnAdManager$loadAd$1(r16, r14, this, r12, r15, r17, r18, r13));
    }
}
