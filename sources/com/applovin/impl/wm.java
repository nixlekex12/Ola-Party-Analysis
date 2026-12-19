package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class wm extends xl {
    private static final AtomicBoolean q = null;
    private final String h;
    private final MaxAdFormat i;
    private final JSONObject j;
    private final List k;
    private final com.applovin.impl.mediation.ads.a.InterfaceC0128a l;
    private final WeakReference m;
    private final String n;
    private long o;
    private final List p;

    private class a extends xl {
        private final long h;
        private final int i;
        private final be j;
        private final List k;
        final /* synthetic */ wm l;

        /* JADX INFO: renamed from: com.applovin.impl.wm$a$a, reason: collision with other inner class name */
        class C0146a extends je {
            final /* synthetic */ a b;

            C0146a(a r1, com.applovin.impl.mediation.ads.a.InterfaceC0128a r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String r11, MaxError r12) {
                long r7 = SystemClock.elapsedRealtime() - a.i(this.b);
                a.d(this.b);
                if (com.applovin.impl.sdk.t.a() == false) goto L5;
                a.f(this.b).a(a.e(this.b), "Ad failed to load in " + r7 + " ms for " + wm.e(this.b.l).getLabel() + " ad unit " + wm.c(this.b.l) + " with error: " + r12);
            L5:
                a.a(this.b, "failed to load ad: " + r12.getCode());
                a r4 = this.b;
                a.a(r4, a.g(r4), MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, r7, r12);
                if (a.b(this.b) >= (a.c(this.b).size() - 1)) goto L8;
                a r13 = this.b;
                a.h(this.b).l0().a(new a(r13.l, a.b(r13) + 1, a.c(this.b)), sm.b.c);
                return;
            L8:
                wm.a(this.b.l, new MaxErrorImpl(MaxErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd r11) {
                a.a(this.b, "loaded ad");
                long r7 = SystemClock.elapsedRealtime() - a.i(this.b);
                a.j(this.b);
                if (com.applovin.impl.sdk.t.a() == false) goto L5;
                a.a(this.b).a(a.k(this.b), "Ad loaded in " + r7 + "ms for " + wm.e(this.b.l).getLabel() + " ad unit " + wm.c(this.b.l));
            L5:
                be r12 = (be) r11;
                a.a(this.b, r12, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, r7, null);
                int r0 = a.b(this.b);
            L6:
                r0 = r0 + 1;
                if (r0 >= a.c(this.b).size()) goto L9;
                a r2 = this.b;
                a.a(r2, (be) a.c(r2).get(r0), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1, null);
                goto L6
            L9:
                wm.a(this.b.l, r12);
            }
        }

        a(wm r3, int r4, List r5) {
            this.l = r3;
            super(wm.a(r3), wm.b(r3), wm.c(r3));
            this.h = SystemClock.elapsedRealtime();
            this.i = r4;
            this.j = (be) r5.get(r4);
            this.k = r5;
        }

        static /* synthetic */ com.applovin.impl.sdk.t a(a r0) {
            return r0.c;
        }

        private void a(be r11, MaxNetworkResponseInfo.AdLoadState r12, long r13, MaxError r15) {
            boolean r4 = r11.W();
            MaxNetworkResponseInfoImpl r9 = new MaxNetworkResponseInfoImpl(r12, new MaxMediatedNetworkInfoImpl(ve.b(r11.b(), this.a)), r11.E(), r4, r13, r11.A(), r15);
            wm.d(this.l).add(r9);
        }

        static /* synthetic */ void a(a r0, be r1, MaxNetworkResponseInfo.AdLoadState r2, long r3, MaxError r5) {
            r0.a(r1, r2, r3, r5);
        }

        static /* synthetic */ void a(a r0, String r1) {
            r0.b(r1);
        }

        static /* synthetic */ int b(a r0) {
            return r0.i;
        }

        private void b(String r1) {
        }

        static /* synthetic */ List c(a r0) {
            return r0.k;
        }

        static /* synthetic */ com.applovin.impl.sdk.t d(a r0) {
            return r0.c;
        }

        static /* synthetic */ String e(a r0) {
            return r0.b;
        }

        static /* synthetic */ com.applovin.impl.sdk.t f(a r0) {
            return r0.c;
        }

        static /* synthetic */ be g(a r0) {
            return r0.j;
        }

        static /* synthetic */ com.applovin.impl.sdk.k h(a r0) {
            return r0.a;
        }

        static /* synthetic */ long i(a r2) {
            return r2.h;
        }

        static /* synthetic */ com.applovin.impl.sdk.t j(a r0) {
            return r0.c;
        }

        static /* synthetic */ String k(a r0) {
            return r0.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.a(this.b, "Loading ad " + (this.i + 1) + " of " + this.k.size() + " from " + this.j.c() + " for " + wm.e(this.l).getLabel() + " ad unit " + wm.c(this.l));
        L5:
            b("started to load ad");
            Context r0 = (Context) wm.f(this.l).get();
            if ((r0 instanceof Activity) == false) goto L8;
            Activity r1 = (Activity) r0;
        L9:
            this.a.S().loadThirdPartyMediatedAd(wm.c(this.l), this.j, r1, new C0146a(this, wm.g(this.l)));
            return;
        L8:
            r1 = this.a.p0();
            goto L9
        }
    }

    static {
        q = new AtomicBoolean();
    }

    wm(String r2, MaxAdFormat r3, Map r4, JSONObject r5, Context r6, com.applovin.impl.sdk.k r7, com.applovin.impl.mediation.ads.a.InterfaceC0128a r8) {
        super("TaskProcessMediationWaterfall", r7, r2);
        this.h = r2;
        this.i = r3;
        this.j = r5;
        this.l = r8;
        this.m = new WeakReference(r6);
        this.n = JsonUtils.getString(r5, "mcode", "");
        JSONArray r9 = JsonUtils.getJSONArray(r5, "ads", new JSONArray());
        this.k = new ArrayList(r9.length());
        int r10 = 0;
    L4:
        if (r10 >= r9.length()) goto L6;
        JSONObject r11 = JsonUtils.getJSONObject(r9, r10, null);
        this.k.add(be.a(r10, r4, r11, r5, r7));
        r10 = r10 + 1;
        goto L4
    L6:
        this.p = new ArrayList(this.k.size());
    }

    static /* synthetic */ String a(wm r0) {
        return r0.b;
    }

    static /* synthetic */ void a(wm r0, be r1) {
        r0.b(r1);
    }

    static /* synthetic */ void a(wm r0, MaxError r1) {
        r0.a(r1);
    }

    private void a(MaxError r14) {
        if (r14.getCode() != 204) goto L7;
        ba r0 = this.a.F();
        aa r1 = aa.u;
    L5:
        r0.c(r1);
        ArrayList r2 = new ArrayList(this.p.size());
        Iterator r3 = this.p.iterator();
    L12:
        if (r3.hasNext() == false) goto L17;
        MaxNetworkResponseInfo r4 = (MaxNetworkResponseInfo) r3.next();
        if (r4.getAdLoadState() != MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) goto L12;
        r2.add(r4);
        goto L12
    L17:
        if (r2.size() <= 0) goto L23;
        StringBuilder r5 = new StringBuilder("======FAILED AD LOADS======");
        r5.append("\n");
        int r6 = 0;
    L20:
        if (r6 >= r2.size()) goto L22;
        MaxNetworkResponseInfo r7 = (MaxNetworkResponseInfo) r2.get(r6);
        r6 = r6 + 1;
        r5.append(r6);
        r5.append(") ");
        r5.append(r7.getMediatedNetwork().getName());
        r5.append("\n");
        r5.append("..code: ");
        r5.append(r7.getError().getCode());
        r5.append("\n");
        r5.append("..message: ");
        r5.append(r7.getError().getMessage());
        r5.append("\n");
        goto L20
    L22:
        ((MaxErrorImpl) r14).setAdLoadFailureInfo(r5.toString());
    L23:
        long r8 = SystemClock.elapsedRealtime() - this.o;
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        this.c.d(this.b, "Waterfall failed in " + r8 + "ms for " + this.i.getLabel() + " ad unit " + this.h + " with error: " + r14);
    L26:
        ((MaxErrorImpl) r14).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.j, "waterfall_name", ""), JsonUtils.getString(this.j, "waterfall_test_name", ""), r8, this.p, JsonUtils.optList(JsonUtils.getJSONArray(this.j, "mwf_info_urls", null), Collections.EMPTY_LIST), this.n));
        bc.a(this.l, this.h, r14);
        return;
    L7:
        if (r14.getCode() != (-5001)) goto L9;
        r0 = this.a.F();
        r1 = aa.v;
        goto L5
    L9:
        r0 = this.a.F();
        r1 = aa.w;
        goto L5
    }

    static /* synthetic */ com.applovin.impl.sdk.k b(wm r0) {
        return r0.a;
    }

    private void b(be r11) {
        this.a.V().b(r11);
        long r6 = SystemClock.elapsedRealtime() - this.o;
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d(this.b, "Waterfall loaded in " + r6 + "ms from " + r11.c() + " for " + this.i.getLabel() + " ad unit " + this.h);
    L5:
        r11.a(new MaxAdWaterfallInfoImpl(r11, r6, this.p, this.n));
        bc.f(this.l, r11);
    }

    private /* synthetic */ void b(MaxError r1) {
        a(r1);
    }

    static /* synthetic */ String c(wm r0) {
        return r0.h;
    }

    static /* synthetic */ List d(wm r0) {
        return r0.p;
    }

    static /* synthetic */ MaxAdFormat e(wm r0) {
        return r0.i;
    }

    private /* synthetic */ void e() {
        zp.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.a.p0());
    }

    static /* synthetic */ WeakReference f(wm r0) {
        return r0.m;
    }

    static /* synthetic */ com.applovin.impl.mediation.ads.a.InterfaceC0128a g(wm r0) {
        return r0.l;
    }

    public static /* synthetic */ void h(wm r0) {
        r0.e();
    }

    public static /* synthetic */ void i(wm r0, MaxError r1) {
        r0.b(r1);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.o = SystemClock.elapsedRealtime();
        if (this.j.optBoolean("is_testing", false) == false) goto L10;
        if (this.a.n0().c() == true) goto L10;
        if (q.compareAndSet(false, true) == false) goto L10;
        AppLovinSdkUtils.runOnUiThread(new g90(this));
    L10:
        if (this.k.size() <= 0) goto L16;
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.c.a(this.b, "Starting waterfall for " + this.i.getLabel() + " ad unit " + this.h + " with " + this.k.size() + " ad(s)...");
    L14:
        this.a.l0().a(new a(this, 0, this.k));
        return;
    L16:
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.k(this.b, "No ads were returned from the server for " + this.i.getLabel() + " ad unit " + this.h);
    L18:
        zp.a(this.h, this.i, this.j, this.a);
        JSONObject r0 = JsonUtils.getJSONObject(this.j, "settings", new JSONObject());
        long r4 = JsonUtils.getLong(r0, "alfdcs", 0);
        if (ve.a(this.j, this.h, this.a) == false) goto L25;
        final MaxErrorImpl r6 = new MaxErrorImpl(-5603, "Ad Unit ID " + this.h + " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://developers.applovin.com/en/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created");
        if (zp.c(this.a) == false) goto L27;
        if (((Boolean) this.a.a(oj.o6)).booleanValue() == false) goto L27;
        r4 = 0;
    L27:
        if (r4 <= 0) goto L32;
        long r1 = TimeUnit.SECONDS.toMillis(r4);
        Runnable r3 = new h90(this, r6);
        if (JsonUtils.getBoolean(r0, "alfdcs_iba", Boolean.FALSE).booleanValue() == false) goto L31;
        w1.a(r1, this.a, r3);
        return;
    L31:
        AppLovinSdkUtils.runOnUiThreadDelayed(r3, r1);
        return;
    L32:
        a(r6);
        return;
    L25:
        r6 = new MaxErrorImpl(MaxErrorCodes.NO_FILL, "MAX returned no eligible ads from any mediated networks for this app/device");
        goto L27
    }
}
