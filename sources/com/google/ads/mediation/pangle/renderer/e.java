package com.google.ads.mediation.pangle.renderer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes2.dex */
public class e implements MediationRewardedAd {
    private final MediationRewardedAdConfiguration a;
    private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> b;
    private final com.google.ads.mediation.pangle.b c;
    private final com.google.ads.mediation.pangle.e d;
    private final com.google.ads.mediation.pangle.a f;
    private final com.google.ads.mediation.pangle.c g;
    private MediationRewardedAdCallback h;
    private PAGRewardedAd i;

    class a implements com.google.ads.mediation.pangle.b.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ e c;

        /* JADX INFO: renamed from: com.google.ads.mediation.pangle.renderer.e$a$a, reason: collision with other inner class name */
        class C0349a implements PAGRewardedAdLoadListener {
            final /* synthetic */ a a;

            C0349a(a r1) {
                this.a = r1;
            }

            public void a(PAGRewardedAd r4) {
                e r0 = this.a.c;
                e.e(r0, (MediationRewardedAdCallback) e.c(r0).onSuccess(this.a.c));
                e.f(this.a.c, r4);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            public /* bridge */ /* synthetic */ void onAdLoaded(PAGRewardedAd r1) {
                a(r1);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
            public void onError(int r2, String r3) {
                AdError r4 = PangleConstants.b(r2, r3);
                Log.w(PangleMediationAdapter.TAG, r4.toString());
                e.c(this.a.c).onFailure(r4);
            }
        }

        a(e r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a() {
            PAGRewardedRequest r0 = e.a(this.c).f();
            r0.setAdString(this.a);
            com.google.ads.mediation.pangle.d.a(r0, this.a, e.b(this.c));
            e.g(this.c).i(this.b, r0, new C0349a(this));
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b(@NonNull AdError r3) {
            Log.w(PangleMediationAdapter.TAG, r3.toString());
            e.c(this.c).onFailure(r3);
        }
    }

    class b implements PAGRewardedAdInteractionListener {
        final /* synthetic */ e a;

        class a implements RewardItem {
            final /* synthetic */ PAGRewardItem a;
            final /* synthetic */ b b;

            a(b r1, PAGRewardItem r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.google.android.gms.ads.rewarded.RewardItem
            public int getAmount() {
                return this.a.getRewardAmount();
            }

            @Override // com.google.android.gms.ads.rewarded.RewardItem
            @NonNull
            public String getType() {
                return this.a.getRewardName();
            }
        }

        b(e r1) {
            this.a = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (e.d(this.a) == null) goto L6;
            e.d(this.a).reportAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (e.d(this.a) == null) goto L6;
            e.d(this.a).onAdClosed();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (e.d(this.a) == null) goto L6;
            e.d(this.a).onAdOpened();
            e.d(this.a).reportAdImpression();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedReward(PAGRewardItem r2) {
            a r0 = new a(this, r2);
            if (e.d(this.a) == null) goto L6;
            e.d(this.a).onUserEarnedReward(r0);
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedRewardFail(int r3, String r4) {
            PangleConstants.b(r3, String.format("Failed to reward user: %s", new Object[]{r4}));
        }
    }

    public e(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2, @NonNull com.google.ads.mediation.pangle.b r3, com.google.ads.mediation.pangle.e r4, com.google.ads.mediation.pangle.a r5, @NonNull com.google.ads.mediation.pangle.c r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.a a(e r0) {
        return r0.f;
    }

    static /* synthetic */ MediationRewardedAdConfiguration b(e r0) {
        return r0.a;
    }

    static /* synthetic */ MediationAdLoadCallback c(e r0) {
        return r0.b;
    }

    static /* synthetic */ MediationRewardedAdCallback d(e r0) {
        return r0.h;
    }

    static /* synthetic */ MediationRewardedAdCallback e(e r0, MediationRewardedAdCallback r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ PAGRewardedAd f(e r0, PAGRewardedAd r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.e g(e r0) {
        return r0.d;
    }

    public void h() {
        this.g.b(this.a.taggedForChildDirectedTreatment());
        Bundle r0 = this.a.getServerParameters();
        String r1 = r0.getString("placementid");
        if (TextUtils.isEmpty(r1) == false) goto L6;
        AdError r2 = PangleConstants.a(101, "Failed to load rewarded ad from Pangle. Missing or invalid Placement ID.");
        Log.e(PangleMediationAdapter.TAG, r2.toString());
        this.b.onFailure(r2);
        return;
    L6:
        String r3 = this.a.getBidResponse();
        Context r4 = this.a.getContext();
        String r5 = r0.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        this.c.b(r4, r5, new a(this, r3, r1));
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(@NonNull Context r3) {
        this.i.setAdInteractionListener(new b(this));
        if ((r3 instanceof Activity) == false) goto L6;
        this.i.show((Activity) r3);
        return;
    L6:
        this.i.show(null);
    }
}
