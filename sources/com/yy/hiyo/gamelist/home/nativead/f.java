package com.yy.hiyo.gamelist.home.nativead;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.data.AdvertiseType;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f {

    @SourceDebugExtension
    public static final class a implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ YYPlaceHolderView c;
        final /* synthetic */ String d;
        final /* synthetic */ View e;
        final /* synthetic */ long f;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.nativead.f$a$a, reason: collision with other inner class name */
        public static final class C1909a implements com.yy.socialplatformbase.callback.c {
            final /* synthetic */ a a;
            final /* synthetic */ String b;
            final /* synthetic */ int c;
            final /* synthetic */ YYPlaceHolderView d;
            final /* synthetic */ FrameLayout e;
            final /* synthetic */ View f;
            final /* synthetic */ long g;

            C1909a(a r1, String r2, int r3, YYPlaceHolderView r4, FrameLayout r5, View r6, long r7) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // com.yy.socialplatformbase.callback.c
            public void a() {
                com.yy.socialplatformbase.callback.b.i(this);
                m.l("HomeGameTab.NativeAdOverlapHolder", this.b + ", showAd, " + this.c + ", onAdClickClose", new Object[0]);
                a.p(this.a);
                NativeAdCache.a.d(new b(this.g, this.c));
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
                com.yy.socialplatformbase.callback.b.k(this, r1);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void c(long r1, long r3) {
                com.yy.socialplatformbase.callback.b.d(this, r1, r3);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void d() {
                com.yy.socialplatformbase.callback.b.e(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void e(long r1, long r3) {
                com.yy.socialplatformbase.callback.b.f(this, r1, r3);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void f(long r1, long r3) {
                com.yy.socialplatformbase.callback.b.h(this, r1, r3);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ Map g() {
                return com.yy.socialplatformbase.callback.b.c(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void h() {
                com.yy.socialplatformbase.callback.b.n(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ String i() {
                return com.yy.socialplatformbase.callback.b.b(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void j() {
                com.yy.socialplatformbase.callback.b.o(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
                com.yy.socialplatformbase.callback.b.g(this, r1);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ int l() {
                return com.yy.socialplatformbase.callback.b.a(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void m() {
                com.yy.socialplatformbase.callback.b.m(this);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void n(@Nullable com.yy.socialplatformbase.data.a r5) {
                if (a.o(this.a) == false) goto L5;
                m.l("HomeGameTab.NativeAdOverlapHolder", this.b + ", showAd, " + this.c + ", onAdLoadSuccess, show ad view", new Object[0]);
                this.d.c(this.e);
                k.Y(this.d);
                k.Y(this.e);
                k.J(this.f);
                return;
            L5:
                m.w("HomeGameTab.NativeAdOverlapHolder", this.b + ", showAd, " + this.c + ", onAdLoadSuccess, adId is not equal:tag_native_ad: " + this.d.getTag(R.id.tag_native_ad), new Object[0]);
                a.p(this.a);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onAdClicked() {
                com.yy.socialplatformbase.callback.b.j(this);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r3, @Nullable String r4) {
                m.l("HomeGameTab.NativeAdOverlapHolder", this.b + ", showAd, " + this.c + ", onError, code: " + r3 + ", error: " + r4, new Object[0]);
                a.p(this.a);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onInterstitialDismissed() {
                com.yy.socialplatformbase.callback.b.l(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onRewardedVideoClosed() {
                com.yy.socialplatformbase.callback.b.p(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onRewardedVideoCompleted() {
                com.yy.socialplatformbase.callback.b.q(this);
            }
        }

        a(String r1, int r2, YYPlaceHolderView r3, String r4, View r5, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        public static final /* synthetic */ boolean o(a r0) {
            return r0.q();
        }

        public static final /* synthetic */ void p(a r0) {
            r0.s();
        }

        private final boolean q() {
            Object r0 = this.c.getTag(R.id.tag_native_ad);
            if ((r0 instanceof Integer) == false) goto L5;
            Integer r1 = (Integer) r0;
        L7:
            if (r1 == null) goto L9;
            int r2 = r1.intValue();
        L11:
            if (r2 != this.b) goto L14;
            return true;
        L14:
            return false;
        L9:
            r2 = 0;
            goto L11
        L5:
            r1 = null;
            goto L7
        }

        private final void r(int r14) {
            m.l("HomeGameTab.NativeAdOverlapHolder", this.a + ", showAd " + r14 + " start", new Object[0]);
            FrameLayout r0 = new FrameLayout(this.c.getContext());
            r0.setLayoutParams(new ViewGroup.LayoutParams(this.c.getLayoutParams().width, this.c.getLayoutParams().height));
            r0.setTag(this.d);
            ((h) ServiceManagerProxy.getService(h.class)).b4(r14, r0, AdvertiseType.nativeAd.type, new C1909a(this, this.a, r14, this.c, r0, this.e, this.f));
        }

        private final void s() {
            m.l("HomeGameTab.NativeAdOverlapHolder", this.a + ", " + this.b + ", showNormalView", new Object[0]);
            k.Y(this.e);
            k.E(this.c);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r5) {
            m.l("HomeGameTab.NativeAdOverlapHolder", this.a + ", cacheAd, " + this.b + ", onAdLoadSuccess", new Object[0]);
            if (q() == false) goto L5;
            r(this.b);
            return;
        L5:
            m.w("HomeGameTab.NativeAdOverlapHolder", this.a + ", cacheAd, " + this.b + ", onAdLoadSuccess, adId is not equal:tag_native_ad: " + this.c.getTag(R.id.tag_native_ad), new Object[0]);
            s();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            m.d("HomeGameTab.NativeAdOverlapHolder", this.a + ", cacheAd, " + this.b + ", onError, code: " + r3 + ", error: " + r4, new Object[0]);
            s();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    public static final void a(@NotNull YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        k.E(r3);
        View r0 = r3.getContentView();
        if (r0 != null) goto L5;
    L15:
        r3.setTag(R.id.tag_native_ad, 0);
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L15;
        throw e;
    }

    public static final void b(@NotNull YYPlaceHolderView r11, @NotNull String r12, long r13, int r15, @NotNull String r16, @NotNull View r17) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "logTag");
        Intrinsics.checkNotNullParameter(r16, "adLayoutType");
        Intrinsics.checkNotNullParameter(r17, "normalView");
        String r1 = r12 + ", inflate adId: " + r15 + ", moduleId " + r13 + ", adLayoutType: " + r16;
        m.l("HomeGameTab.NativeAdOverlapHolder", r1 + ", inflateAd cacheAd start", new Object[0]);
        k.Y(r11);
        r11.setTag(R.id.tag_native_ad, Integer.valueOf(r15));
        NativeAdCache.a.c(new b(r13, r15), new a(r1, r15, r11, r16, r17, r13));
    }
}
