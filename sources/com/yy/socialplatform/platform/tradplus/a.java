package com.yy.socialplatform.platform.tradplus;

import android.content.Context;
import android.view.ViewGroup;
import com.live.party.R;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.open.nativead.NativeAdListener;
import com.tradplus.ads.open.nativead.TPNative;
import com.yy.socialplatformbase.data.AdvertiseType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends c {

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.tradplus.a$a, reason: collision with other inner class name */
    public static final class C2705a extends NativeAdListener {
        final /* synthetic */ com.yy.socialplatformbase.callback.a d;
        final /* synthetic */ String e;
        final /* synthetic */ TPNative f;

        C2705a(com.yy.socialplatformbase.callback.a r1, String r2, TPNative r3) {
            this.d = r1;
            this.e = r2;
            this.f = r3;
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoadFailed(@NotNull TPAdError r3) {
            Intrinsics.checkNotNullParameter(r3, "tpAdError");
            com.yy.socialplatformbase.callback.a r0 = this.d;
            if (r0 == null) goto L5;
            r0.onError(r3.getErrorCode(), r3.getErrorMsg());
        L5:
            this.f.onDestroy();
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoaded(@NotNull TPAdInfo r3, @Nullable TPBaseAd r4) {
            Intrinsics.checkNotNullParameter(r3, "tpAdInfo");
            com.yy.socialplatformbase.callback.a r5 = this.d;
            if (r5 == null) goto L5;
            r5.n(new com.yy.socialplatformbase.data.a(this.e, r3));
        L5:
            this.f.onDestroy();
        }
    }

    public static final class b extends NativeAdListener {
        final /* synthetic */ int d;
        final /* synthetic */ TPNative e;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ com.yy.socialplatformbase.callback.c g;
        final /* synthetic */ String h;

        b(int r1, TPNative r2, ViewGroup r3, com.yy.socialplatformbase.callback.c r4, String r5) {
            this.d = r1;
            this.e = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdClicked(@Nullable TPAdInfo r1) {
            super.onAdClicked(r1);
            com.yy.socialplatformbase.callback.c r2 = this.g;
            if (r2 == null) goto L6;
            r2.onAdClicked();
            return;
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdClosed(@Nullable TPAdInfo r1) {
            com.yy.socialplatformbase.callback.c r2 = this.g;
            if (r2 == null) goto L5;
            r2.a();
        L5:
            this.e.onDestroy();
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdImpression(@Nullable TPAdInfo r1) {
            com.yy.socialplatformbase.callback.c r2 = this.g;
            if (r2 == null) goto L6;
            r2.h();
            return;
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoadFailed(@Nullable TPAdError r3) {
            com.yy.socialplatformbase.callback.c r0 = this.g;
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
            this.e.onDestroy();
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoaded(@Nullable TPAdInfo r3, @Nullable TPBaseAd r4) {
            if (this.d != AdvertiseType.nativeBanner.getValue()) goto L5;
            int r5 = R.layout.tp_native_banner_ad_unit;
        L6:
            this.e.showAd(this.f, r5);
            com.yy.socialplatformbase.callback.c r6 = this.g;
            if (r6 == null) goto L10;
            r6.n(new com.yy.socialplatformbase.data.a(this.h, r3));
            return;
        L10:
            return;
        L5:
            r5 = R.layout.tp_native_ad_list_item;
            goto L6
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdShowFailed(@Nullable TPAdError r2, @Nullable TPAdInfo r3) {
            com.yy.socialplatformbase.callback.c r4 = this.g;
            if (r4 == null) goto L14;
            if (r2 == null) goto L6;
            int r0 = r2.getErrorCode();
        L7:
            if (r2 == null) goto L9;
            String r5 = r2.getErrorMsg();
        L10:
            if (r5 != null) goto L12;
            r5 = "";
        L12:
            r4.onError(r0, r5);
            return;
        L9:
            r5 = null;
            goto L10
        L6:
            r0 = -1;
            goto L7
        }
    }

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public void b(@Nullable String r1, int r2, @Nullable com.yy.socialplatformbase.a.b r3, @Nullable com.yy.socialplatformbase.callback.a r4) {
        TPNative r5 = new TPNative(a(), r1);
        r5.setAdListener(new C2705a(r4, r1, r5));
        r5.loadAd();
    }

    public void c(@Nullable String r7, @Nullable com.yy.socialplatformbase.data.a r8, int r9, @Nullable ViewGroup r10, @Nullable com.yy.socialplatformbase.callback.c r11, int r12, @Nullable com.yy.socialplatformbase.a.b r13) {
        TPNative r14 = new TPNative(a(), r7);
        r14.setAdListener(new b(r9, r14, r10, r11, r7));
        if (r14.isReady() == true) goto L5;
        r14.loadAd();
        return;
    L5:
        if (r9 != AdvertiseType.nativeBanner.getValue()) goto L7;
        int r15 = R.layout.tp_native_banner_ad_unit;
    L8:
        r14.showAd(r10, r15);
        if (r11 == null) goto L13;
        r11.n(new com.yy.socialplatformbase.data.a(r7, null));
        return;
    L13:
        return;
    L7:
        r15 = R.layout.tp_native_ad_list_item;
        goto L8
    }
}
