package com.yy.socialplatform.platform.tradplus;

import android.content.Context;
import android.view.ViewGroup;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.open.splash.SplashAdListener;
import com.tradplus.ads.open.splash.TPSplash;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends c {

    @NotNull
    private final String b;

    public static final class a extends SplashAdListener {
        final /* synthetic */ com.yy.socialplatformbase.callback.a a;
        final /* synthetic */ String b;
        final /* synthetic */ TPSplash c;

        a(com.yy.socialplatformbase.callback.a r1, String r2, TPSplash r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdLoadFailed(@Nullable TPAdError r3) {
            com.yy.socialplatformbase.callback.a r0 = this.a;
            if (r0 == null) goto L13;
            if (r3 == null) goto L6;
            int r1 = r3.getErrorCode();
        L7:
            if (r3 == null) goto L9;
            String r4 = r3.getErrorMsg();
        L10:
            if (r4 != null) goto L12;
            r4 = "";
        L12:
            r0.onError(r1, r4);
            goto L13
        L9:
            r4 = null;
            goto L10
        L6:
            r1 = -1;
        L13:
            this.c.onDestroy();
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdLoaded(@Nullable TPAdInfo r3, @Nullable TPBaseAd r4) {
            com.yy.socialplatformbase.callback.a r5 = this.a;
            if (r5 == null) goto L5;
            r5.n(new com.yy.socialplatformbase.data.a(this.b, r3));
        L5:
            this.c.onDestroy();
        }
    }

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.tradplus.b$b, reason: collision with other inner class name */
    public static final class C2706b extends SplashAdListener {
        final /* synthetic */ TPSplash a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ com.yy.socialplatformbase.callback.c c;
        final /* synthetic */ String d;

        C2706b(TPSplash r1, ViewGroup r2, com.yy.socialplatformbase.callback.c r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdClicked(@Nullable TPAdInfo r1) {
            super.onAdClicked(r1);
            com.yy.socialplatformbase.callback.c r2 = this.c;
            if (r2 == null) goto L6;
            r2.onAdClicked();
            return;
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdClosed(@Nullable TPAdInfo r1) {
            com.yy.socialplatformbase.callback.c r2 = this.c;
            if (r2 == null) goto L5;
            r2.a();
        L5:
            this.a.onDestroy();
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdImpression(@Nullable TPAdInfo r1) {
            com.yy.socialplatformbase.callback.c r2 = this.c;
            if (r2 == null) goto L6;
            r2.h();
            return;
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdLoadFailed(@Nullable TPAdError r3) {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 == null) goto L13;
            if (r3 == null) goto L6;
            int r1 = r3.getErrorCode();
        L7:
            if (r3 == null) goto L9;
            String r4 = r3.getErrorMsg();
        L10:
            if (r4 != null) goto L12;
            r4 = "";
        L12:
            r0.onError(r1, r4);
            goto L13
        L9:
            r4 = null;
            goto L10
        L6:
            r1 = -1;
        L13:
            this.a.onDestroy();
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdLoaded(@Nullable TPAdInfo r3, @Nullable TPBaseAd r4) {
            if (this.a.isReady() == false) goto L7;
            this.a.showAd(this.b);
            com.yy.socialplatformbase.callback.c r5 = this.c;
            if (r5 == null) goto L11;
            r5.n(new com.yy.socialplatformbase.data.a(this.d, r3));
            return;
        L11:
            return;
        L7:
            com.yy.socialplatformbase.callback.c r6 = this.c;
            if (r6 == null) goto L13;
            r6.onError(-1, "no ad show");
            return;
        }

        @Override // com.tradplus.ads.open.splash.SplashAdListener
        public void onAdShowFailed(@Nullable TPAdInfo r2, @Nullable TPAdError r3) {
            com.yy.socialplatformbase.callback.c r4 = this.c;
            if (r4 == null) goto L13;
            if (r3 == null) goto L6;
            int r0 = r3.getErrorCode();
        L7:
            if (r3 == null) goto L9;
            String r5 = r3.getErrorMsg();
        L10:
            if (r5 != null) goto L12;
            r5 = "";
        L12:
            r4.onError(r0, r5);
            goto L13
        L9:
            r5 = null;
            goto L10
        L6:
            r0 = -1;
        L13:
            this.a.onDestroy();
        }
    }

    public b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.b = "TpSplashLoader";
    }

    public void b(@Nullable String r1, int r2, @Nullable com.yy.socialplatformbase.a.b r3, @Nullable com.yy.socialplatformbase.callback.a r4) {
        TPSplash r5 = new TPSplash(a(), r1);
        r5.setAdListener(new a(r4, r1, r5));
        r5.loadAd(null);
    }

    public void c(@Nullable String r1, @Nullable com.yy.socialplatformbase.data.a r2, int r3, @Nullable ViewGroup r4, @Nullable com.yy.socialplatformbase.callback.c r5, int r6, @Nullable com.yy.socialplatformbase.a.b r7) {
        TPSplash r8 = new TPSplash(a(), r1);
        r8.setAdListener(new C2706b(r8, r4, r5, r1));
        if (r8.isReady() == false) goto L7;
        r8.showAd(r4);
        if (r5 == null) goto L9;
        r5.n(new com.yy.socialplatformbase.data.a(r1, null));
        return;
    L9:
        return;
    L7:
        r8.loadAd(null);
    }
}
