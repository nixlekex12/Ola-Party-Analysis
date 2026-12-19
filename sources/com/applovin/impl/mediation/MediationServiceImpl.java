package com.applovin.impl.mediation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.aa;
import com.applovin.impl.bc;
import com.applovin.impl.be;
import com.applovin.impl.de;
import com.applovin.impl.gn;
import com.applovin.impl.ie;
import com.applovin.impl.ke;
import com.applovin.impl.mn;
import com.applovin.impl.oj;
import com.applovin.impl.qe;
import com.applovin.impl.qm;
import com.applovin.impl.re;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.se;
import com.applovin.impl.sm;
import com.applovin.impl.uj;
import com.applovin.impl.vj;
import com.applovin.impl.wj;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MediationServiceImpl implements AppLovinBroadcastManager.Receiver {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final uj c;
    private final AtomicReference d;

    class a implements g.b {
        final /* synthetic */ g a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ wj d;
        final /* synthetic */ MaxAdFormat e;
        final /* synthetic */ vj.a f;
        final /* synthetic */ MediationServiceImpl g;

        a(MediationServiceImpl r1, g r2, String r3, long r4, wj r6, MaxAdFormat r7, vj.a r8) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.e = r7;
            this.f = r8;
        }

        @Override // com.applovin.impl.mediation.g.b
        public void a(MaxError r10) {
            MediationServiceImpl.a(this.g);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            MediationServiceImpl.a(this.g).b("MediationService", "Signal collection failed from: " + this.a.g() + " for Ad Unit ID: " + this.b + " with error message: \"" + r10.getMessage() + "\"");
        L5:
            long r0 = SystemClock.elapsedRealtime();
            long r5 = this.c;
            vj r11 = vj.a(this.d, this.a, r10, r5, r0 - r5);
            MediationServiceImpl.a(this.g, r11, this.d, this.a);
            this.f.a(r11);
            this.a.a();
        }

        @Override // com.applovin.impl.mediation.g.b
        public void onSignalCollected(String r10) {
            MediationServiceImpl.a(this.g);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            MediationServiceImpl.a(this.g).a("MediationService", "Signal collection successful from: " + this.a.g() + " for Ad Unit ID: " + this.b + " with signal: \"" + r10 + "\"");
        L5:
            long r0 = SystemClock.elapsedRealtime();
            long r5 = this.c;
            vj r11 = vj.a(this.d, this.a, r10, r5, r0 - r5);
            MediationServiceImpl.b(this.g).a(r11, this.d, this.b, this.e);
            this.f.a(r11);
            this.a.a();
        }
    }

    public class b implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.InterfaceC0128a {
        private final be a;
        private com.applovin.impl.mediation.ads.a.InterfaceC0128a b;
        final /* synthetic */ MediationServiceImpl c;

        public b(MediationServiceImpl r1, be r2, com.applovin.impl.mediation.ads.a.InterfaceC0128a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void a(b r0, MaxAd r1) {
            r0.a(r1);
        }

        private /* synthetic */ void a(MaxAd r2) {
            if (r2.getFormat().isFullscreenAd() == false) goto L5;
            MediationServiceImpl.c(this.c).E().b(r2);
        L5:
            bc.e(this.b, r2);
        }

        public void a(com.applovin.impl.mediation.ads.a.InterfaceC0128a r1) {
            this.b = r1;
        }

        public void a(MaxAd r3, Bundle r4) {
            this.a.a(r4);
            MediationServiceImpl.a(this.c, this.a, this.b);
            bc.a(this.b, r3);
        }

        public void a(MaxAd r3, MaxError r4, Bundle r5) {
            this.a.a(r5);
            MediationServiceImpl.b(this.c, this.a, r4, this.b);
            if (r3.getFormat() == MaxAdFormat.REWARDED) goto L7;
            if (r3.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) goto L7;
            return;
        L7:
            if ((r3 instanceof de) == false) goto L11;
            ((de) r3).c0();
            return;
        }

        public void a(MaxAd r2, MaxReward r3, Bundle r4) {
            this.a.a(r4);
            bc.a(this.b, r2, r3);
            gn r5 = new gn((de) r2, MediationServiceImpl.c(this.c));
            MediationServiceImpl.c(this.c).l0().a(r5, sm.b.f);
        }

        public void b(MaxAd r2, Bundle r3) {
            this.a.a(r3);
            bc.b(this.b, r2);
        }

        public void c(MaxAd r4, Bundle r5) {
            this.a.a(r5);
            MediationServiceImpl.a(this.c);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            MediationServiceImpl.a(this.c).a("MediationService", "Scheduling impression for ad via callback...");
        L5:
            this.c.processCallbackAdImpressionPostback(this.a, this.b);
            MediationServiceImpl.c(this.c).F().c(aa.f);
            MediationServiceImpl.c(this.c).F().c(aa.i);
            if (r4.getFormat().isFullscreenAd() == false) goto L17;
            de r6 = (de) r4;
            if (r6.n0() == false) goto L10;
            MediationServiceImpl.c(this.c).o().b(this.a, "DID_DISPLAY");
            MediationServiceImpl.c(this.c).E().a(this.a);
        L18:
            bc.c(this.b, r4);
            return;
        L10:
            MediationServiceImpl.a(this.c);
            if (com.applovin.impl.sdk.t.a() == false) goto L20;
            com.applovin.impl.sdk.t r7 = MediationServiceImpl.a(this.c);
            StringBuilder r1 = new StringBuilder();
            r1.append("Received ad display callback before attempting show");
            if (r6.X() == false) goto L15;
            String r8 = " for hybrid ad";
        L16:
            r1.append(r8);
            r7.k("MediationService", r1.toString());
            return;
        L15:
            r8 = "";
            goto L16
        L20:
            return;
        L17:
            MediationServiceImpl.c(this.c).o().b(this.a, "DID_DISPLAY");
            goto L18
        }

        public void d(MaxAd r2, Bundle r3) {
            this.a.a(r3);
            bc.d(this.b, r2);
        }

        public void e(final MaxAd r3, Bundle r4) {
            this.a.a(r4);
            MediationServiceImpl.c(this.c).o().b((be) r3, "DID_HIDE");
            if ((r3 instanceof de) == false) goto L5;
            long r0 = ((de) r3).e0();
        L6:
            AppLovinSdkUtils.runOnUiThreadDelayed(new k(this, r3), r0);
            return;
        L5:
            r0 = 0;
            goto L6
        }

        public void f(MaxAd r2, Bundle r3) {
            this.a.a(r3);
            this.a.a0();
            MediationServiceImpl.a(this.c, this.a);
            bc.f(this.b, r2);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd r2) {
            a(r2, null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd r2) {
            b(r2, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd r2, MaxError r3) {
            a(r2, r3, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd r2) {
            c(r2, null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd r2) {
            d(r2, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd r2) {
            e(r2, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String r3, MaxError r4) {
            this.a.a0();
            MediationServiceImpl.a(this.c, this.a, r4, this.b);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd r2) {
            f(r2, null);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String r1) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd r1) {
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoCompleted(MaxAd r2) {
            bc.g(this.b, r2);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoStarted(MaxAd r2) {
            bc.h(this.b, r2);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd r2, MaxReward r3) {
            a(r2, r3, null);
        }
    }

    public MediationServiceImpl(com.applovin.impl.sdk.k r2) {
        this.d = new AtomicReference();
        this.a = r2;
        this.b = r2.L();
        this.c = new uj(r2);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    static /* synthetic */ com.applovin.impl.sdk.t a(MediationServiceImpl r0) {
        return r0.b;
    }

    private void a(be r6) {
        this.a.o().b(r6, "DID_LOAD");
        if (r6.O().endsWith("load") == false) goto L5;
        this.a.o().b(r6);
    L5:
        HashMap r0 = new HashMap(3);
        r0.put("{LOAD_TIME_MS}", String.valueOf(r6.F()));
        if (r6.getFormat().isFullscreenAd() == false) goto L8;
        com.applovin.impl.sdk.q.a r2 = this.a.E().b(r6.getAdUnitId());
        r0.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(r2.a()));
        r0.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(r2.b()));
    L8:
        a("load", r0, r6);
    }

    private void a(be r4, com.applovin.impl.mediation.ads.a.InterfaceC0128a r5) {
        this.a.o().b(r4, "DID_CLICKED");
        this.a.o().b(r4, "DID_CLICK");
        if (r4.O().endsWith("click") == false) goto L5;
        this.a.o().b(r4);
        bc.a(r5, r4);
    L5:
        HashMap r6 = new HashMap(1);
        String r0 = StringUtils.emptyIfNull(this.a.t0().c());
        if (((Boolean) this.a.a(oj.R3)).booleanValue() == true) goto L9;
        r0 = "";
    L9:
        r6.put("{CUID}", r0);
        a("mclick", r6, r4);
    }

    private void a(be r4, MaxError r5, MaxAdListener r6) {
        this.a.o().b(r4, "DID_FAIL_DISPLAY");
        a(r5, r4, true);
        if (r4.t().compareAndSet(false, true) == false) goto L6;
        bc.a(r6, r4, r5);
        return;
    }

    private void a(de r3) {
        if (r3.getFormat() != MaxAdFormat.REWARDED) goto L5;
    L6:
        mn r0 = new mn(r3, this.a);
        this.a.l0().a(r0, sm.b.f);
        return;
    L5:
        if (r3.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) goto L6;
    }

    private void a(de r4, com.applovin.impl.mediation.ads.a.InterfaceC0128a r5) {
        this.a.E().a(false);
        a(r4, r5);
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.a("MediationService", "Scheduling impression for ad manually...");
    L5:
        processRawAdImpression(r4, r5);
    }

    private /* synthetic */ void a(de r2, g r3, Activity r4, com.applovin.impl.mediation.ads.a.InterfaceC0128a r5) {
        r2.a(true);
        a(r2);
        r3.c(r2, r4);
        a(r2, r5);
    }

    private /* synthetic */ void a(de r2, g r3, ViewGroup r4, Lifecycle r5, Activity r6, com.applovin.impl.mediation.ads.a.InterfaceC0128a r7) {
        r2.a(true);
        a(r2);
        r3.a(r2, r4, r5, r6);
        a(r2, r7);
    }

    private void a(final de r7, final MaxAdListener r8) {
        final Long r0 = (Long) this.a.a(qe.n7);
        if (r0.longValue() > 0) goto L5;
        return;
    L5:
        AppLovinSdkUtils.runOnUiThreadDelayed(new h(this, r7, r0, r8), r0.longValue());
    }

    private /* synthetic */ void a(de r3, Long r4, MaxAdListener r5) {
        if (r3.t().get() == false) goto L5;
        return;
    L5:
        String r6 = "Ad (" + r3.k() + ") has not been displayed after " + r4 + "ms. Failing ad display...";
        com.applovin.impl.sdk.t.h("MediationService", r6);
        a(r3, new MaxErrorImpl(-1, r6), r5);
        this.a.E().b(r3);
    }

    static /* synthetic */ void a(MediationServiceImpl r0, be r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(MediationServiceImpl r0, be r1, com.applovin.impl.mediation.ads.a.InterfaceC0128a r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(MediationServiceImpl r0, be r1, MaxError r2, MaxAdListener r3) {
        r0.b(r1, r2, r3);
    }

    public static /* synthetic */ void a(MediationServiceImpl r0, de r1, g r2, Activity r3, com.applovin.impl.mediation.ads.a.InterfaceC0128a r4) {
        r0.a(r1, r2, r3, r4);
    }

    static /* synthetic */ void a(MediationServiceImpl r0, vj r1, wj r2, g r3) {
        r0.a(r1, r2, r3);
    }

    private void a(vj r4, wj r5, g r6) {
        HashMap r0 = new HashMap(3);
        r0.put("{LOAD_TIME_MS}", String.valueOf(r4.b()));
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", r6.b(), r0);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", r6.i(), r0);
        a("serr", r0, r4.c(), r5);
    }

    private void a(MaxError r5, be r6) {
        HashMap r0 = new HashMap(3);
        r0.put("{LOAD_TIME_MS}", String.valueOf(r6.F()));
        if (r6.getFormat().isFullscreenAd() == false) goto L5;
        com.applovin.impl.sdk.q.a r1 = this.a.E().b(r6.getAdUnitId());
        r0.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(r1.a()));
        r0.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(r1.b()));
    L5:
        a("mlerr", r0, r5, r6);
    }

    private void a(MaxError r7, be r8, boolean r9) {
        a("mierr", Collections.EMPTY_MAP, r7, r8, r9);
    }

    private void a(String r12, List r13, Map r14, Map r15, MaxError r16, ke r17, boolean r18) {
        qm r10 = new qm(r12, r13, r14, r15, r16, r17, this.a, r18);
        this.a.l0().a(r10, sm.b.f);
    }

    private void a(String r2, Map r3, ke r4) {
        a(r2, r3, null, r4);
    }

    private void a(String r7, Map r8, MaxError r9, ke r10) {
        a(r7, r8, r9, r10, true);
    }

    private void a(String r9, Map r10, MaxError r11, ke r12, boolean r13) {
        Map r3 = CollectionUtils.map(r10);
        String r14 = "";
        if (r13 == false) goto L5;
        String r0 = StringUtils.emptyIfNull(r12.getPlacement());
    L6:
        r3.put("{PLACEMENT}", r0);
        if (r13 == false) goto L9;
        String r1 = StringUtils.emptyIfNull(r12.e());
    L10:
        r3.put("{CUSTOM_DATA}", r1);
        if ((r12 instanceof be) == false) goto L16;
        be r2 = (be) r12;
        if (r13 == false) goto L15;
        r14 = StringUtils.emptyIfNull(r2.getCreativeId());
    L15:
        r3.put("{CREATIVE_ID}", r14);
    L16:
        a(r9, null, r3, null, r11, r12, r13);
        return;
    L9:
        r1 = "";
        goto L10
    L5:
        r0 = "";
        goto L6
    }

    private g b(de r5) {
        g r0 = r5.z();
        if (r0 != null) goto L9;
        this.a.E().a(false);
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.b.k("MediationService", "Failed to show " + r5 + ": adapter not found");
    L7:
        com.applovin.impl.sdk.t.h("MediationService", "There may be an integration problem with the adapter for Ad Unit ID '" + r5.getAdUnitId() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        throw new IllegalStateException("Could not find adapter for provided ad");
    L9:
        return r0;
    }

    static /* synthetic */ uj b(MediationServiceImpl r0) {
        return r0.c;
    }

    private void b(be r1, MaxError r2, MaxAdListener r3) {
        a(r2, r1);
        destroyAd(r1);
        bc.a(r3, r1.getAdUnitId(), r2);
    }

    static /* synthetic */ void b(MediationServiceImpl r0, be r1, MaxError r2, MaxAdListener r3) {
        r0.a(r1, r2, r3);
    }

    public static /* synthetic */ void b(MediationServiceImpl r0, de r1, g r2, ViewGroup r3, Lifecycle r4, Activity r5, com.applovin.impl.mediation.ads.a.InterfaceC0128a r6) {
        r0.a(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ com.applovin.impl.sdk.k c(MediationServiceImpl r0) {
        return r0.a;
    }

    public static /* synthetic */ void c(MediationServiceImpl r0, de r1, Long r2, MaxAdListener r3) {
        r0.a(r1, r2, r3);
    }

    public void collectSignal(String r17, MaxAdFormat r18, wj r19, Context r20, vj.a r21) {
        if (r19 == null) goto L43;
        if (r20 == null) goto L41;
        if (r21 == null) goto L39;
        vj r1 = this.c.b(r19, r17, r18);
        if (r1 == null) goto L10;
        r21.a(vj.a(r1));
        return;
    L10:
        g r12 = this.a.O().a(r19, r19.w());
        if (r12 != null) goto L13;
        MaxErrorImpl r0 = new MaxErrorImpl("Could not load adapter");
    L36:
        r21.a(vj.a(r19, r0));
        return;
    L13:
        if ((r20 instanceof Activity) == false) goto L15;
        Activity r2 = (Activity) r20;
    L16:
        Activity r13 = r2;
        MaxAdapterParametersImpl r14 = MaxAdapterParametersImpl.a(r19, r17, r18);
        if (r19.u() == false) goto L19;
        this.a.N().a(r19, r13);
    L19:
        a r15 = new a(this, r12, r17, SystemClock.elapsedRealtime(), r19, r18, r21);
        if (r19.v() == false) goto L31;
        if (this.a.N().a(r19) == false) goto L27;
        if (com.applovin.impl.sdk.t.a() == false) goto L34;
        com.applovin.impl.sdk.t r3 = this.b;
        StringBuilder r4 = new StringBuilder();
        String r5 = "Collecting signal for now-initialized adapter: ";
    L33:
        r4.append(r5);
        r4.append(r12.g());
        r3.a("MediationService", r4.toString());
    L34:
        r12.a(r14, r19, r13, r15);
        return;
    L27:
        if (com.applovin.impl.sdk.t.a() == false) goto L29;
        this.b.b("MediationService", "Skip collecting signal for not-initialized adapter: " + r12.g());
    L29:
        r0 = new MaxErrorImpl("Adapter not initialized yet");
        goto L36
    L31:
        if (com.applovin.impl.sdk.t.a() == false) goto L34;
        r3 = this.b;
        r4 = new StringBuilder();
        r5 = "Collecting signal for adapter: ";
        goto L33
    L15:
        r2 = this.a.p0();
        goto L16
    L39:
        throw new IllegalArgumentException("No callback specified");
    L41:
        throw new IllegalArgumentException("No context specified");
    L43:
        throw new IllegalArgumentException("No spec specified");
    }

    public void destroyAd(MaxAd r4) {
        if ((r4 instanceof be) == true) goto L6;
        return;
    L6:
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.b.d("MediationService", "Destroying " + r4);
    L8:
        be r5 = (be) r4;
        g r0 = r5.z();
        if (r0 == null) goto L11;
        r0.a();
        r5.s();
    L11:
        this.a.h().c(r5.Q());
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return (JSONObject) this.d.getAndSet(null);
    }

    public void loadAd(String r11, @Nullable String r12, MaxAdFormat r13, d.b r14, Map<String, Object> r15, Map<String, Object> r16, Context r17, com.applovin.impl.mediation.ads.a.InterfaceC0128a r18) {
        if (TextUtils.isEmpty(r11) == true) goto L52;
        if (r17 == null) goto L50;
        if (r18 == null) goto L48;
        if (TextUtils.isEmpty(this.a.Q()) == false) goto L10;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Mediation provider is null. Please set AppLovin SDK mediation provider via AppLovinSdk.getInstance(context).setMediationProvider()");
    L10:
        if (this.a.y0() == true) goto L12;
        com.applovin.impl.sdk.t.j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
    L12:
        List<String> r1 = null;
        if (this.a.C0().get() == false) goto L16;
        r1 = this.a.g0().getInitializationAdUnitIds();
    L18:
        boolean r3 = r11.startsWith("test_mode");
        if (r1 != null) goto L21;
    L35:
        this.a.c();
        if (r11.length() == 16) goto L42;
        if (r3 == true) goto L42;
        if (this.a.d0().startsWith("05TMD") == true) goto L42;
        com.applovin.impl.sdk.t.h("MediationService", "Please double-check the ad unit " + r11 + " for " + r13.getLabel() + " : " + Log.getStackTraceString(new Throwable("")));
    L42:
        if (this.a.a(r13) == false) goto L45;
        com.applovin.impl.sdk.t.h("MediationService", "Ad load failed due to disabled ad format " + r13.getLabel());
        bc.a(r18, r11, new MaxErrorImpl(-1, "Disabled ad format " + r13.getLabel()));
        return;
    L45:
        this.a.V0();
        bc.a(r18, r11, true);
        this.a.M().a(r11, r12, r13, r14, r15, r16, r17, r18);
        return;
    L21:
        if (r1.size() <= 0) goto L35;
        if (r1.contains(r11) == true) goto L35;
        if (r3 == true) goto L35;
        if (zp.c(this.a) == false) goto L34;
        String r2 = "Ad Unit ID " + r11 + " has not been initialized. When you use selective init, any ad units that you do not explicitly specify are excluded from serving ads for the current session. For more information visit our docs: https://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow";
        if (((Boolean) this.a.a(oj.p6)).booleanValue() == true) goto L33;
        if (com.applovin.impl.sdk.t.a() == false) goto L34;
        this.b.b("MediationService", r2);
        goto L34
    L33:
        throw new RuntimeException(r2);
    L34:
        HashMap<String, String> r6 = CollectionUtils.hashMap("ad_unit_id", r11);
        this.a.B().a(com.applovin.impl.sdk.o.b.l, "uninitialized_ad_unit_id", r6, "uninitialized_ad_unit_id" + r11);
        goto L35
    L16:
        if (this.a.I() == null) goto L18;
        r1 = this.a.I().getAdUnitIds();
        goto L18
    L48:
        throw new IllegalArgumentException("No listener specified");
    L50:
        throw new IllegalArgumentException("No context specified");
    L52:
        throw new IllegalArgumentException("No Ad Unit ID specified");
    }

    public void loadThirdPartyMediatedAd(String r9, be r10, Activity r11, com.applovin.impl.mediation.ads.a.InterfaceC0128a r12) {
        if (r10 == null) goto L12;
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.b.a("MediationService", "Loading " + r10 + "...");
    L6:
        this.a.o().b(r10, "WILL_LOAD");
        g r2 = this.a.O().a(r10);
        if (r2 == null) goto L9;
        MaxAdapterParametersImpl r4 = MaxAdapterParametersImpl.a(r10);
        this.a.N().a(r10, r11);
        be r5 = r10.a(r2);
        r2.a(r9, r5);
        r5.b0();
        r2.a(r9, r4, r5, r11, new b(this, r5, r12));
        return;
    L9:
        String r13 = "Failed to load " + r10 + ": adapter not loaded";
        com.applovin.impl.sdk.t.h("MediationService", r13);
        b(r10, new MaxErrorImpl(MaxErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED, r13), r12);
        return;
    L12:
        throw new IllegalArgumentException("No mediated ad specified");
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r2, @Nullable Map<String, Object> r3) {
        if ("com.applovin.render_process_gone".equals(r2.getAction()) == false) goto L8;
        Object r4 = this.a.E().a();
        if ((r4 instanceof be) == false) goto L9;
        MaxAdapterError r5 = MaxAdapterError.WEBVIEW_ERROR;
        a(r5, (be) r4, true);
        return;
    L9:
        return;
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError r2, be r3) {
        a(r2, r3, false);
    }

    public void processAdapterInitializationPostback(ke r3, long r4, MaxAdapter.InitializationStatus r6, String r7) {
        HashMap r0 = new HashMap(2);
        r0.put("{INIT_STATUS}", String.valueOf(r6.getCode()));
        r0.put("{INIT_TIME_MS}", String.valueOf(r4));
        a("minit", r0, new MaxErrorImpl(r7), r3);
    }

    public void processCallbackAdImpressionPostback(be r4, com.applovin.impl.mediation.ads.a.InterfaceC0128a r5) {
        if (r4.O().endsWith("cimp") == false) goto L5;
        this.a.o().b(r4);
        bc.a(r5, r4);
    L5:
        HashMap r6 = new HashMap(1);
        String r0 = StringUtils.emptyIfNull(this.a.t0().c());
        if (((Boolean) this.a.a(oj.R3)).booleanValue() == true) goto L9;
        r0 = "";
    L9:
        r6.put("{CUID}", r0);
        a("mcimp", r6, r4);
    }

    public void processRawAdImpression(be r8, com.applovin.impl.mediation.ads.a.InterfaceC0128a r9) {
        this.a.o().b(r8, "WILL_DISPLAY");
        if (r8.O().endsWith("mimp") == false) goto L6;
        this.a.o().b(r8);
        bc.a(r9, r8);
    L6:
        if (((Boolean) this.a.a(oj.M4)).booleanValue() == false) goto L8;
        this.a.T().a(re.d, se.a(r8), Long.valueOf(System.currentTimeMillis() - this.a.J()));
    L8:
        HashMap r10 = new HashMap(2);
        if ((r8 instanceof de) == false) goto L11;
        r10.put("{TIME_TO_SHOW_MS}", String.valueOf(((de) r8).i0()));
    L11:
        String r0 = StringUtils.emptyIfNull(this.a.t0().c());
        if (((Boolean) this.a.a(oj.R3)).booleanValue() == true) goto L15;
        r0 = "";
    L15:
        r10.put("{CUID}", r0);
        a("mimp", r10, r8);
    }

    public void processViewabilityAdImpressionPostback(ie r3, long r4, com.applovin.impl.mediation.ads.a.InterfaceC0128a r6) {
        if (r3.O().endsWith("vimp") == false) goto L5;
        this.a.o().b(r3);
        bc.a(r6, r3);
    L5:
        HashMap r7 = new HashMap(3);
        r7.put("{VIEWABILITY_FLAGS}", String.valueOf(r4));
        r7.put("{USED_VIEWABILITY_TIMER}", String.valueOf(r3.j0()));
        String r5 = StringUtils.emptyIfNull(this.a.t0().c());
        if (((Boolean) this.a.a(oj.R3)).booleanValue() == true) goto L9;
        r5 = "";
    L9:
        r7.put("{CUID}", r5);
        a("mvimp", r7, r3);
    }

    public void processWaterfallInfoPostback(String r10, MaxAdFormat r11, MaxAdWaterfallInfoImpl r12, long r13, long r15) {
        if (CollectionUtils.isEmpty(r12.getPostbackUrls()) == false) goto L5;
        return;
    L5:
        HashMap r5 = new HashMap(8);
        CollectionUtils.putStringIfValid("mcode", r12.getMCode(), r5);
        CollectionUtils.putStringIfValid("ad_unit_id", r10, r5);
        CollectionUtils.putStringIfValid("ad_format", r11.getLabel(), r5);
        CollectionUtils.putStringIfValid("name", r12.getName(), r5);
        CollectionUtils.putLongIfValid("request_latency_ms", Long.valueOf(r15), r5);
        CollectionUtils.putLongIfValid("request_start_timestamp_ms", Long.valueOf(r13), r5);
        CollectionUtils.putLongIfValid("wf_latency_ms", Long.valueOf(r12.getLatencyMillis()), r5);
        List<MaxNetworkResponseInfo> r0 = r12.getNetworkResponses();
        ArrayList r2 = new ArrayList(r0.size());
        Iterator<MaxNetworkResponseInfo> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        MaxNetworkResponseInfo r3 = r1.next();
        MaxMediatedNetworkInfo r4 = r3.getMediatedNetwork();
        HashMap r6 = new HashMap(5);
        CollectionUtils.putStringIfValid("bcode", ((MaxNetworkResponseInfoImpl) r3).getBCode(), r6);
        r6.put("name", r4.getName());
        CollectionUtils.putLongIfValid("latency_ms", Long.valueOf(r3.getLatencyMillis()), r6);
        r6.put("load_state", Integer.valueOf(r3.getAdLoadState().ordinal()));
        MaxErrorImpl r7 = (MaxErrorImpl) r3.getError();
        if (r7 == null) goto L11;
        HashMap r8 = new HashMap(4);
        r8.put("error_code", Integer.valueOf(r7.getCode()));
        r8.put("error_message", r7.getMessage());
        r8.put("third_party_sdk_error_code", Integer.valueOf(r7.getMediatedNetworkErrorCode()));
        r8.put("third_party_sdk_error_message", r7.getMediatedNetworkErrorMessage());
        r6.put("error_info", r8);
    L11:
        r2.add(r6);
        goto L7
    L12:
        r5.put("ads_info", r2);
        a("mwf_info", r12.getPostbackUrls(), Collections.EMPTY_MAP, r5, null, null, false);
    }

    public void setCustomPostBodyData(JSONObject r2) {
        this.d.set(r2);
    }

    public void showFullscreenAd(final de r10, final Activity r11, final com.applovin.impl.mediation.ads.a.InterfaceC0128a r12) {
        if (r10 == null) goto L15;
        if (r11 == null) goto L5;
    L9:
        this.a.E().a(true);
        final g r5 = b(r10);
        long r0 = r10.k0();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.b.d("MediationService", "Showing ad " + r10.getAdUnitId() + " with delay of " + r0 + "ms...");
    L12:
        AppLovinSdkUtils.runOnUiThreadDelayed(new i(this, r10, r5, r11, r12), r0);
        return;
    L5:
        if (MaxAdFormat.APP_OPEN == r10.getFormat()) goto L9;
        throw new IllegalArgumentException("No activity specified");
    L15:
        throw new IllegalArgumentException("No ad specified");
    }

    public void showFullscreenAd(final de r13, final ViewGroup r14, final Lifecycle r15, final Activity r16, final com.applovin.impl.mediation.ads.a.InterfaceC0128a r17) {
        if (r13 == null) goto L13;
        if (r16 == null) goto L11;
        this.a.E().a(true);
        final g r3 = b(r13);
        long r9 = r13.k0();
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.b.d("MediationService", "Showing ad " + r13.getAdUnitId() + " with delay of " + r9 + "ms...");
    L8:
        AppLovinSdkUtils.runOnUiThreadDelayed(new j(this, r13, r3, r14, r15, r16, r17), r9);
        return;
    L11:
        throw new IllegalArgumentException("No activity specified");
    L13:
        throw new IllegalArgumentException("No ad specified");
    }
}
