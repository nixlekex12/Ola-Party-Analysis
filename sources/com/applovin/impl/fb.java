package com.applovin.impl;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class fb {
    public final Map a;
    protected final com.applovin.impl.sdk.k b;
    protected final AppLovinAdServiceImpl c;
    private AppLovinAd d;
    private String e;
    private SoftReference f;
    private final Object g;
    private volatile String h;
    private volatile boolean i;

    class a implements AppLovinAdRewardListener {
        final /* synthetic */ fb a;

        a(fb r1) {
            this.a = r1;
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userOverQuota(AppLovinAd r3, Map r4) {
            this.a.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.b.L().b("IncentivizedAdController", "User over quota: " + r4);
            return;
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardRejected(AppLovinAd r3, Map r4) {
            this.a.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.b.L().b("IncentivizedAdController", "Reward rejected: " + r4);
            return;
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardVerified(AppLovinAd r3, Map r4) {
            this.a.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.b.L().a("IncentivizedAdController", "Reward validated: " + r4);
            return;
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void validationRequestFailed(AppLovinAd r3, int r4) {
            this.a.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.b.L().b("IncentivizedAdController", "Reward validation failed: " + r4);
            return;
        }
    }

    private class b implements AppLovinAdLoadListener {
        private final AppLovinAdLoadListener a;
        final /* synthetic */ fb b;

        b(fb r1, AppLovinAdLoadListener r2) {
            this.b = r1;
            this.a = r2;
        }

        private /* synthetic */ void a(int r4) {
            this.a.failedToReceiveAd(r4);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            com.applovin.impl.sdk.t.c("AppLovinIncentivizedInterstitial", "Unable to notify listener about ad load failure", th);
            this.b.b.B().a("IncentivizedAdController", "adLoadFailed", th);
        }

        public static /* synthetic */ void a(b r0, AppLovinAd r1) {
            r0.a(r1);
        }

        private /* synthetic */ void a(AppLovinAd r4) {
            this.a.adReceived(r4);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            com.applovin.impl.sdk.t.c("AppLovinIncentivizedInterstitial", "Unable to notify ad listener about a newly loaded ad", th);
            this.b.b.B().a("IncentivizedAdController", "adLoaded", th);
        }

        public static /* synthetic */ void b(b r0, int r1) {
            r0.a(r1);
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(final AppLovinAd r2) {
            fb.b(this.b, r2);
            if (this.a == null) goto L6;
            AppLovinSdkUtils.runOnUiThread(new dx(this, r2));
            return;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(final int r2) {
            if (this.a == null) goto L6;
            AppLovinSdkUtils.runOnUiThread(new cx(this, r2));
            return;
        }
    }

    private class c implements lb, AppLovinAdVideoPlaybackListener, AppLovinAdRewardListener, AppLovinAdClickListener {
        private final AppLovinAd a;
        private final AppLovinAdDisplayListener b;
        private final AppLovinAdClickListener c;
        private final AppLovinAdVideoPlaybackListener d;
        private final AppLovinAdRewardListener f;
        final /* synthetic */ fb g;

        private c(fb r1, AppLovinAd r2, AppLovinAdRewardListener r3, AppLovinAdVideoPlaybackListener r4, AppLovinAdDisplayListener r5, AppLovinAdClickListener r6) {
            this.g = r1;
            this.a = r2;
            this.b = r5;
            this.c = r6;
            this.d = r4;
            this.f = r3;
        }

        /* synthetic */ c(fb r1, AppLovinAd r2, AppLovinAdRewardListener r3, AppLovinAdVideoPlaybackListener r4, AppLovinAdDisplayListener r5, AppLovinAdClickListener r6, a r7) {
            this(r1, r2, r3, r4, r5, r6);
        }

        private void a(com.applovin.impl.sdk.ad.b r6) {
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.g.b.L().a("IncentivizedAdController", "Finishing direct ad...");
        L5:
            String r0 = fb.a(this.g);
            if (StringUtils.isValidString(r0) == true) goto L8;
        L9:
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L12;
            this.g.b.L().b("IncentivizedAdController", "Invalid reward state - result: " + r0 + " and wasFullyEngaged: " + fb.b(this.g));
        L12:
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L15;
            this.g.b.L().a("IncentivizedAdController", "Cancelling any incoming reward requests for this ad");
        L15:
            r6.b();
            if (fb.b(this.g) == false) goto L21;
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L20;
            this.g.b.L().b("IncentivizedAdController", "User close the ad after fully watching but reward validation task did not return on time");
        L20:
            int r1 = -500;
            String r2 = "network_timeout";
        L25:
            r6.a(ch.a(r2));
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L28;
            this.g.b.L().a("IncentivizedAdController", "Notifying listener of reward validation failure");
        L28:
            bc.a(this.f, r6, r1);
        L30:
            if (r6.D0().getAndSet(true) == true) goto L36;
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L34;
            this.g.b.L().a("IncentivizedAdController", "Scheduling report rewarded ad...");
        L34:
            this.g.b.l0().a(new fn(r6, this.g.b), sm.b.f);
            return;
        L36:
            return;
        L21:
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L24;
            this.g.b.L().b("IncentivizedAdController", "User close the ad prematurely");
        L24:
            r1 = -600;
            r2 = "user_closed_video";
            goto L25
        L8:
            if (fb.b(this.g) == true) goto L30;
            goto L9
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd r2) {
            bc.a(this.c, r2);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd r2) {
            bc.a(this.b, r2);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd r7) {
            if ((r7 instanceof com.applovin.impl.sdk.ad.c) == false) goto L5;
            AppLovinAd r0 = ((com.applovin.impl.sdk.ad.c) r7).e();
        L7:
            if ((r0 instanceof com.applovin.impl.sdk.ad.b) == false) goto L9;
            a((com.applovin.impl.sdk.ad.b) r0);
        L15:
            fb.a(this.g, r0);
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L18;
            this.g.b.L().a("IncentivizedAdController", "Notifying listener of rewarded ad dismissal");
        L18:
            bc.b(this.b, r7);
            return;
        L9:
            if (r0 != null) goto L11;
            String r1 = "null/expired ad";
        L12:
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L15;
            this.g.b.L().b("IncentivizedAdController", "Received `adHidden` callback for " + r1);
            goto L15
        L11:
            r1 = "invalid ad of type: " + r0;
            goto L12
        L5:
            r0 = r7;
            goto L7
        }

        @Override // com.applovin.impl.lb
        public void onAdDisplayFailed(String r7) {
            AppLovinAd r0 = this.a;
            if ((r0 instanceof com.applovin.impl.sdk.ad.c) == false) goto L5;
            r0 = ((com.applovin.impl.sdk.ad.c) r0).e();
        L5:
            boolean r1 = this.b instanceof lb;
            if ((r0 instanceof com.applovin.impl.sdk.ad.b) == false) goto L8;
            a((com.applovin.impl.sdk.ad.b) r0);
        L18:
            fb.a(this.g, r0);
            if (r1 == false) goto L21;
            bc.a(this.b, r7);
            return;
        L21:
            bc.b(this.b, this.a);
            return;
        L8:
            if (r0 != null) goto L10;
            String r2 = "null/expired ad";
        L11:
            this.g.b.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L18;
            com.applovin.impl.sdk.t r3 = this.g.b.L();
            StringBuilder r4 = new StringBuilder();
            r4.append("Received `");
            if (r1 == false) goto L16;
            String r5 = "adDisplayFailed";
        L17:
            r4.append(r5);
            r4.append("` callback for ");
            r4.append(r2);
            r3.b("IncentivizedAdController", r4.toString());
            goto L18
        L16:
            r5 = "adHidden";
            goto L17
        L10:
            r2 = "invalid ad of type: " + r0;
            goto L11
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userOverQuota(AppLovinAd r3, Map r4) {
            fb.a(this.g, "quota_exceeded");
            bc.b(this.f, r3, r4);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardRejected(AppLovinAd r3, Map r4) {
            fb.a(this.g, "rejected");
            bc.a(this.f, r3, r4);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardVerified(AppLovinAd r3, Map r4) {
            fb.a(this.g, "accepted");
            bc.c(this.f, r3, r4);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void validationRequestFailed(AppLovinAd r3, int r4) {
            fb.a(this.g, "network_timeout");
            bc.a(this.f, r3, r4);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd r2) {
            bc.a(this.d, r2);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd r2, double r3, boolean r5) {
            bc.a(this.d, r2, r3, r5);
            fb.a(this.g, r5);
        }
    }

    public fb(String r2, AppLovinSdk r3) {
        this.a = Collections.synchronizedMap(new HashMap());
        this.g = new Object();
        this.i = false;
        this.b = r3.a();
        this.c = (AppLovinAdServiceImpl) r3.getAdService();
        this.e = r2;
    }

    private AppLovinAdRewardListener a() {
        return new a(this);
    }

    static /* synthetic */ String a(fb r0) {
        return r0.b();
    }

    private String a(AppLovinAd r3, AppLovinAd r4) {
        if (r3 != null) goto L7;
        com.applovin.impl.sdk.t.h("IncentivizedAdController", "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.: " + r4);
        return "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.";
    L7:
        if (r4.getType() != AppLovinAdType.INCENTIVIZED) goto L9;
        return null;
    L9:
        if (r4.getType() == AppLovinAdType.AUTO_INCENTIVIZED) goto L14;
        com.applovin.impl.sdk.t.h("IncentivizedAdController", "Attempting to display ad with invalid ad type: " + r4.getType());
        return "Attempting to display ad with invalid ad type";
    L14:
        return null;
    }

    static /* synthetic */ void a(fb r0, AppLovinAd r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(fb r0, String r1) {
        r0.a(r1);
    }

    private void a(AppLovinAdImpl r10, Context r11, AppLovinAdRewardListener r12, AppLovinAdVideoPlaybackListener r13, AppLovinAdDisplayListener r14, AppLovinAdClickListener r15) {
        c r8 = new c(this, r10, r12, r13, r14, r15, null);
        AppLovinAd r16 = zp.a(r10, this.b);
        String r17 = a(r16, r10);
        if (StringUtils.isValidString(r17) == false) goto L6;
        a(r10, r17, r8, r8);
        return;
    L6:
        AppLovinInterstitialAdDialog r18 = AppLovinInterstitialAd.create(this.b.v0(), r11);
        Iterator r19 = this.a.keySet().iterator();
    L8:
        if (r19.hasNext() == false) goto L10;
        String r110 = (String) r19.next();
        r18.setExtraInfo(r110, this.a.get(r110));
        goto L8
    L10:
        r18.setAdDisplayListener(r8);
        r18.setAdVideoPlaybackListener(r8);
        r18.setAdClickListener(r8);
        r18.showAndRender(r16);
        a((com.applovin.impl.sdk.ad.b) r16, r8);
    }

    private void a(AppLovinAdImpl r12, ViewGroup r13, Lifecycle r14, Context r15, AppLovinAdRewardListener r16, AppLovinAdVideoPlaybackListener r17, AppLovinAdDisplayListener r18, AppLovinAdClickListener r19) {
        c r10 = new c(this, r12, r16, r17, r18, r19, null);
        AppLovinAd r0 = zp.a(r12, this.b);
        String r1 = a(r0, r12);
        if (StringUtils.isValidString(r1) == false) goto L6;
        a(r12, r1, r10, r10);
        return;
    L6:
        AppLovinInterstitialAdDialog r2 = AppLovinInterstitialAd.create(this.b.v0(), r15);
        Iterator r3 = this.a.keySet().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        String r4 = (String) r3.next();
        r2.setExtraInfo(r4, this.a.get(r4));
        goto L8
    L10:
        r2.setAdDisplayListener(r10);
        r2.setAdVideoPlaybackListener(r10);
        r2.setAdClickListener(r10);
        r2.showAndRender(r0, r13, r14);
        a((com.applovin.impl.sdk.ad.b) r0, r10);
    }

    private void a(com.applovin.impl.sdk.ad.b r3, AppLovinAdRewardListener r4) {
        ln r0 = new ln(r3, r4, this.b);
        this.b.l0().a(r0, sm.b.f);
    }

    private void a(AppLovinAd r4) {
        AppLovinAd r0 = this.d;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof com.applovin.impl.sdk.ad.c) == false) goto L12;
        com.applovin.impl.sdk.ad.c r1 = (com.applovin.impl.sdk.ad.c) r0;
        if (r1.e() != null) goto L10;
    L13:
        this.d = null;
        return;
    L10:
        if (r4 == r1.e()) goto L13;
        return;
    L12:
        if (r4 == r0) goto L13;
    }

    private void a(AppLovinAd r8, Context r9, AppLovinAdRewardListener r10, AppLovinAdVideoPlaybackListener r11, AppLovinAdDisplayListener r12, AppLovinAdClickListener r13) {
        if (r8 != null) goto L5;
        r8 = this.d;
    L5:
        AppLovinAdImpl r14 = (AppLovinAdImpl) r8;
        if (r14 == null) goto L8;
        a(r14, r9, r10, r11, r12, r13);
        return;
    L8:
        com.applovin.impl.sdk.t.h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
        e();
    }

    private void a(AppLovinAd r11, ViewGroup r12, Lifecycle r13, Context r14, AppLovinAdRewardListener r15, AppLovinAdVideoPlaybackListener r16, AppLovinAdDisplayListener r17, AppLovinAdClickListener r18) {
        if (r11 == null) goto L4;
        AppLovinAdImpl r2 = (AppLovinAdImpl) r11;
    L5:
        if (r2 == null) goto L7;
        a(r2, r12, r13, r14, r15, r16, r17, r18);
        return;
    L7:
        com.applovin.impl.sdk.t.h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
        e();
        return;
    L4:
        r2 = (AppLovinAdImpl) this.d;
        goto L5
    }

    private void a(AppLovinAd r4, String r5, AppLovinAdVideoPlaybackListener r6, lb r7) {
        this.b.F().c(aa.o);
        bc.a(r6, r4, 0.0d, false);
        bc.a(r7, r5);
    }

    private void a(AppLovinAdLoadListener r3) {
        this.c.loadNextIncentivizedAd(this.e, r3);
    }

    private void a(String r2) {
        Object r0 = this.g;
        monitor-enter(r0);
        this.h = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean a(fb r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ AppLovinAd b(fb r0, AppLovinAd r1) {
        r0.d = r1;
        return r1;
    }

    private String b() {
        Object r0 = this.g;
        monitor-enter(r0);
        String r1 = this.h;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean b(fb r0) {
        return r0.i;
    }

    private void e() {
        SoftReference r0 = this.f;
        if (r0 == null) goto L8;
        AppLovinAdLoadListener r1 = (AppLovinAdLoadListener) r0.get();
        if (r1 == null) goto L9;
        r1.failedToReceiveAd(-300);
        return;
    L9:
        return;
    }

    public void a(AppLovinAd r8, Context r9, String r10, AppLovinAdRewardListener r11, AppLovinAdVideoPlaybackListener r12, AppLovinAdDisplayListener r13, AppLovinAdClickListener r14) {
        if (r11 != null) goto L4;
        r11 = a();
    L4:
        a(r8, r9, r11, r12, r13, r14);
    }

    public void a(String r2, Object r3) {
        this.a.put(r2, r3);
    }

    public void b(AppLovinAd r11, ViewGroup r12, Lifecycle r13, Context r14, AppLovinAdRewardListener r15, AppLovinAdVideoPlaybackListener r16, AppLovinAdDisplayListener r17, AppLovinAdClickListener r18) {
        if (r15 != null) goto L4;
        AppLovinAdRewardListener r6 = a();
    L5:
        a(r11, r12, r13, r14, r6, r16, r17, r18);
        return;
    L4:
        r6 = r15;
        goto L5
    }

    public void b(AppLovinAdLoadListener r4) {
        this.b.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.L().a("IncentivizedAdController", "User requested preload of incentivized ad...");
    L5:
        this.f = new SoftReference(r4);
        if (d() == false) goto L11;
        com.applovin.impl.sdk.t.h("IncentivizedAdController", "Attempted to call preloadAndNotify: while an ad was already loaded or currently being played. Do not call preloadAndNotify: again until the last ad has been closed (adHidden).");
        if (r4 == null) goto L13;
        r4.adReceived(this.d);
        return;
    L13:
        return;
    L11:
        a(new b(this, r4));
    }

    public String c() {
        return this.e;
    }

    public boolean d() {
        if (this.d == null) goto L5;
        return true;
    L5:
        return false;
    }
}
