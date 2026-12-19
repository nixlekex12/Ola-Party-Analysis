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
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vm extends xl {
    private static final AtomicBoolean z = null;
    private final String h;
    private final MaxAdFormat i;
    private final JSONObject j;
    private final com.applovin.impl.mediation.ads.a.InterfaceC0128a k;
    private final WeakReference l;
    private final String m;
    private final Queue n;
    private final Object o;
    private final Queue p;
    private final Object q;
    private final int r;
    private long s;
    private final List t;
    private final AtomicBoolean u;
    private final AtomicBoolean v;
    private final AtomicBoolean w;
    private be x;
    private ho y;

    static /* synthetic */ class a {
    }

    private class b extends xl {
        private final String h;
        private final long i;
        private final be j;
        private final c k;
        private final int l;
        final /* synthetic */ vm m;

        class a extends je {
            final /* synthetic */ b b;

            a(b r1, com.applovin.impl.mediation.ads.a.InterfaceC0128a r2) {
                this.b = r1;
                super(r2);
            }

            private /* synthetic */ void a() {
                vm r0 = this.b.m;
                vm.b(r0, vm.e(r0));
            }

            public static /* synthetic */ void a(a r0) {
                r0.a();
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String r11, MaxError r12) {
                long r7 = SystemClock.elapsedRealtime() - b.j(this.b);
                b.g(this.b);
                if (com.applovin.impl.sdk.t.a() == false) goto L5;
                b.h(this.b).a(b.b(this.b), "Ad (" + b.c(this.b) + ") failed to load in " + r7 + "ms for " + vm.i(this.b.m) + " ad unit " + r11 + " with error: " + r12);
            L5:
                b.a(this.b, "failed to load ad: " + r12.getCode());
                b r13 = this.b;
                vm.a(r13.m, b.i(r13), MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, r7, r12);
                if (vm.f(this.b.m).get() == false) goto L9;
                return;
            L9:
                if (vm.e(this.b.m) == null) goto L14;
                b r14 = this.b;
                if (b.a(this.b, vm.b(r14.m, b.e(r14))) == false) goto L14;
                vm r15 = this.b.m;
                vm.b(r15, vm.e(r15));
                return;
            L14:
                b r16 = this.b;
                if ((!vm.c(r16.m, b.e(r16))) == true) goto L17;
                return;
            L17:
                if (vm.b(this.b.m).get() == true) goto L19;
                return;
            L19:
                if (vm.c(this.b.m).get() == false) goto L24;
                vm.a(this.b.m, new MaxErrorImpl(MaxErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                return;
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd r10) {
                b.a(this.b, "loaded ad");
                be r11 = (be) r10;
                long r5 = SystemClock.elapsedRealtime() - b.j(this.b);
                b.a(this.b);
                if (com.applovin.impl.sdk.t.a() == false) goto L5;
                b.d(this.b).a(b.b(this.b), "Ad (" + b.c(this.b) + ") loaded in " + r5 + "ms for " + vm.i(this.b.m) + " ad unit " + vm.g(this.b.m));
            L5:
                vm.a(this.b.m, r11, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, r5, null);
                b r0 = this.b;
                vm.a(r0.m, b.e(r0));
                if (c.a != b.e(this.b)) goto L8;
                boolean r1 = vm.b(this.b.m).get();
                long r2 = r11.R();
            L9:
                if (r1 == true) goto L19;
                if (r2 == 0) goto L19;
                vm.a(this.b.m, r11);
                if (r2 >= 0) goto L16;
                return;
            L16:
                b r12 = this.b;
                vm.a(r12.m, ho.a(r2, b.f(r12), new q80(this)));
                return;
            L19:
                if (b.a(this.b, r11) == false) goto L21;
                be r3 = r11;
                r11 = vm.e(this.b.m);
            L22:
                vm.a(this.b.m, r11, r3);
                return;
            L21:
                r3 = vm.e(this.b.m);
                goto L22
            L8:
                r1 = vm.c(this.b.m).get();
                r2 = r11.D();
                goto L9
            }
        }

        private b(vm r3, be r4, c r5) {
            this.m = r3;
            super(vm.a(r3), vm.d(r3), vm.g(r3));
            this.h = this.b + ":" + r5;
            this.i = SystemClock.elapsedRealtime();
            this.j = r4;
            this.k = r5;
            this.l = r4.I() + 1;
        }

        /* synthetic */ b(vm r1, be r2, c r3, a r4) {
            this(r1, r2, r3);
        }

        static /* synthetic */ com.applovin.impl.sdk.t a(b r0) {
            return r0.c;
        }

        static /* synthetic */ void a(b r0, String r1) {
            r0.b(r1);
        }

        static /* synthetic */ boolean a(b r0, be r1) {
            return r0.b(r1);
        }

        static /* synthetic */ String b(b r0) {
            return r0.h;
        }

        private void b(String r1) {
        }

        private boolean b(be r10) {
            if (vm.e(this.m) != null) goto L6;
            return false;
        L6:
            if (r10 != null) goto L8;
            return true;
        L8:
            double r2 = vm.e(this.m).M();
            double r4 = r10.M();
            if (r2 < 0.0d) goto L18;
            if (r4 < 0.0d) goto L18;
            if (r2 <= r4) goto L21;
            return true;
        L21:
            return false;
        L18:
            if (vm.e(this.m).I() >= r10.I()) goto L22;
            return true;
        L22:
            return false;
        }

        static /* synthetic */ int c(b r0) {
            return r0.l;
        }

        static /* synthetic */ com.applovin.impl.sdk.t d(b r0) {
            return r0.c;
        }

        static /* synthetic */ c e(b r0) {
            return r0.k;
        }

        static /* synthetic */ com.applovin.impl.sdk.k f(b r0) {
            return r0.a;
        }

        static /* synthetic */ com.applovin.impl.sdk.t g(b r0) {
            return r0.c;
        }

        static /* synthetic */ com.applovin.impl.sdk.t h(b r0) {
            return r0.c;
        }

        static /* synthetic */ be i(b r0) {
            return r0.j;
        }

        static /* synthetic */ long j(b r2) {
            return r2.i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.a(this.h, "Loading ad " + this.l + " of " + vm.h(this.m) + " from " + this.j.c() + " for " + vm.i(this.m) + " ad unit " + vm.g(this.m));
        L5:
            b("started to load ad");
            Context r0 = (Context) vm.j(this.m).get();
            if ((r0 instanceof Activity) == false) goto L8;
            Activity r1 = (Activity) r0;
        L9:
            this.a.S().loadThirdPartyMediatedAd(vm.g(this.m), this.j, r1, new a(this, vm.k(this.m)));
            return;
        L8:
            r1 = this.a.p0();
            goto L9
        }
    }

    private static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        private static final /* synthetic */ c[] c = null;

        static {
            a = new c("BIDDING", 0);
            b = new c("TAG", 1);
            c = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) c.clone();
        }
    }

    static {
        z = new AtomicBoolean();
    }

    public vm(String r2, MaxAdFormat r3, Map r4, JSONObject r5, Context r6, com.applovin.impl.sdk.k r7, com.applovin.impl.mediation.ads.a.InterfaceC0128a r8) {
        super("TaskProcessMediationWaterfallV2", r7, r2);
        this.n = new LinkedList();
        this.o = new Object();
        this.p = new LinkedList();
        this.q = new Object();
        this.u = new AtomicBoolean();
        this.v = new AtomicBoolean();
        this.w = new AtomicBoolean();
        this.h = r2;
        this.i = r3;
        this.j = r5;
        this.k = r8;
        this.l = new WeakReference(r6);
        this.m = JsonUtils.getString(r5, "mCode", "");
        JSONArray r9 = JsonUtils.getJSONArray(r5, "ads", new JSONArray());
        int r10 = 0;
    L4:
        if (r10 >= r9.length()) goto L10;
        be r11 = be.a(r10, r4, JsonUtils.getJSONObject(r9, r10, null), r5, r7);
        if (r11.W() == false) goto L8;
        Queue r12 = this.p;
    L9:
        r12.add(r11);
        r10 = r10 + 1;
        goto L4
    L8:
        r12 = this.n;
        goto L9
    L10:
        int r13 = this.n.size() + this.p.size();
        this.r = r13;
        this.t = new ArrayList(r13);
    }

    private be a(c r2) {
        return a(r2, false);
    }

    private be a(c r2, boolean r3) {
        if (r2 != c.a) goto L15;
        Object r4 = this.q;
        monitor-enter(r4);
        if (r3 == false) goto L8;
        Object r5 = this.p.peek();     // Catch: Throwable -> L12
    L9:
        be r6 = (be) r5;     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return r6;
    L8:
        r5 = this.p.poll();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L15:
        Object r7 = this.o;
        monitor-enter(r7);
        if (r3 == false) goto L19;
        Object r8 = this.n.peek();     // Catch: Throwable -> L23
    L20:
        be r9 = (be) r8;     // Catch: Throwable -> L23
        monitor-exit(r7);     // Catch: Throwable -> L23
        return r9;
    L19:
        r8 = this.n.poll();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ be a(vm r0, be r1) {
        r0.x = r1;
        return r1;
    }

    static /* synthetic */ ho a(vm r0, ho r1) {
        r0.y = r1;
        return r1;
    }

    static /* synthetic */ String a(vm r0) {
        return r0.b;
    }

    private void a(be r11, be r12) {
        if (this.w.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        f();
        g();
        this.a.V().a(r11, r12);
        long r6 = SystemClock.elapsedRealtime() - this.s;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.d(this.b, "Waterfall loaded in " + r6 + "ms from " + r11.c() + " for " + this.i + " ad unit " + this.h);
    L8:
        r11.a(new MaxAdWaterfallInfoImpl(r11, r6, this.t, this.m));
        bc.f(this.k, r11);
    }

    private void a(be r11, MaxNetworkResponseInfo.AdLoadState r12, long r13, MaxError r15) {
        boolean r4 = r11.W();
        MaxNetworkResponseInfoImpl r9 = new MaxNetworkResponseInfoImpl(r12, new MaxMediatedNetworkInfoImpl(ve.b(r11.b(), this.a)), r11.E(), r4, r13, r11.A(), r15);
        this.t.add(r9);
    }

    static /* synthetic */ void a(vm r0, be r1, be r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(vm r0, be r1, MaxNetworkResponseInfo.AdLoadState r2, long r3, MaxError r5) {
        r0.a(r1, r2, r3, r5);
    }

    static /* synthetic */ void a(vm r0, c r1) {
        r0.b(r1);
    }

    static /* synthetic */ void a(vm r0, MaxError r1) {
        r0.a(r1);
    }

    private void a(MaxError r14) {
        int r1 = 0;
        if (this.w.compareAndSet(false, true) == true) goto L6;
        return;
    L6:
        if (r14.getCode() != 204) goto L10;
        ba r0 = this.a.F();
        aa r2 = aa.u;
    L8:
        r0.c(r2);
        ArrayList r3 = new ArrayList(this.t.size());
        Iterator r4 = this.t.iterator();
    L15:
        if (r4.hasNext() == false) goto L20;
        MaxNetworkResponseInfo r5 = (MaxNetworkResponseInfo) r4.next();
        if (r5.getAdLoadState() != MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) goto L15;
        r3.add(r5);
        goto L15
    L20:
        if (r3.size() <= 0) goto L26;
        StringBuilder r6 = new StringBuilder("======FAILED AD LOADS======");
    L22:
        r6.append("\n");
        if (r1 >= r3.size()) goto L25;
        MaxNetworkResponseInfo r7 = (MaxNetworkResponseInfo) r3.get(r1);
        r1 = r1 + 1;
        r6.append(r1);
        r6.append(") ");
        r6.append(r7.getMediatedNetwork().getName());
        r6.append("\n");
        r6.append("..code: ");
        r6.append(r7.getError().getCode());
        r6.append("\n");
        r6.append("..message: ");
        r6.append(r7.getError().getMessage());
        goto L22
    L25:
        ((MaxErrorImpl) r14).setAdLoadFailureInfo(r6.toString());
    L26:
        long r8 = SystemClock.elapsedRealtime() - this.s;
        if (com.applovin.impl.sdk.t.a() == false) goto L29;
        this.c.d(this.b, "Waterfall failed in " + r8 + "ms for " + this.i + " ad unit " + this.h + " with error: " + r14);
    L29:
        ((MaxErrorImpl) r14).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.j, "waterfall_name", ""), JsonUtils.getString(this.j, "waterfall_test_name", ""), r8, this.t, JsonUtils.optList(JsonUtils.getJSONArray(this.j, "mwf_info_urls", null), Collections.EMPTY_LIST), this.m));
        bc.a(this.k, this.h, r14);
        return;
    L10:
        if (r14.getCode() != (-5001)) goto L12;
        r0 = this.a.F();
        r2 = aa.v;
        goto L8
    L12:
        r0 = this.a.F();
        r2 = aa.w;
        goto L8
    }

    private void a(Queue r8) {
        Iterator r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        a((be) r9.next(), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1, null);
        goto L4
    }

    static /* synthetic */ be b(vm r0, c r1) {
        return r0.c(r1);
    }

    static /* synthetic */ AtomicBoolean b(vm r0) {
        return r0.v;
    }

    private void b(be r2) {
        a(r2, null);
    }

    private void b(c r4) {
        if (c.a != r4) goto L7;
        AtomicBoolean r5 = this.u;
    L5:
        r5.compareAndSet(false, true);
        return;
    L7:
        if (c.b != r4) goto L10;
        r5 = this.v;
        goto L5
    }

    static /* synthetic */ void b(vm r0, be r1) {
        r0.b(r1);
    }

    private /* synthetic */ void b(MaxError r1) {
        a(r1);
    }

    private be c(c r2) {
        return a(r2, true);
    }

    static /* synthetic */ AtomicBoolean c(vm r0) {
        return r0.u;
    }

    static /* synthetic */ boolean c(vm r0, c r1) {
        return r0.d(r1);
    }

    static /* synthetic */ com.applovin.impl.sdk.k d(vm r0) {
        return r0.a;
    }

    private boolean d(c r4) {
        be r0 = a(r4);
        if (r0 != null) goto L6;
        b(r4);
        return false;
    L6:
        b r1 = new b(this, r0, r4, null);
        this.a.l0().a(r1, sm.b.c);
        return true;
    }

    static /* synthetic */ be e(vm r0) {
        return r0.x;
    }

    private /* synthetic */ void e() {
        zp.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.a.p0());
    }

    public static /* synthetic */ void e(vm r0, MaxError r1) {
        r0.b(r1);
    }

    static /* synthetic */ AtomicBoolean f(vm r0) {
        return r0.w;
    }

    private void f() {
        ho r0 = this.y;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a();
        this.y = null;
    }

    static /* synthetic */ String g(vm r0) {
        return r0.h;
    }

    private void g() {
        a(this.n);
        a(this.p);
    }

    static /* synthetic */ int h(vm r0) {
        return r0.r;
    }

    static /* synthetic */ MaxAdFormat i(vm r0) {
        return r0.i;
    }

    static /* synthetic */ WeakReference j(vm r0) {
        return r0.l;
    }

    static /* synthetic */ com.applovin.impl.mediation.ads.a.InterfaceC0128a k(vm r0) {
        return r0.k;
    }

    public static /* synthetic */ void l(vm r0) {
        r0.e();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.s = SystemClock.elapsedRealtime();
        if (this.j.optBoolean("is_testing", false) == false) goto L10;
        if (this.a.n0().c() == true) goto L10;
        if (z.compareAndSet(false, true) == false) goto L10;
        AppLovinSdkUtils.runOnUiThread(new o80(this));
    L10:
        if (this.r != 0) goto L31;
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.c.k(this.b, "No ads were returned from the server for " + this.i.getLabel() + " ad unit " + this.h);
    L14:
        zp.a(this.h, this.i, this.j, this.a);
        JSONObject r0 = JsonUtils.getJSONObject(this.j, "settings", new JSONObject());
        long r4 = JsonUtils.getLong(r0, "alfdcs", 0);
        if (ve.a(this.j, this.h, this.a) == false) goto L21;
        final MaxErrorImpl r6 = new MaxErrorImpl(-5603, "Ad Unit ID " + this.h + " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://developers.applovin.com/en/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created");
        if (zp.c(this.a) == false) goto L23;
        if (((Boolean) this.a.a(oj.o6)).booleanValue() == false) goto L23;
        r4 = 0;
    L23:
        if (r4 <= 0) goto L28;
        long r1 = TimeUnit.SECONDS.toMillis(r4);
        Runnable r3 = new p80(this, r6);
        if (JsonUtils.getBoolean(r0, "alfdcs_iba", Boolean.FALSE).booleanValue() == false) goto L27;
        w1.a(r1, this.a, r3);
        return;
    L27:
        AppLovinSdkUtils.runOnUiThreadDelayed(r3, r1);
        return;
    L28:
        a(r6);
        return;
    L21:
        r6 = new MaxErrorImpl(MaxErrorCodes.NO_FILL, "MAX returned no eligible ads from any mediated networks for this app/device");
        goto L23
    L31:
        if (com.applovin.impl.sdk.t.a() == false) goto L33;
        this.c.a(this.b, "Starting waterfall for " + this.i.getLabel() + " ad unit " + this.h + " with " + this.r + " ad(s)...");
    L33:
        d(c.b);
        d(c.a);
    }
}
