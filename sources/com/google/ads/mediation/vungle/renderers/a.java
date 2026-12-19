package com.google.ads.mediation.vungle.renderers;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.b;
import com.google.ads.mediation.vungle.c;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import com.vungle.ads.f0;
import com.vungle.ads.h0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements MediationAppOpenAd, h0 {

    @NotNull
    private final MediationAppOpenAdConfiguration a;

    @NotNull
    private final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> b;

    @NotNull
    private final b c;
    private f0 d;

    @Nullable
    private MediationAppOpenAdCallback f;

    /* JADX INFO: renamed from: com.google.ads.mediation.vungle.renderers.a$a, reason: collision with other inner class name */
    public static final class C0350a implements c.a {
        final /* synthetic */ a a;
        final /* synthetic */ Bundle b;
        final /* synthetic */ Context c;
        final /* synthetic */ String d;

        C0350a(a r1, Bundle r2, Context r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            AdConfig r0 = a.d(this.a).a();
            if (this.b.containsKey("adOrientation") == false) goto L5;
            r0.setAdOrientation(this.b.getInt("adOrientation", 2));
        L5:
            a r1 = this.a;
            r1.g(r0, a.c(r1));
            a r2 = this.a;
            b r3 = a.d(r2);
            Context r4 = this.c;
            String r5 = this.d;
            Intrinsics.e(r5);
            a.e(r2, r3.c(r4, r5, r0));
            f0 r6 = a.a(this.a);
            f0 r7 = null;
            if (r6 != null) goto L8;
            Intrinsics.x("appOpenAd");
            r6 = null;
        L8:
            r6.setAdListener(this.a);
            f0 r8 = a.a(this.a);
            if (r8 != null) goto L11;
            Intrinsics.x("appOpenAd");
        L12:
            a r9 = this.a;
            r7.load(r9.f(a.c(r9)));
            return;
        L11:
            r7 = r8;
            goto L12
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(@NotNull AdError r3) {
            Intrinsics.checkNotNullParameter(r3, "error");
            Log.w(VungleMediationAdapter.TAG, r3.toString());
            a.b(this.a).onFailure(r3);
        }
    }

    public a(@NotNull MediationAppOpenAdConfiguration r2, @NotNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r2, "mediationAppOpenAdConfiguration");
        Intrinsics.checkNotNullParameter(r3, "mediationAdLoadCallback");
        Intrinsics.checkNotNullParameter(r4, "vungleFactory");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ f0 a(a r0) {
        return r0.d;
    }

    public static final /* synthetic */ MediationAdLoadCallback b(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ MediationAppOpenAdConfiguration c(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ b d(a r0) {
        return r0.c;
    }

    public static final /* synthetic */ void e(a r0, f0 r1) {
        r0.d = r1;
    }

    @Nullable
    public abstract String f(@NotNull MediationAppOpenAdConfiguration r1);

    public abstract void g(@NotNull AdConfig r1, @NotNull MediationAppOpenAdConfiguration r2);

    public final void h() {
        Bundle r0 = this.a.getMediationExtras();
        Intrinsics.checkNotNullExpressionValue(r0, "mediationAppOpenAdConfiguration.mediationExtras");
        Bundle r1 = this.a.getServerParameters();
        Intrinsics.checkNotNullExpressionValue(r1, "mediationAppOpenAdConfiguration.serverParameters");
        String r2 = r1.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        boolean r3 = false;
        if (r2 != null) goto L5;
    L8:
        boolean r5 = true;
    L10:
        if (r5 == false) goto L13;
        AdError r4 = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        this.b.onFailure(r4);
        return;
    L13:
        String r6 = r1.getString("placementID");
        if (r6 != null) goto L16;
    L17:
        r3 = true;
    L18:
        if (r3 == false) goto L21;
        AdError r7 = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r7.toString());
        this.b.onFailure(r7);
        return;
    L21:
        Context r8 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "mediationAppOpenAdConfiguration.context");
        c r9 = c.a();
        Intrinsics.e(r2);
        r9.b(r2, r8, new C0350a(this, r0, r8, r6));
        return;
    L16:
        if (r6.length() != 0) goto L18;
    L5:
        if (r2.length() == 0) goto L8;
        r5 = false;
        goto L10
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdClicked(@NotNull BaseAd r2) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        MediationAppOpenAdCallback r3 = this.f;
        if (r3 == null) goto L7;
        if (r3 == null) goto L8;
        r3.reportAdClicked();
        return;
    L8:
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdEnd(@NotNull BaseAd r2) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        MediationAppOpenAdCallback r3 = this.f;
        if (r3 == null) goto L7;
        if (r3 == null) goto L8;
        r3.onAdClosed();
        return;
    L8:
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToLoad(@NotNull BaseAd r2, @NotNull VungleError r3) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        Intrinsics.checkNotNullParameter(r3, "adError");
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getAdError(adError)");
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        this.b.onFailure(r4);
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToPlay(@NotNull BaseAd r2, @NotNull VungleError r3) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        Intrinsics.checkNotNullParameter(r3, "adError");
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getAdError(adError)");
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        MediationAppOpenAdCallback r5 = this.f;
        if (r5 == null) goto L7;
        if (r5 == null) goto L8;
        r5.onAdFailedToShow(r4);
        return;
    L8:
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdImpression(@NotNull BaseAd r2) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        MediationAppOpenAdCallback r3 = this.f;
        if (r3 == null) goto L7;
        if (r3 == null) goto L8;
        r3.reportAdImpression();
        return;
    L8:
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLeftApplication(@NotNull BaseAd r2) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLoaded(@NotNull BaseAd r2) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        this.f = this.b.onSuccess(this);
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdStart(@NotNull BaseAd r2) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        MediationAppOpenAdCallback r3 = this.f;
        if (r3 == null) goto L7;
        if (r3 == null) goto L8;
        r3.onAdOpened();
        return;
    L8:
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        f0 r0 = this.d;
        f0 r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("appOpenAd");
        r0 = null;
    L6:
        if (r0.canPlayAd().booleanValue() == false) goto L12;
        f0 r2 = this.d;
        if (r2 != null) goto L10;
        Intrinsics.x("appOpenAd");
    L11:
        r1.play(r4);
        return;
    L10:
        r1 = r2;
        goto L11
    L12:
        AdError r5 = new AdError(107, "Failed to show app open ad from Liftoff Monetize.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r5.toString());
        MediationAppOpenAdCallback r3 = this.f;
        if (r3 == null) goto L17;
        r3.onAdFailedToShow(r5);
        return;
    }
}
