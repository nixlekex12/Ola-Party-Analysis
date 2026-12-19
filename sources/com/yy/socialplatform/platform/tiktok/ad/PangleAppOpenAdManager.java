package com.yy.socialplatform.platform.tiktok.ad;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.i;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class PangleAppOpenAdManager {

    @Nullable
    private com.yy.socialplatform.platform.tiktok.ad.b a;

    public static final class a implements PAGAppOpenAdLoadListener {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ PangleAppOpenAdManager c;
        final /* synthetic */ Function1<com.yy.socialplatform.platform.tiktok.ad.b, Unit> d;
        final /* synthetic */ Function2<Integer, String, Unit> e;

        /* JADX WARN: Multi-variable type inference failed */
        a(String r1, long r2, PangleAppOpenAdManager r4, Function1<? super com.yy.socialplatform.platform.tiktok.ad.b, Unit> r5, Function2<? super Integer, ? super String, Unit> r6) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public void a(@NotNull PAGAppOpenAd r6) {
            Intrinsics.checkNotNullParameter(r6, "ad");
            m.l("FTAdvPangle.PangleAppOpenAdManager", "requestAd " + this.a + "，onAdLoaded " + r6 + ", cost: " + (System.currentTimeMillis() - this.b) + " ms", new Object[0]);
            PangleAppOpenAdManager.e(this.c, new com.yy.socialplatform.platform.tiktok.ad.b(this.a, r6, this.b));
            Function1<com.yy.socialplatform.platform.tiktok.ad.b, Unit> r7 = this.d;
            if (r7 == null) goto L6;
            com.yy.socialplatform.platform.tiktok.ad.b r0 = PangleAppOpenAdManager.b(this.c);
            Intrinsics.e(r0);
            r7.invoke(r0);
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* bridge */ /* synthetic */ void onAdLoaded(PAGAppOpenAd r1) {
            a(r1);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
        public void onError(int r4, @Nullable String r5) {
            m.d("FTAdvPangle.PangleAppOpenAdManager", "requestAd " + this.a + ", onError " + r4 + ", " + r5, new Object[0]);
            Function2<Integer, String, Unit> r0 = this.e;
            if (r0 == null) goto L9;
            Integer r6 = Integer.valueOf(r4);
            if (r5 != null) goto L7;
            r5 = "";
        L7:
            r0.invoke(r6, r5);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;

        public b(com.yy.socialplatformbase.callback.c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }
    }

    public static final class c implements PAGAppOpenAdInteractionListener {
        private long a;
        final /* synthetic */ com.yy.socialplatform.platform.tiktok.ad.b b;
        final /* synthetic */ long c;
        final /* synthetic */ com.yy.socialplatformbase.callback.c d;
        final /* synthetic */ Ref$BooleanRef f;
        final /* synthetic */ PangleAppOpenAdManager g;

        c(com.yy.socialplatform.platform.tiktok.ad.b r1, long r2, com.yy.socialplatformbase.callback.c r4, Ref$BooleanRef r5, PangleAppOpenAdManager r6) {
            this.b = r1;
            this.c = r2;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.a = System.currentTimeMillis();
        }

        private final void a() {
            PangleAppOpenAdManager.e(this.g, null);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            com.yy.socialplatformbase.callback.c r0 = this.d;
            if (r0 == null) goto L5;
            r0.onAdClicked();
        L5:
            PangleAppOpenAdManager.d(this.g, true);
            a();
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            PangleAppOpenAdManager.d(this.g, true);
            com.yy.socialplatformbase.callback.c r0 = this.d;
            if (r0 == null) goto L5;
            r0.f(this.a, System.currentTimeMillis());
        L5:
            com.yy.socialplatformbase.callback.c r1 = this.d;
            if (r1 == null) goto L8;
            r1.a();
        L8:
            a();
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            m.l("FTAdvPangle.PangleAppOpenAdManager", "showOpenAd " + this.b + ", onAdShowed, cost: " + (System.currentTimeMillis() - this.c) + " ms", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.d;
            if (r0 == null) goto L5;
            r0.h();
        L5:
            this.f.element = true;
            PangleAppOpenAdManager.d(this.g, true);
            this.a = System.currentTimeMillis();
            if (PangleAppOpenAdManager.c(this.g) == false) goto L10;
            com.yy.socialplatformbase.callback.c r1 = this.d;
            if (r1 == null) goto L13;
            r1.e(this.b.b(), System.currentTimeMillis());
        L13:
            a();
            return;
        L10:
            com.yy.socialplatformbase.callback.c r2 = this.d;
            if (r2 == null) goto L13;
            r2.k(null);
            goto L13
        }
    }

    public PangleAppOpenAdManager() {
    }

    public static /* synthetic */ void a(Ref$BooleanRef r0, PangleAppOpenAdManager r1) {
        q(r0, r1);
    }

    public static final /* synthetic */ com.yy.socialplatform.platform.tiktok.ad.b b(PangleAppOpenAdManager r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean c(PangleAppOpenAdManager r0) {
        return r0.j();
    }

    public static final /* synthetic */ void d(PangleAppOpenAdManager r0, boolean r1) {
        r0.m(r1);
    }

    public static final /* synthetic */ void e(PangleAppOpenAdManager r0, com.yy.socialplatform.platform.tiktok.ad.b r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void f(PangleAppOpenAdManager r0, com.yy.socialplatform.platform.tiktok.ad.b r1, com.yy.socialplatformbase.callback.c r2) {
        r0.p(r1, r2);
    }

    public static /* synthetic */ void h(PangleAppOpenAdManager r0, String r1, com.yy.socialplatformbase.callback.a r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.g(r1, r2);
    }

    private final boolean i(String r5) {
        com.yy.socialplatform.platform.tiktok.ad.b r0 = this.a;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        if (Intrinsics.c(r0.c(), r5) == false) goto L9;
        long r1 = System.currentTimeMillis();
        com.yy.socialplatform.platform.tiktok.ad.b r6 = this.a;
        Intrinsics.e(r6);
        if ((r1 - r6.b()) >= 14400000) goto L9;
        return true;
    L9:
        return false;
    }

    private final boolean j() {
        return ((i) ServiceManagerProxy.getService(i.class)).M().isColdStart();
    }

    private final boolean k() {
        return !l.E;
    }

    private final boolean l() {
        if (ServiceManagerProxy.e() == false) goto L9;
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        if (r1.b(i.class) == false) goto L9;
        if (((i) ServiceManagerProxy.getService(i.class)).M().isWaitToShow() == false) goto L9;
        return true;
    L9:
        return false;
    }

    private final void m(boolean r5) {
        m.l("FTAdvPangle.PangleAppOpenAdManager", "notifyShowed " + r5, new Object[0]);
        z.i().l(y.b(com.yy.appbase.notify.a.c1, j0.k(new Pair[]{o.a("isSuccess", Boolean.valueOf(r5)), o.a("platformId", 31)})));
    }

    private final void n(String r10, Function1<? super com.yy.socialplatform.platform.tiktok.ad.b, Unit> r11, Function2<? super Integer, ? super String, Unit> r12) {
        long r2 = System.currentTimeMillis();
        PAGAppOpenRequest r7 = new PAGAppOpenRequest();
        m.l("FTAdvPangle.PangleAppOpenAdManager", "requestAd " + r10, new Object[0]);
        PAGAppOpenAd.loadAd(r10, r7, new a(r10, r2, this, r11, r12));
    }

    private final void p(com.yy.socialplatform.platform.tiktok.ad.b r12, com.yy.socialplatformbase.callback.c r13) {
        boolean r0 = k();
        m.l("FTAdvPangle.PangleAppOpenAdManager", "showOpenAd " + r12 + ", isHomeShow: " + r0 + ", isWaitToShowFromBackground: " + l(), new Object[0]);
        if (r0 == true) goto L5;
    L16:
        final Ref$BooleanRef r7 = new Ref$BooleanRef();
        FragmentActivity r8 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().getActivity();
        r12.a().setAdInteractionListener(new c(r12, System.currentTimeMillis(), r13, r7, this));
        r12.a().show(r8);
        u.V(2000, new d(r7, this));
        return;
    L5:
        if (l() == true) goto L16;
        m.w("FTAdvPangle.PangleAppOpenAdManager", "showOpenAd " + r12 + ", isHomeShow true, ignore", new Object[0]);
        m(false);
        if (j() == false) goto L10;
        if (r13 == null) goto L10;
        r13.c(r12.b(), System.currentTimeMillis());
    L10:
        if (r13 == null) goto L13;
        r13.onError(100000014, "home is showed");
    L13:
        if (com.yy.base.g.f == false) goto L18;
        ToastUtils.n(com.yy.base.g.b, "Dev:首页已显示，忽略开屏广告");
        return;
    }

    private static final void q(Ref$BooleanRef r1, PangleAppOpenAdManager r2) {
        Intrinsics.checkNotNullParameter(r1, "$isShowed");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1.element == true) goto L6;
        r2.m(false);
        return;
    }

    public final void g(@NotNull final String r5, @Nullable final com.yy.socialplatformbase.callback.a r6) {
        Intrinsics.checkNotNullParameter(r5, "placementId");
        m.l("FTAdvPangle.PangleAppOpenAdManager", "cacheAd " + r5, new Object[0]);
        if (i(r5) == false) goto L8;
        m.l("FTAdvPangle.PangleAppOpenAdManager", "cacheAd ad available " + this.a, new Object[0]);
        if (r6 == null) goto L10;
        com.yy.socialplatform.platform.tiktok.ad.b r1 = this.a;
        Intrinsics.e(r1);
        r6.n(new com.yy.socialplatformbase.data.a(r5, r1));
        return;
    L10:
        return;
    L8:
        n(r5, new PangleAppOpenAdManager$cacheAd$1(r6, r5), new PangleAppOpenAdManager$cacheAd$2(r6));
    }

    public final void o(@NotNull final String r3, @Nullable com.yy.socialplatformbase.data.a r4, @Nullable final com.yy.socialplatformbase.callback.c r5) {
        Intrinsics.checkNotNullParameter(r3, "placementId");
        StringBuilder r0 = new StringBuilder();
        r0.append("showAd ");
        r0.append(r3);
        r0.append(", ");
        r0.append(r4);
        r0.append(", nativeAdObject: ");
        if (r4 == null) goto L5;
        Object r6 = r4.f();
    L6:
        r0.append(r6);
        m.l("FTAdvPangle.PangleAppOpenAdManager", r0.toString(), new Object[0]);
        if (i(r3) == false) goto L9;
        com.yy.socialplatform.platform.tiktok.ad.b r7 = this.a;
        Intrinsics.e(r7);
        p(r7, r5);
    L11:
        if (j() == false) goto L14;
        u.X(new b(r5), 0);
        return;
    L14:
        return;
    L9:
        n(r3, new PangleAppOpenAdManager$showAd$1(this, r5), new PangleAppOpenAdManager$showAd$2(r5, this, r3));
        goto L11
    L5:
        r6 = null;
        goto L6
    }
}
