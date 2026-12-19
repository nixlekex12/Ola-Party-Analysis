package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.bc;
import com.applovin.impl.be;
import com.applovin.impl.em;
import com.applovin.impl.km;
import com.applovin.impl.oj;
import com.applovin.impl.qe;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private final com.applovin.impl.sdk.k a;
    private final Map b;
    private final Object c;
    private final Map d;
    private final Object e;
    private final Map f;
    private final Object g;

    class a implements em.b {
        final /* synthetic */ long a;
        final /* synthetic */ Map b;
        final /* synthetic */ String c;
        final /* synthetic */ MaxAdFormat d;
        final /* synthetic */ Map e;
        final /* synthetic */ Map f;
        final /* synthetic */ Context g;
        final /* synthetic */ com.applovin.impl.mediation.ads.a.InterfaceC0128a h;
        final /* synthetic */ d i;

        a(d r1, long r2, Map r4, String r5, MaxAdFormat r6, Map r7, Map r8, Context r9, com.applovin.impl.mediation.ads.a.InterfaceC0128a r10) {
            this.i = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
            this.g = r9;
            this.h = r10;
        }

        @Override // com.applovin.impl.em.b
        public void a(JSONArray r14) {
            long r0 = SystemClock.elapsedRealtime() - this.a;
            this.b.put("sct_ms", Long.valueOf(r0));
            this.b.put("calfc", Integer.valueOf(this.i.b(this.c)));
            km r1 = new km(this.c, this.d, this.e, this.f, this.b, r14, this.g, d.a(this.i), this.h);
            if (((Boolean) d.a(this.i).a(qe.J7)).booleanValue() == false) goto L5;
            d.a(this.i).l0().a(r1, sm.b.c);
            return;
        L5:
            d.a(this.i).l0().a(r1);
        }
    }

    public static final enum b extends Enum {
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;
        private static final /* synthetic */ b[] i = null;
        private final String a;

        static {
            b = new b("PUBLISHER_INITIATED", 0, "publisher_initiated");
            c = new b("SEQUENTIAL_OR_PRECACHE", 1, "sequential_or_precache");
            d = new b("REFRESH", 2, "refresh");
            f = new b("EXPONENTIAL_RETRY", 3, "exponential_retry");
            g = new b("EXPIRED", 4, "expired");
            h = new b("NATIVE_AD_PLACER", 5, "native_ad_placer");
            i = a();
        }

        private b(String r1, int r2, String r3) {
            super(r1, r2);
            this.a = r3;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{b, c, d, f, g, h};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) i.clone();
        }

        public String b() {
            return this.a;
        }
    }

    private static class c implements com.applovin.impl.mediation.ads.a.InterfaceC0128a {
        private final com.applovin.impl.sdk.k a;
        private final WeakReference b;
        private final d c;
        private final C0129d d;
        private final MaxAdFormat f;
        private final Map g;
        private final Map h;
        private final Map i;
        private final int j;
        private long k;
        private long l;

        private c(Map r2, Map r3, Map r4, C0129d r5, MaxAdFormat r6, long r7, long r9, d r11, com.applovin.impl.sdk.k r12, Context r13) {
            this.a = r12;
            this.b = new WeakReference(r13);
            this.c = r11;
            this.d = r5;
            this.f = r6;
            this.h = r3;
            this.g = r2;
            this.i = r4;
            this.k = r7;
            this.l = r9;
            if (CollectionUtils.getBoolean(r3, "disable_auto_retries") == false) goto L7;
            int r8 = -1;
        L5:
            this.j = r8;
            return;
        L7:
            if (r6.isAdViewAd() == true) goto L9;
        L11:
            r8 = ((Integer) r12.a(qe.x7)).intValue();
            goto L5
        L9:
            if (CollectionUtils.getBoolean(r3, "auto_refresh_stopped") == false) goto L11;
            r8 = Math.min(2, ((Integer) r12.a(qe.x7)).intValue());
            goto L5
        }

        /* synthetic */ c(Map r1, Map r2, Map r3, C0129d r4, MaxAdFormat r5, long r6, long r8, d r10, com.applovin.impl.sdk.k r11, Context r12, a r13) {
            this(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12);
        }

        private /* synthetic */ void a(int r9, String r10) {
            this.h.put("retry_delay_sec", Integer.valueOf(r9));
            this.h.put("retry_attempt", Integer.valueOf(C0129d.e(this.d)));
            Context r11 = (Context) this.b.get();
            if (r11 != null) goto L6;
            r11 = com.applovin.impl.sdk.k.k();
        L6:
            Context r6 = r11;
            this.i.put("art", b.f.b());
            this.i.put("era", Integer.valueOf(C0129d.e(this.d)));
            this.l = System.currentTimeMillis();
            d.a(this.c, r10, this.f, this.g, this.h, this.i, r6, this);
        }

        public static /* synthetic */ void a(c r0, int r1, String r2) {
            r0.a(r1, r2);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd r1) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd r1, MaxError r2) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd r1) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd r4) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + r4);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String r13, MaxError r14) {
            this.c.c(r13);
            if (((Boolean) this.a.a(qe.z7)).booleanValue() == true) goto L5;
        L10:
            long r0 = SystemClock.elapsedRealtime() - this.k;
            MaxAdWaterfallInfoImpl r7 = (MaxAdWaterfallInfoImpl) r14.getWaterfall();
            if (r7 == null) goto L14;
            this.a.S().processWaterfallInfoPostback(r13, this.f, r7, this.l, r0);
        L14:
            if (r14.getCode() == (-5603)) goto L16;
        L20:
            boolean r2 = false;
        L22:
            if (this.a.a(qe.y7, this.f) == true) goto L24;
        L28:
            C0129d.a(this.d, 0);
            C0129d.b(this.d).set(false);
            if (C0129d.c(this.d) == null) goto L34;
            MaxErrorImpl r3 = (MaxErrorImpl) r14;
            r3.setLoadTag(C0129d.d(this.d));
            r3.setRequestLatencyMillis(r0);
            bc.a(C0129d.c(this.d), r13, r14);
            C0129d.a(this.d, null);
            return;
        L34:
            return;
        L24:
            if (C0129d.e(this.d) >= this.j) goto L28;
            if (r2 == true) goto L28;
            C0129d.f(this.d);
            final int r15 = (int) Math.pow(2.0d, C0129d.e(this.d));
            AppLovinSdkUtils.runOnUiThreadDelayed(new n(this, r15, r13), TimeUnit.SECONDS.toMillis(r15));
            return;
        L16:
            if (zp.c(this.a) == false) goto L20;
            if (((Boolean) this.a.a(oj.o6)).booleanValue() == false) goto L20;
            r2 = true;
            goto L22
        L5:
            if (C0129d.a(this.d).get() == false) goto L10;
            this.a.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L32;
            this.a.L().a("MediationAdLoadManager", "Ad failed to load but its load state was destroyed");
            return;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd r11) {
            if (((Boolean) this.a.a(qe.z7)).booleanValue() == true) goto L5;
        L11:
            be r0 = (be) r11;
            r0.i(C0129d.d(this.d));
            r0.a(SystemClock.elapsedRealtime() - this.k);
            MaxAdWaterfallInfoImpl r5 = (MaxAdWaterfallInfoImpl) r0.getWaterfall();
            if (r5 == null) goto L14;
            this.a.S().processWaterfallInfoPostback(r0.getAdUnitId(), this.f, r5, this.l, r0.getRequestLatencyMillis());
        L14:
            d.a(this.c, r11.getAdUnitId());
            C0129d.a(this.d, 0);
            if (C0129d.c(this.d) == null) goto L32;
            r0.z().c().a(C0129d.c(this.d));
            C0129d.c(this.d).onAdLoaded(r0);
            if (r0.O().endsWith("load") == false) goto L19;
            C0129d.c(this.d).onAdRevenuePaid(r0);
        L19:
            C0129d.a(this.d, null);
            if (this.a.c(qe.w7).contains(r11.getAdUnitId()) == true) goto L24;
            if (this.a.a(qe.v7, r11.getFormat()) == true) goto L24;
        L33:
            C0129d.b(this.d).set(false);
            return;
        L24:
            if (this.a.n0().c() == true) goto L33;
            if (this.a.n0().d() == true) goto L33;
            Context r1 = (Context) this.b.get();
            if (r1 != null) goto L31;
            r1 = com.applovin.impl.sdk.k.k();
        L31:
            Context r7 = r1;
            this.k = SystemClock.elapsedRealtime();
            this.l = System.currentTimeMillis();
            this.i.put("art", b.c.b());
            d.a(this.c, r11.getAdUnitId(), r11.getFormat(), this.g, this.h, this.i, r7, this);
            return;
        L32:
            d.a(this.c, r0);
            goto L33
        L5:
            if (C0129d.a(this.d).get() == false) goto L11;
            this.a.L();
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            this.a.L().a("MediationAdLoadManager", "Ad loaded but its load state was destroyed");
        L9:
            this.a.S().destroyAd(r11);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String r1) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd r1) {
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.d$d, reason: collision with other inner class name */
    private static class C0129d {
        private final String a;
        private final AtomicBoolean b;
        private final AtomicBoolean c;
        private int d;
        private volatile com.applovin.impl.mediation.ads.a.InterfaceC0128a e;

        private C0129d(String r2) {
            this.b = new AtomicBoolean();
            this.c = new AtomicBoolean();
            this.a = r2;
        }

        /* synthetic */ C0129d(String r1, a r2) {
            this(r1);
        }

        static /* synthetic */ int a(C0129d r0, int r1) {
            r0.d = r1;
            return r1;
        }

        static /* synthetic */ com.applovin.impl.mediation.ads.a.InterfaceC0128a a(C0129d r0, com.applovin.impl.mediation.ads.a.InterfaceC0128a r1) {
            r0.e = r1;
            return r1;
        }

        static /* synthetic */ AtomicBoolean a(C0129d r0) {
            return r0.c;
        }

        static /* synthetic */ AtomicBoolean b(C0129d r0) {
            return r0.b;
        }

        static /* synthetic */ com.applovin.impl.mediation.ads.a.InterfaceC0128a c(C0129d r0) {
            return r0.e;
        }

        static /* synthetic */ String d(C0129d r0) {
            return r0.a;
        }

        static /* synthetic */ int e(C0129d r0) {
            return r0.d;
        }

        static /* synthetic */ int f(C0129d r2) {
            int r0 = r2.d;
            r2.d = r0 + 1;
            return r0;
        }
    }

    public d(com.applovin.impl.sdk.k r3) {
        this.b = new HashMap(4);
        this.c = new Object();
        this.d = new HashMap(4);
        this.e = new Object();
        this.f = new HashMap();
        this.g = new Object();
        this.a = r3;
    }

    private C0129d a(String r4, String r5) {
        Object r0 = this.c;
        monitor-enter(r0);
        String r6 = b(r4, r5);     // Catch: Throwable -> L9
        C0129d r1 = (C0129d) this.b.get(r6);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new C0129d(r5, null);     // Catch: Throwable -> L9
        this.b.put(r6, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(d r0) {
        return r0.a;
    }

    private void a(be r5) {
        Object r0 = this.e;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.d.containsKey(r5.getAdUnitId()) == false) goto L7;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Ad in cache already: " + r5.getAdUnitId());     // Catch: Throwable -> L10
    L7:
        this.d.put(r5.getAdUnitId(), r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    static /* synthetic */ void a(d r0, be r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(d r0, String r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(d r0, String r1, MaxAdFormat r2, Map r3, Map r4, Map r5, Context r6, com.applovin.impl.mediation.ads.a.InterfaceC0128a r7) {
        r0.a(r1, r2, r3, r4, r5, r6, r7);
    }

    private void a(String r6) {
        Object r0 = this.g;
        monitor-enter(r0);
        this.a.L();     // Catch: Throwable -> L10
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.L().a("MediationAdLoadManager", "Clearing ad load failures count for ad unit ID: " + r6);     // Catch: Throwable -> L10
    L7:
        this.f.remove(r6);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void a(String r16, MaxAdFormat r17, Map r18, Map r19, Map r20, Context r21, com.applovin.impl.mediation.ads.a.InterfaceC0128a r22) {
        long r2 = SystemClock.elapsedRealtime();
        em r12 = new em(r16, r17, r18, r21, this.a, new a(this, r2, r20, r16, r17, r18, r19, r21, r22));
        this.a.l0().a(r12, sm.b.c);
    }

    private String b(String r3, String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r3);
        if (r4 == null) goto L5;
        String r5 = "-" + r4;
    L6:
        r0.append(r5);
        return r0.toString();
    L5:
        r5 = "";
        goto L6
    }

    private be e(String r4) {
        Object r0 = this.e;
        monitor-enter(r0);
        be r1 = (be) this.d.get(r4);     // Catch: Throwable -> L7
        this.d.remove(r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(String r18, String r19, MaxAdFormat r20, b r21, Map r22, Map r23, Context r24, com.applovin.impl.mediation.ads.a.InterfaceC0128a r25) {
        if (this.a.n0().d() == false) goto L5;
    L8:
        be r2 = null;
    L9:
        if (r2 == null) goto L13;
        r2.i(r19);
        r2.z().c().a(r25);
        r25.onAdLoaded(r2);
        if (r2.O().endsWith("load") == false) goto L13;
        r25.onAdRevenuePaid(r2);
    L13:
        C0129d r4 = a(r18, r19);
        if (C0129d.b(r4).compareAndSet(false, true) == false) goto L22;
        if (r2 != null) goto L17;
        C0129d.a(r4, r25);
    L17:
        Map r15 = Collections.synchronizedMap(new HashMap());
        r15.put("art", r21.b());
        if (StringUtils.isValidString(r19) == false) goto L20;
        r15.put("alt", r19);
    L20:
        a(r18, r20, r22, r23, r15, r24, new c(r22, r23, r15, r4, r20, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.a, r24, null));
        return;
    L22:
        if (C0129d.c(r4) != null) goto L24;
    L26:
        C0129d.a(r4, r25);
        return;
    L24:
        if (C0129d.c(r4) == r25) goto L26;
        com.applovin.impl.sdk.t.j("MediationAdLoadManager", "Attempting to load ad for same ad unit id (" + r18 + ") while another ad load is already in progress!");
        goto L26
    L5:
        if (zp.f(com.applovin.impl.sdk.k.k()) == true) goto L8;
        r2 = e(r18);
        goto L9
    }

    public int b(String r3) {
        Object r0 = this.g;
        monitor-enter(r0);
        Integer r4 = (Integer) this.f.get(r3);     // Catch: Throwable -> L10
        if (r4 == null) goto L7;
        int r5 = r4.intValue();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r5;
    L7:
        r5 = 0;
    L10:
        th = move-exception;
        throw th;
    }

    public void c(String r6) {
        Object r0 = this.g;
        monitor-enter(r0);
        this.a.L();     // Catch: Throwable -> L13
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.L().a("MediationAdLoadManager", "Incrementing ad load failures count for ad unit ID: " + r6);     // Catch: Throwable -> L13
    L7:
        Integer r1 = (Integer) this.f.get(r6);     // Catch: Throwable -> L13
        if (r1 != null) goto L10;
        r1 = 0;     // Catch: Throwable -> L13
    L10:
        this.f.put(r6, Integer.valueOf(r1.intValue() + 1));     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public void c(String r3, String r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        String r1 = b(r3, r4);     // Catch: Throwable -> L7
        C0129d.a(a(r3, r4)).set(true);     // Catch: Throwable -> L7
        this.b.remove(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean d(String r3) {
        Object r0 = this.e;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.d.get(r3) == null) goto L7;
        boolean r4 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = false;
        goto L8
    }
}
