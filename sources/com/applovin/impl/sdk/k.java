package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.aa;
import com.applovin.impl.b4;
import com.applovin.impl.b5;
import com.applovin.impl.ba;
import com.applovin.impl.bc;
import com.applovin.impl.c4;
import com.applovin.impl.f4;
import com.applovin.impl.g4;
import com.applovin.impl.im;
import com.applovin.impl.ir;
import com.applovin.impl.ke;
import com.applovin.impl.kj;
import com.applovin.impl.kn;
import com.applovin.impl.le;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mg;
import com.applovin.impl.oj;
import com.applovin.impl.pe;
import com.applovin.impl.pj;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.qe;
import com.applovin.impl.qj;
import com.applovin.impl.rm;
import com.applovin.impl.rn;
import com.applovin.impl.rr;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sj;
import com.applovin.impl.sm;
import com.applovin.impl.te;
import com.applovin.impl.th;
import com.applovin.impl.ue;
import com.applovin.impl.w4;
import com.applovin.impl.wf;
import com.applovin.impl.xl;
import com.applovin.impl.xn;
import com.applovin.impl.xp;
import com.applovin.impl.yc;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinTargetingData;
import com.applovin.sdk.AppLovinTermsAndPrivacyPolicyFlowSettings;
import com.applovin.sdk.AppLovinUserSegment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {
    public static k A0;
    protected static Context B0;
    private static final long C0 = 0;
    private static final boolean D0 = false;
    private static volatile com.applovin.impl.q E0;
    private static final Object F0 = null;
    private final AtomicReference A;
    private final AtomicReference B;
    private final AtomicReference C;
    private final AtomicReference D;
    private final AtomicReference E;
    private final AtomicReference F;
    private final AtomicReference G;
    private final AtomicReference H;
    private final AtomicReference I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final AtomicReference f829J;
    private final AtomicReference K;
    private final AtomicReference L;
    private final AtomicReference M;
    private final AtomicReference N;
    private final AtomicReference O;
    private final AtomicReference P;
    private final AtomicReference Q;
    private final AtomicReference R;
    private final AtomicReference S;
    private final AtomicReference T;
    private final AtomicReference U;
    private final AtomicReference V;
    private final AtomicReference W;
    private final AtomicReference X;
    private final AtomicReference Y;
    private final AtomicReference Z;
    private String a;
    private final AtomicReference a0;
    private WeakReference b;
    private final AtomicReference b0;
    private long c;
    private final AtomicReference c0;
    private long d;
    private final AtomicReference d0;
    private final AtomicBoolean e;
    private final AtomicReference e0;
    private AppLovinSdkSettings f;
    private final AtomicReference f0;
    private AppLovinUserSegment g;
    private final AtomicReference g0;
    private AppLovinTargetingData h;
    private List h0;
    private String i;
    private final Object i0;
    private final AtomicReference j;
    private final AtomicBoolean j0;
    private final AtomicReference k;
    private final AtomicBoolean k0;
    private final AtomicReference l;
    private boolean l0;
    private final AtomicReference m;
    private boolean m0;
    private final AtomicReference n;
    private boolean n0;
    private volatile AppLovinSdk o;
    private boolean o0;
    private final t p;
    private boolean p0;
    private final o q;
    private int q0;
    private final AtomicReference r;
    private String r0;
    private final AtomicReference s;
    private AppLovinSdkInitializationConfiguration s0;
    private final AtomicReference t;
    private final Object t0;
    private final AtomicReference u;
    private AppLovinSdkConfiguration u0;
    private final AtomicReference v;
    private AppLovinSdk.SdkInitializationListener v0;
    private final AtomicReference w;
    private AppLovinSdk.SdkInitializationListener w0;
    private final AtomicReference x;
    private final AtomicBoolean x0;
    private final AtomicReference y;
    private final xl y0;
    private final AtomicReference z;
    private final xl z0;

    class a implements f4.c {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.f4.c
        public void a(f4.b r1) {
        }
    }

    class b implements im.b {
        final /* synthetic */ k a;

        class a implements f4.c {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.f4.c
            public void a(f4.b r5) {
                this.a.a.L();
                if (t.a() == false) goto L6;
                this.a.a.L().a("AppLovinSdk", "Unified flow completed with status: " + r5);
            L6:
                if (r5.b() == false) goto L11;
                this.a.a.L();
                if (t.a() == false) goto L10;
                this.a.a.L().a("AppLovinSdk", "Re-initializing SDK with the updated privacy settings...");
            L10:
                this.a.a.S0();
                this.a.a.P0();
                return;
            L11:
                k.a(this.a.a, "Initializing SDK in MAX environment...");
            }
        }

        b(k r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.im.b
        public void a(JSONObject r7) {
            if (r7 != null) goto L5;
        L7:
            boolean r2 = false;
        L8:
            k.a(this.a, r7);
            e.b(this.a);
            c4.a(r7, r2, this.a);
            Boolean r3 = JsonUtils.getBoolean(r7, "smd", Boolean.FALSE);
            int r4 = JsonUtils.getInt(r7, "smd_delay_sec", 2);
            this.a.P().a(r3.booleanValue(), r4);
            k r5 = this.a;
            k.a(r5, k.b(r5, r7));
            if (r2 == false) goto L11;
            List<String> r6 = CollectionUtils.explode(JsonUtils.getString(r7, "eaaui", ""));
            k r8 = this.a;
            k.a(r8, new SdkConfigurationImpl(r6, r8));
        L11:
            this.a.n0().a(r7);
            k.c(this.a, r7);
            bc.b(((Boolean) this.a.a(oj.j6)).booleanValue());
            bc.a(((Boolean) this.a.a(oj.k6)).booleanValue());
            if (this.a.D0() == true) goto L15;
            k.a(this.a, "Initializing SDK in non-MAX environment...");
        L21:
            if (((Boolean) this.a.a(oj.m3)).booleanValue() == false) goto L29;
            if (r2 == true) goto L29;
            if (c4.a(k.k()) == false) goto L29;
            this.a.L();
            if (t.a() == false) goto L28;
            this.a.L().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
        L28:
            k.d(this.a);
            return;
        L29:
            k.e(this.a);
            return;
        L15:
            if (this.a.t().e() != g4.a.c) goto L19;
            Activity r9 = this.a.p0();
            if (k.c(this.a).compareAndSet(false, true) == false) goto L19;
            this.a.t().a();
            this.a.t().b(r9, new a(this));
        L19:
            k.a(this.a, "Initializing SDK in MAX environment...");
            goto L21
        L5:
            if (r7.length() <= 0) goto L7;
            r2 = true;
            goto L8
        }
    }

    class c implements im.b {
        final /* synthetic */ k a;

        c(k r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.im.b
        public void a(JSONObject r2) {
            if (r2 != null) goto L4;
        L6:
            k.b(this.a).set(false);
            k.e(this.a);
            return;
        L4:
            if (r2.length() <= 0) goto L6;
            k.a(this.a, r2);
            goto L6
        }
    }

    class d implements wf.a {
        final /* synthetic */ wf a;
        final /* synthetic */ k b;

        d(k r1, wf r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.wf.a
        public void a() {
            this.b.L();
            if (t.a() == false) goto L5;
            this.b.L().d("AppLovinSdk", "Connected to internet - re-initializing SDK");
        L5:
            Object r0 = k.f(this.b);
            monitor-enter(r0);
        L13:
            th = move-exception;
            throw th;
        L8:
            if (k.a(this.b) == true) goto L10;
            this.b.S0();     // Catch: Throwable -> L13
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L13
            this.a.b(this);
        }

        @Override // com.applovin.impl.wf.a
        public void b() {
        }
    }

    static {
        F0 = new Object();
        C0 = System.currentTimeMillis();
        AppLovinSdkUtils.runOnUiThread(new c1());     // Catch: Throwable -> L5
        boolean r0 = true;
    L6:
        D0 = r0;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public k(Context r5) {
        this.e = new AtomicBoolean();
        this.j = new AtomicReference();
        this.k = new AtomicReference();
        this.l = new AtomicReference();
        this.m = new AtomicReference();
        this.n = new AtomicReference();
        this.p = new t(this);
        this.q = new o(this);
        this.r = new AtomicReference();
        this.s = new AtomicReference();
        this.t = new AtomicReference();
        this.u = new AtomicReference();
        this.v = new AtomicReference();
        this.w = new AtomicReference();
        this.x = new AtomicReference();
        this.y = new AtomicReference();
        this.z = new AtomicReference();
        this.A = new AtomicReference();
        this.B = new AtomicReference();
        this.C = new AtomicReference();
        this.D = new AtomicReference();
        this.E = new AtomicReference();
        this.F = new AtomicReference();
        this.G = new AtomicReference();
        this.H = new AtomicReference();
        this.I = new AtomicReference();
        this.f829J = new AtomicReference();
        this.K = new AtomicReference();
        this.L = new AtomicReference();
        this.M = new AtomicReference();
        this.N = new AtomicReference();
        this.O = new AtomicReference();
        this.P = new AtomicReference();
        this.Q = new AtomicReference();
        this.R = new AtomicReference();
        this.S = new AtomicReference();
        this.T = new AtomicReference();
        this.U = new AtomicReference();
        this.V = new AtomicReference();
        this.W = new AtomicReference();
        this.X = new AtomicReference();
        this.Y = new AtomicReference();
        this.Z = new AtomicReference();
        this.a0 = new AtomicReference();
        this.b0 = new AtomicReference();
        this.c0 = new AtomicReference();
        this.d0 = new AtomicReference();
        this.e0 = new AtomicReference();
        this.f0 = new AtomicReference();
        this.g0 = new AtomicReference();
        this.i0 = new Object();
        this.j0 = new AtomicBoolean(true);
        this.k0 = new AtomicBoolean();
        this.l0 = false;
        this.m0 = false;
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.q0 = 0;
        this.t0 = new Object();
        this.u0 = new SdkConfigurationImpl(null, this);
        this.x0 = new AtomicBoolean(false);
        this.y0 = new kn(this, true, "scheduleAdLoadIntegrationError", new w0(this));
        this.z0 = new kn(this, true, "sdkInit", new x0(this));
        this.f = new AppLovinSdkSettings(r5);
        this.c = System.currentTimeMillis();
        this.l0 = true;
        if (B0() == false) goto L13;
        B0 = r5.getApplicationContext();
        if ((r5 instanceof Activity) == false) goto L8;
        this.b = new WeakReference((Activity) r5);
    L8:
        if (A0 != null) goto L10;
        A0 = this;
        return;
    L10:
        t.h("AppLovinSdk", "Multiple SDK instances detected");
        return;
    L13:
        throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://developers.applovin.com/en/android/overview/integration");
    }

    public static boolean B0() {
        return D0;
    }

    private /* synthetic */ void F0() {
        if (l0().d() == false) goto L5;
        return;
    L5:
        L();
        if (t.a() == false) goto L8;
        L().a("AppLovinSdk", "Timing out adapters init...");
    L8:
        l0().e();
        M0();
    }

    private /* synthetic */ void G0() {
        sm r0 = l0();
        int r2 = this.q0 + 1;
        this.q0 = r2;
        r0.a(new im(r2, this, new c(this)), sm.b.a);
    }

    private /* synthetic */ void H0() {
        if (D0() == false) goto L6;
        r.b(this);
        return;
    }

    private /* synthetic */ void I0() {
        Object r0 = this.i0;
        monitor-enter(r0);
        boolean r1 = c4.a(k());     // Catch: Throwable -> L28
        if (((Boolean) a(oj.n3)).booleanValue() == false) goto L7;
        if (r1 == true) goto L7;
    L9:
        if (((Boolean) a(oj.m3)).booleanValue() == false) goto L16;
        if (r1 == true) goto L16;
        L();     // Catch: Throwable -> L28
        if (t.a() == false) goto L14;
        L().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");     // Catch: Throwable -> L28
    L14:
        T0();     // Catch: Throwable -> L28
    L16:
        if (t().e() == g4.a.b) goto L18;
    L26:
        monitor-exit(r0);     // Catch: Throwable -> L28
        return;
    L18:
        if (D0() == false) goto L23;
        L();     // Catch: Throwable -> L28
        if (t.a() == false) goto L22;
        L().a("AppLovinSdk", "MAX mediation detected... Generating consent flow...");     // Catch: Throwable -> L28
    L22:
        t().a();     // Catch: Throwable -> L28
        t().b(p0(), new a(this));     // Catch: Throwable -> L28
        goto L26
    L23:
        L();     // Catch: Throwable -> L28
        if (t.a() == false) goto L26;
        L().a("AppLovinSdk", "non-MAX mediation detected, mediation provider is: " + this.i);     // Catch: Throwable -> L28
    L7:
        S0();     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void J0() {
        Object r0 = this.t0;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.s0 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.y0.run();
    }

    private /* synthetic */ void K0() {
        Object r0 = this.t0;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.s0 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.x0.set(true);
        this.z0.run();
    }

    private /* synthetic */ void L0() {
        c(qj.I);
    }

    private w N0() {
        if (th.f(B0) == false) goto L12;
        return new w(this);
    L6:
        th = move-exception;
        t.b("AppLovinSdk", "Failed to initialize Privacy Sandbox Service", th);
        return null;
    L12:
        return null;
    }

    private void O0() {
        Long r0 = (Long) a(oj.v3);
        if (r0.longValue() >= 0) goto L6;
        return;
    L6:
        if (this.e.compareAndSet(false, true) == true) goto L8;
        return;
    L8:
        ir.a(r0.longValue(), false, this, new b1(this));
    }

    private void Q0() {
        Context r0 = B0;
        t r1 = L();
        sj r2 = i0();
        f4 r3 = t();
        a(r0);
        f0();
        h();
        l();
        X();
        N().a(MaxAdapter.InitializationStatus.INITIALIZING);
        NativeCrashReporter.a(this);
        if (TextUtils.isEmpty(this.a) == false) goto L6;
        t.h("AppLovinSdk", "Unable to find AppLovin SDK key. Please add  meta-data android:name=\"applovin.sdk.key\" android:value=\"YOUR_SDK_KEY_HERE\" into AndroidManifest.xml.");
        t.h("AppLovinSdk", "Called with an invalid SDK key from: " + Log.getStackTraceString(new Throwable("")));
    L6:
        if (this.a.length() == 86) goto L11;
        if (zp.c(this) == false) goto L11;
        t.h("AppLovinSdk", "Please double-check that you entered your SDK key correctly (" + this.a + ") : " + Log.getStackTraceString(new Throwable("")));
    L11:
        if ("HSrCHRtOan6wp2kwOIGJC1RDtuSrF2mWVbio2aBcMHX9KF3iTJ1lLSzCKP1ZSo5yNolPNw1kCTtWpxELFF4ah1".equalsIgnoreCase(this.a) == false) goto L18;
        t.h("AppLovinSdk", "Cross Promo SDK has been deprecated and is no longer supported");
        if (zp.c(this) == true) goto L16;
        return;
    L16:
        throw new RuntimeException("Cross Promo SDK has been deprecated and is no longer supported");
    L18:
        if (zp.i() == false) goto L21;
        t.h("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
    L21:
        if (zp.b(this) == true) goto L24;
        t.h("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
    L24:
        if (zp.k(r0) == false) goto L26;
        this.f.setVerboseLogging(true);
    L26:
        h0().a(oj.l, Boolean.valueOf(this.f.isVerboseLoggingEnabled()));
        SharedPreferences r4 = PreferenceManager.getDefaultSharedPreferences(r0);
        qj r5 = qj.c;
        if (TextUtils.isEmpty((String) r2.a(r5, null, r4)) == false) goto L29;
        this.n0 = true;
        String r8 = Boolean.toString(true);
    L30:
        r2.b(r5, r8, r4);
        qj r6 = qj.d;
        if (((Boolean) r2.a(r6, Boolean.FALSE)).booleanValue() == false) goto L37;
        if (t.a() == false) goto L35;
        r1.a("AppLovinSdk", "Initializing SDK for non-maiden launch");
    L35:
        this.o0 = true;
    L40:
        qj r7 = qj.e;
        String r9 = (String) r2.a(r7, null);
        if (StringUtils.isValidString(r9) == true) goto L43;
    L44:
        r2.b(r7, AppLovinSdk.VERSION);
        return;
    L43:
        if (AppLovinSdk.VERSION_CODE > zp.f(r9)) goto L44;
        return;
    L37:
        if (t.a() == false) goto L39;
        r1.a("AppLovinSdk", "Initializing SDK for maiden launch");
    L39:
        r2.b(r6, Boolean.TRUE);
        r2.b(qj.o, Boolean.valueOf(r3.k()));
        goto L40
    L29:
        r8 = Boolean.toString(false);
        goto L30
    }

    private Map R() {
        return JsonUtils.toStringMap(new JSONObject((String) a(oj.s4)));
    L5:
        return Collections.emptyMap();
    }

    private void R0() {
        Q0();
        if (this.f.isExceptionHandlerEnabled() == true) goto L5;
    L7:
        int r0 = StringUtils.parseInt(this.f.getExtraParameters().get("initialization_delay_ms"), ((Integer) a(oj.r4)).intValue());
        sm r1 = l0();
        kn r2 = new kn(this, true, "scheduleAdLoadIntegrationErrorAuto", new f1(this));
        sm.b r3 = sm.b.a;
        long r5 = r0;
        r1.a(r2, r3, r5);
        l0().a(new kn(this, true, "scheduleSdkInit", new g1(this)), r3, r5);
        return;
    L5:
        if (((Boolean) a(oj.y)).booleanValue() == false) goto L7;
        AppLovinExceptionHandler.shared().addSdk(this);
        AppLovinExceptionHandler.shared().enable();
        goto L7
    }

    private void T0() {
        wf r0 = X();
        r0.a(new d(this, r0));
    }

    public static com.applovin.impl.q a(Context r2) {
        if (E0 != null) goto L15;
        Object r0 = F0;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (E0 != null) goto L9;
        E0 = new com.applovin.impl.q(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return E0;
    }

    static /* synthetic */ AppLovinSdkConfiguration a(k r0, AppLovinSdkConfiguration r1) {
        r0.u0 = r1;
        return r1;
    }

    public static String a(int r1) {
        return a(r1, null);
    }

    public static String a(int r1, List r2) {
        String r3 = k().getResources().getString(r1);
        if (r2 != null) goto L5;
        return r3;
    L5:
        return String.format(r3, r2.toArray());
    }

    public static String a(String r1) {
        return a(r1, null);
    }

    public static String a(String r3, List r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "";
    L6:
        Context r0 = k();
        return a(r0.getResources().getIdentifier(r3, "string", r0.getPackageName()), r4);
    }

    static /* synthetic */ List a(k r0, List r1) {
        r0.h0 = r1;
        return r1;
    }

    private List a(JSONObject r3) {
        List r4 = Arrays.asList(JsonUtils.getString(r3, "eaf", "").split(","));
        ArrayList r0 = new ArrayList(r4.size());
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        MaxAdFormat r1 = MaxAdFormat.formatFromString((String) r5.next());
        if (r1 == null) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    public static /* synthetic */ void a(k r0, AppLovinSdk.SdkInitializationListener r1) {
        r0.d(r1);
    }

    static /* synthetic */ void a(k r0, String r1) {
        r0.d(r1);
    }

    static /* synthetic */ void a(k r0, JSONObject r1) {
        r0.c(r1);
    }

    private /* synthetic */ void a(AppLovinSdkInitializationConfiguration r1) {
        b(r1);
    }

    static /* synthetic */ boolean a(k r0) {
        return r0.l0;
    }

    static /* synthetic */ List b(k r0, JSONObject r1) {
        return r0.a(r1);
    }

    static /* synthetic */ AtomicBoolean b(k r0) {
        return r0.e;
    }

    public static void b(Context r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        B0 = r0.getApplicationContext();
    }

    private /* synthetic */ void b(AppLovinSdk.SdkInitializationListener r2) {
        r2.onSdkInitialized(this.u0);
    }

    private void b(AppLovinSdkInitializationConfiguration r4) {
        Q0();
        this.f.attachAppLovinSdk(this);
        String r0 = r4.getPluginVersion();
        if (r0 == null) goto L6;
        t.g("AppLovinSdk", "Setting plugin version: " + r0);
        h0().a(oj.U3, r0);
    L6:
        if (r4.isExceptionHandlerEnabled() == true) goto L8;
    L10:
        sm r5 = l0();
        xl r1 = this.y0;
        sm.b r2 = sm.b.a;
        r5.a(r1, r2);
        l0().a(this.z0, r2);
        return;
    L8:
        if (((Boolean) a(oj.y)).booleanValue() == false) goto L10;
        AppLovinExceptionHandler.shared().addSdk(this);
        AppLovinExceptionHandler.shared().enable();
        goto L10
    }

    private /* synthetic */ void b(String r3) {
        h0().a(oj.U3, r3);
    }

    private void b(JSONObject r3) {
        Iterator r4 = JsonUtils.getList(r3, "error_messages", Collections.emptyList()).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        t.h("AppLovinSdk", (String) r4.next());
        goto L4
    }

    static /* synthetic */ AtomicBoolean c(k r0) {
        return r0.k0;
    }

    static /* synthetic */ void c(k r0, JSONObject r1) {
        r0.b(r1);
    }

    private /* synthetic */ void c(AppLovinSdk.SdkInitializationListener r2) {
        r2.onSdkInitialized(this.u0);
    }

    private /* synthetic */ void c(String r2) {
        t0().a(r2);
    }

    private void c(JSONObject r3) {
        this.d = System.currentTimeMillis();
        c4.c(r3, this);
        c4.b(r3, this);
        c4.a(r3, this);
        le.f(r3, this);
        le.d(r3, this);
        le.e(r3, this);
        le.a(r3);
    }

    private void d() {
        sm r0 = l0();
        int r2 = this.q0 + 1;
        this.q0 = r2;
        r0.a(new im(r2, this, new b(this)), sm.b.a);
    }

    static /* synthetic */ void d(k r0) {
        r0.T0();
    }

    private /* synthetic */ void d(AppLovinSdk.SdkInitializationListener r4) {
        L();
        if (t.a() == false) goto L5;
        L().a("AppLovinSdk", "Calling back publisher's initialization completion handler...");
    L5:
        r4.onSdkInitialized(this.u0);
    }

    private void d(String r3) {
        L();
        if (t.a() == false) goto L5;
        L().a("AppLovinSdk", r3);
    L5:
        rm r4 = new rm(this);
        l0().a(r4);
    }

    static /* synthetic */ void e(k r0) {
        r0.O0();
    }

    static /* synthetic */ Object f(k r0) {
        return r0.i0;
    }

    public static /* synthetic */ void g(k r0) {
        r0.L0();
    }

    public static /* synthetic */ void h(k r0) {
        r0.K0();
    }

    public static /* synthetic */ void i(k r0, AppLovinSdk.SdkInitializationListener r1) {
        r0.c(r1);
    }

    public static long j() {
        return C0;
    }

    public static /* synthetic */ void j(k r0) {
        r0.F0();
    }

    public static Context k() {
        return B0;
    }

    public static /* synthetic */ void k(k r0, AppLovinSdk.SdkInitializationListener r1) {
        r0.b(r1);
    }

    public static /* synthetic */ void l(k r0, AppLovinSdkInitializationConfiguration r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void m(k r0, String r1) {
        r0.b(r1);
    }

    public static /* synthetic */ void n(k r0) {
        r0.J0();
    }

    public static /* synthetic */ void o(k r0) {
        r0.I0();
    }

    public static /* synthetic */ void p(k r0) {
        r0.R0();
    }

    public static /* synthetic */ void q(k r0) {
        r0.G0();
    }

    public static /* synthetic */ void r(k r0, String r1) {
        r0.c(r1);
    }

    public static /* synthetic */ void s(k r0) {
        r0.H0();
    }

    public String A() {
        return this.r0;
    }

    public boolean A0() {
        Object r0 = this.i0;
        monitor-enter(r0);
        boolean r1 = this.l0;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public o B() {
        return this.q;
    }

    public EventServiceImpl C() {
        Object r0 = this.l.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.l;
        monitor-enter(r1);
        r0 = this.l.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new EventServiceImpl(this);     // Catch: Throwable -> L11
        this.l.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.l) goto L18;
        r0 = null;
    L18:
        return (EventServiceImpl) r0;
    }

    public AtomicBoolean C0() {
        return this.x0;
    }

    public p D() {
        Object r0 = this.G.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.G;
        monitor-enter(r1);
        r0 = this.G.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new p(this);     // Catch: Throwable -> L11
        this.G.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.G) goto L18;
        r0 = null;
    L18:
        return (p) r0;
    }

    public boolean D0() {
        return StringUtils.containsIgnoreCase(Q(), "max");
    }

    public q E() {
        Object r0 = this.I.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.I;
        monitor-enter(r1);
        r0 = this.I.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new q(this);     // Catch: Throwable -> L11
        this.I.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.I) goto L18;
        r0 = null;
    L18:
        return (q) r0;
    }

    public boolean E0() {
        return zp.a("com.unity3d.player.UnityPlayerActivity");
    }

    public ba F() {
        Object r0 = this.u.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.u;
        monitor-enter(r1);
        r0 = this.u.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new ba(this);     // Catch: Throwable -> L11
        this.u.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.u) goto L18;
        r0 = null;
    L18:
        return (ba) r0;
    }

    public yc G() {
        Object r0 = this.b0.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.b0;
        monitor-enter(r1);
        r0 = this.b0.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new yc(this);     // Catch: Throwable -> L11
        this.b0.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.b0) goto L18;
        r0 = null;
    L18:
        return (yc) r0;
    }

    public Activity H() {
        WeakReference r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return (Activity) r0.get();
    }

    public AppLovinSdkInitializationConfiguration I() {
        return this.s0;
    }

    public long J() {
        return this.c;
    }

    public s K() {
        Object r0 = this.S.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.S;
        monitor-enter(r1);
        r0 = this.S.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new s(this);     // Catch: Throwable -> L11
        this.S.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.S) goto L18;
        r0 = null;
    L18:
        return (s) r0;
    }

    public t L() {
        return this.p;
    }

    public com.applovin.impl.mediation.d M() {
        Object r0 = this.f0.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.f0;
        monitor-enter(r1);
        r0 = this.f0.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new com.applovin.impl.mediation.d(this);     // Catch: Throwable -> L11
        this.f0.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.f0) goto L18;
        r0 = null;
    L18:
        return (com.applovin.impl.mediation.d) r0;
    }

    public void M0() {
        if (t().j() == true) goto L5;
    L7:
        final AppLovinSdk.SdkInitializationListener r0 = this.v0;
        if (r0 != null) goto L10;
        return;
    L10:
        if (y0() == false) goto L13;
        this.v0 = null;
        this.w0 = null;
        N().a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
    L19:
        long r1 = Math.max(0, ((Long) a(oj.w)).longValue());
        AppLovinSdkUtils.runOnUiThreadDelayed(new t0(this, r0), r1);
        return;
    L13:
        if (this.w0 != r0) goto L15;
        return;
    L15:
        N().a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
        if (((Boolean) a(oj.v)).booleanValue() == false) goto L18;
        this.v0 = null;
        goto L19
    L18:
        this.w0 = r0;
        goto L19
    L5:
        if (t().e() != g4.a.c) goto L7;
    }

    public com.applovin.impl.mediation.e N() {
        Object r0 = this.Z.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.Z;
        monitor-enter(r1);
        r0 = this.Z.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new com.applovin.impl.mediation.e(this);     // Catch: Throwable -> L11
        this.Z.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.Z) goto L18;
        r0 = null;
    L18:
        return (com.applovin.impl.mediation.e) r0;
    }

    public com.applovin.impl.mediation.f O() {
        Object r0 = this.Y.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.Y;
        monitor-enter(r1);
        r0 = this.Y.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new com.applovin.impl.mediation.f(this);     // Catch: Throwable -> L11
        this.Y.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.Y) goto L18;
        r0 = null;
    L18:
        return (com.applovin.impl.mediation.f) r0;
    }

    public pe P() {
        Object r0 = this.d0.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.d0;
        monitor-enter(r1);
        r0 = this.d0.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new pe(this);     // Catch: Throwable -> L11
        this.d0.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.d0) goto L18;
        r0 = null;
    L18:
        return (pe) r0;
    }

    public void P0() {
        o().a();
    }

    public String Q() {
        String r0 = (String) a(qj.I);
        if (StringUtils.isValidString(r0) == false) goto L6;
        return r0;
    L6:
        return this.i;
    }

    public MediationServiceImpl S() {
        Object r0 = this.a0.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.a0;
        monitor-enter(r1);
        r0 = this.a0.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new MediationServiceImpl(this);     // Catch: Throwable -> L11
        this.a0.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.a0) goto L18;
        r0 = null;
    L18:
        return (MediationServiceImpl) r0;
    }

    public void S0() {
        Object r0 = this.i0;
        monitor-enter(r0);
        this.l0 = true;     // Catch: Throwable -> L8
        l0().f();     // Catch: Throwable -> L8
        d();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public te T() {
        Object r0 = this.v.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.v;
        monitor-enter(r1);
        r0 = this.v.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new te(this);     // Catch: Throwable -> L11
        this.v.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.v) goto L18;
        r0 = null;
    L18:
        return (te) r0;
    }

    public ue U() {
        Object r0 = this.c0.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.c0;
        monitor-enter(r1);
        r0 = this.c0.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new ue();     // Catch: Throwable -> L11
        this.c0.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.c0) goto L18;
        r0 = null;
    L18:
        return (ue) r0;
    }

    public void U0() {
        t.h("AppLovinSdk", "Resetting SDK state...");
        ba r0 = F();
        aa r1 = aa.l;
        long r2 = r0.b(r1);
        h0().a();
        h0().e();
        F().a();
        F().b(r1, r2 + 1);
        if (this.j0.compareAndSet(true, false) == false) goto L5;
        S0();
        return;
    L5:
        this.j0.set(true);
    }

    public u V() {
        Object r0 = this.e0.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.e0;
        monitor-enter(r1);
        r0 = this.e0.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new u(this);     // Catch: Throwable -> L11
        this.e0.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.e0) goto L18;
        r0 = null;
    L18:
        return (u) r0;
    }

    public void V0() {
        if (StringUtils.isValidString(this.r0) == true) goto L8;
        this.r0 = "max";
        L();
        if (t.a() == false) goto L9;
        L().a("AppLovinSdk", "Detected mediation provider: MAX");
        return;
    L9:
        return;
    }

    public AppLovinNativeAdService W() {
        Object r0 = this.k.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.k;
        monitor-enter(r1);
        r0 = this.k.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new AppLovinNativeAdService(this);     // Catch: Throwable -> L11
        this.k.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.k) goto L18;
        r0 = null;
    L18:
        return (AppLovinNativeAdService) r0;
    }

    public void W0() {
        v().n();
    }

    public wf X() {
        Object r0 = this.K.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.K;
        monitor-enter(r1);
        r0 = this.K.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new wf(k());     // Catch: Throwable -> L11
        this.K.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.K) goto L18;
        r0 = null;
    L18:
        return (wf) r0;
    }

    public void X0() {
        a(null);
    }

    public mg Y() {
        Object r0 = this.R.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.R;
        monitor-enter(r1);
        r0 = this.R.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new mg(this);     // Catch: Throwable -> L11
        this.R.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.R) goto L18;
        r0 = null;
    L18:
        return (mg) r0;
    }

    public com.applovin.impl.sdk.network.b Z() {
        Object r0 = this.W.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.W;
        monitor-enter(r1);
        r0 = this.W.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new com.applovin.impl.sdk.network.b(this);     // Catch: Throwable -> L11
        this.W.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.W) goto L18;
        r0 = null;
    L18:
        return (com.applovin.impl.sdk.network.b) r0;
    }

    public Object a(oj r2) {
        return h0().a(r2);
    }

    public Object a(qj r2) {
        return a(r2, null);
    }

    public Object a(qj r2, Object r3) {
        return i0().a(r2, r3);
    }

    public Object a(qj r2, Object r3, SharedPreferences r4) {
        return i0().a(r2, r3, r4);
    }

    public Object a(String r1, Object r2, Class r3, SharedPreferences r4) {
        return sj.a(r1, r2, r3, r4);
    }

    public void a() {
        String r0 = (String) i0().a(qj.e, null);
        if (StringUtils.isValidString(r0) == true) goto L5;
        return;
    L5:
        if (AppLovinSdk.VERSION_CODE >= zp.f(r0)) goto L9;
        t.h("AppLovinSdk", "Current version (" + AppLovinSdk.VERSION + ") is older than earlier installed version (" + r0 + "), which may cause compatibility issues.");
        return;
    }

    public void a(long r2) {
        s().b(r2);
    }

    public void a(SharedPreferences r2) {
        i0().a(r2);
    }

    public void a(ke r3) {
        if (l0().d() == false) goto L5;
        return;
    L5:
        List r4 = c(qe.G6);
        if (r4.size() > 0) goto L8;
        return;
    L8:
        if (N().a().keySet().containsAll(r4) == false) goto L15;
        L();
        if (t.a() == false) goto L12;
        L().a("AppLovinSdk", "All required adapters initialized");
    L12:
        l0().e();
        M0();
        return;
    }

    public void a(final AppLovinSdk.SdkInitializationListener r2) {
        if (y0() == false) goto L6;
        if (r2 == null) goto L8;
        AppLovinSdkUtils.runOnUiThread(new y0(this, r2));
        return;
    L8:
        return;
    L6:
        this.v0 = r2;
    }

    public void a(AppLovinSdk r1) {
        this.o = r1;
    }

    public void a(final AppLovinSdkInitializationConfiguration r3, final AppLovinSdk.SdkInitializationListener r4) {
        if (this.x0.get() == false) goto L9;
        t.h("AppLovinSdk", "Invalid initialization process. Please initialize the SDK as soon as possible with \"AppLovinSdk#initialize(AppLovinSdkInitializationConfiguration, AppLovinSdk.SdkInitializationListener)\" before accessing any SDK fields or functions");
        B().a(o.b.l, "legacy_init_already");
        if (zp.c(this) == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("Invalid initialization process. Please initialize the SDK as soon as possible with \"AppLovinSdk#initialize(AppLovinSdkInitializationConfiguration, AppLovinSdk.SdkInitializationListener)\" before accessing any SDK fields or functions");
    L9:
        Object r0 = this.t0;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L12:
        if (this.s0 != null) goto L14;
        this.s0 = r3;     // Catch: Throwable -> L24
        this.v0 = r4;     // Catch: Throwable -> L24
        this.a = r3.getSdkKey();     // Catch: Throwable -> L24
        this.i = r3.getMediationProvider();     // Catch: Throwable -> L24
        this.h = r3.getTargetingData();     // Catch: Throwable -> L24
        this.g = r3.getUserSegment();     // Catch: Throwable -> L24
        zp.a(new a1(this, r3));     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L14:
        if (y0() == false) goto L19;
        if (r4 == null) goto L19;
        AppLovinSdkUtils.runOnUiThread(new z0(this, r4));     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L24
    }

    public void a(String r3, AppLovinSdkSettings r4) {
        C0().set(true);
        this.a = r3;
        this.f = r4;
        this.g = new AppLovinUserSegment();
        this.h = new AppLovinTargetingDataImpl();
        zp.a(new u0(this));
    }

    public void a(String r2, Object r3, SharedPreferences.Editor r4) {
        i0().a(r2, r3, r4);
    }

    public void a(Map r2) {
        P().a(r2);
    }

    public void a(boolean r8) {
        Object r0 = this.i0;
        monitor-enter(r0);
        this.l0 = false;     // Catch: Throwable -> L17
        this.m0 = r8;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        if (r8 == true) goto L9;
        return;
    L9:
        List r9 = c(qe.G6);
        if (r9.isEmpty() == false) goto L12;
        l0().e();
        M0();
        return;
    L12:
        Long r1 = (Long) a(qe.H6);
        kn r2 = new kn(this, true, "timeoutInitAdapters", new e1(this));
        L();
        if (t.a() == false) goto L15;
        L().a("AppLovinSdk", "Waiting for required adapters to init: " + r9 + " - timing out in " + r1 + "ms...");
    L15:
        l0().a(r2, sm.b.d, r1.longValue(), true);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public boolean a(oj r1, MaxAdFormat r2) {
        return b(r1).contains(r2);
    }

    public boolean a(MaxAdFormat r2) {
        List r0 = this.h0;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.size() <= 0) goto L9;
        if (this.h0.contains(r2) == true) goto L9;
        return true;
    }

    public PostbackServiceImpl a0() {
        Object r0 = this.V.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.V;
        monitor-enter(r1);
        r0 = this.V.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new PostbackServiceImpl(this);     // Catch: Throwable -> L11
        this.V.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.V) goto L18;
        r0 = null;
    L18:
        return (PostbackServiceImpl) r0;
    }

    public Object b(qj r2) {
        return i0().a(r2);
    }

    public String b() {
        if (StringUtils.isValidString(this.r0) == false) goto L5;
        return null;
    L5:
        ArrayList r2 = new ArrayList();
        Map r4 = R();
        List r5 = c(oj.u4);
        Boolean r6 = (Boolean) a(oj.v4);
        if (r4.isEmpty() == true) goto L8;
    L48:
        StackTraceElement[] r7 = Thread.currentThread().getStackTrace();     // Catch: Throwable -> L35
        Integer r8 = (Integer) a(oj.t4);     // Catch: Throwable -> L35
        int r9 = r7.length;     // Catch: Throwable -> L35
        int r10 = 0;
    L11:
        if (r10 >= r9) goto L37;
        StackTraceElement r11 = r7[r10];     // Catch: Throwable -> L35
        if (r8.intValue() <= 0) goto L37;
        String r12 = r11.getClassName();     // Catch: Throwable -> L35
        Iterator r13 = r5.iterator();     // Catch: Throwable -> L35
    L17:
        if (r13.hasNext() == false) goto L21;
        if (r12.startsWith((String) r13.next()) == false) goto L17;
    L34:
        r10 = r10 + 1;
        goto L11
    L21:
        Iterator r14 = r4.entrySet().iterator();     // Catch: Throwable -> L35
    L23:
        if (r14.hasNext() == false) goto L31;
        Map.Entry r15 = (Map.Entry) r14.next();     // Catch: Throwable -> L35
        if (r12.startsWith((String) r15.getKey()) == false) goto L23;
        this.r0 = (String) r15.getValue();     // Catch: Throwable -> L35
        L();     // Catch: Throwable -> L35
        if (t.a() == false) goto L29;
        L().a("AppLovinSdk", "Detected mediation provider: " + this.r0);     // Catch: Throwable -> L35
    L29:
        return null;
    L31:
        if (r6.booleanValue() == false) goto L33;
        r2.add(r12);     // Catch: Throwable -> L35
    L33:
        r8 = Integer.valueOf(r8.intValue() - 1);     // Catch: Throwable -> L35
    L37:
        this.r0 = "unknown";
        L();
        if (t.a() == false) goto L41;
        L().k("AppLovinSdk", "Unable to detect mediation provider");
    L41:
        if (r2.isEmpty() == false) goto L43;
        return null;
    L43:
        String r1 = StringUtils.join(",", r2);
        if (((Boolean) a(oj.w4)).booleanValue() == false) goto L47;
        B().a(o.b.k, "detectMediationProvider", CollectionUtils.hashMap("details", r1));
        return null;
    L47:
        return r1;
    L35:
        th = move-exception;
        B().a("AppLovinSdk", "detectMediationProvider", th);
        goto L37
    L8:
        if (r6.booleanValue() == true) goto L48;
        return null;
    }

    public List b(oj r2) {
        return h0().b(r2);
    }

    public void b(qj r2, Object r3) {
        i0().b(r2, r3);
    }

    public void b(qj r2, Object r3, SharedPreferences r4) {
        i0().b(r2, r3, r4);
    }

    public w b0() {
        Object r0 = this.A.get();
        if (r0 != null) goto L18;
        AtomicReference r1 = this.A;
        monitor-enter(r1);
        r0 = this.A.get();     // Catch: Throwable -> L14
        if (r0 != null) goto L12;
        r0 = N0();     // Catch: Throwable -> L14
        if (r0 != null) goto L11;
        r0 = this.A;     // Catch: Throwable -> L14
    L11:
        this.A.set(r0);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r1);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L18:
        if (r0 != this.A) goto L21;
        r0 = null;
    L21:
        return (w) r0;
    }

    public List c(oj r2) {
        return h0().c(r2);
    }

    public void c() {
        Object r0 = this.i0;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.l0 == false) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        if (this.m0 == true) goto L9;
        S0();     // Catch: Throwable -> L11
        goto L9
    }

    public void c(qj r2) {
        i0().b(r2);
    }

    public String c0() {
        return t0().a();
    }

    public String d0() {
        return this.a;
    }

    public com.applovin.impl.q e() {
        return a(B0);
    }

    public void e(String r5) {
        L();
        if (t.a() == false) goto L5;
        L().a("AppLovinSdk", "setMediationProvider(mediationProvider=" + r5 + ")");
    L5:
        if (r5 != null) goto L7;
    L14:
        this.i = r5;
        if (zp.h() == false) goto L17;
        zp.a(new d1(this));
        return;
    L17:
        c(qj.I);
        return;
    L7:
        if (r5.isEmpty() == false) goto L9;
    L12:
        t.h("AppLovinSdk", "Mediation provider set to invalid value: " + r5 + ". Please use a valid mediation provider (e.g., AppLovinMediationProvider.MAX)");
        return;
    L9:
        if (r5.length() > 64) goto L12;
        if (StringUtils.isAlphaNumeric(r5) == true) goto L14;
        goto L12
    }

    public kj e0() {
        Object r0 = this.M.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.M;
        monitor-enter(r1);
        r0 = this.M.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new kj(this);     // Catch: Throwable -> L11
        this.M.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.M) goto L18;
        r0 = null;
    L18:
        return (kj) r0;
    }

    public com.applovin.impl.sdk.a f() {
        Object r0 = this.F.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.F;
        monitor-enter(r1);
        r0 = this.F.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new com.applovin.impl.sdk.a(this);     // Catch: Throwable -> L11
        this.F.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.F) goto L18;
        r0 = null;
    L18:
        return (com.applovin.impl.sdk.a) r0;
    }

    public void f(final String r3) {
        t.g("AppLovinSdk", "Setting plugin version: " + r3);
        if (zp.h() == false) goto L5;
        zp.a(new v0(this, r3));
        return;
    L5:
        h0().a(oj.U3, r3);
    }

    public SessionTracker f0() {
        Object r0 = this.H.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.H;
        monitor-enter(r1);
        r0 = this.H.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new SessionTracker(this);     // Catch: Throwable -> L11
        this.H.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.H) goto L18;
        r0 = null;
    L18:
        return (SessionTracker) r0;
    }

    public com.applovin.impl.sdk.c g() {
        Object r0 = this.E.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.E;
        monitor-enter(r1);
        r0 = this.E.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new com.applovin.impl.sdk.c(this);     // Catch: Throwable -> L11
        this.E.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.E) goto L18;
        r0 = null;
    L18:
        return (com.applovin.impl.sdk.c) r0;
    }

    public void g(final String r5) {
        L();
        if (t.a() == false) goto L6;
        L().a("AppLovinSdk", "Setting user id: " + r5);
    L6:
        if (StringUtils.isValidString(r5) == false) goto L11;
        if (r5.length() <= zp.b(8)) goto L11;
        t.h("AppLovinSdk", "Provided user id longer than supported (" + r5.length() + " bytes, " + zp.b(8) + " maximum)");
    L11:
        if (zp.h() == false) goto L13;
        zp.a(new h1(this, r5));
        return;
    L13:
        t0().a(r5);
    }

    public AppLovinSdkSettings g0() {
        return this.f;
    }

    public com.applovin.impl.v h() {
        Object r0 = this.X.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.X;
        monitor-enter(r1);
        r0 = this.X.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new com.applovin.impl.v(this);     // Catch: Throwable -> L11
        this.X.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.X) goto L18;
        r0 = null;
    L18:
        return (com.applovin.impl.v) r0;
    }

    public pj h0() {
        Object r0 = this.s.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.s;
        monitor-enter(r1);
        r0 = this.s.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new pj(this);     // Catch: Throwable -> L11
        this.s.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.s) goto L18;
        r0 = null;
    L18:
        return (pj) r0;
    }

    public AppLovinAdServiceImpl i() {
        Object r0 = this.j.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.j;
        monitor-enter(r1);
        r0 = this.j.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new AppLovinAdServiceImpl(this);     // Catch: Throwable -> L11
        this.j.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.j) goto L18;
        r0 = null;
    L18:
        return (AppLovinAdServiceImpl) r0;
    }

    public sj i0() {
        Object r0 = this.B.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.B;
        monitor-enter(r1);
        r0 = this.B.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new sj(this);     // Catch: Throwable -> L11
        this.B.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.B) goto L18;
        r0 = null;
    L18:
        return (sj) r0;
    }

    public AppLovinTargetingDataImpl j0() {
        return (AppLovinTargetingDataImpl) this.h;
    }

    public Map k0() {
        if (j0() != null) goto L7;
        return null;
    L7:
        if (C0().get() == false) goto L10;
        return j0().getAllData();
    L10:
        return j0().getJsonData();
    }

    public ArrayService l() {
        Object r0 = this.T.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.T;
        monitor-enter(r1);
        r0 = this.T.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new ArrayService(this);     // Catch: Throwable -> L11
        this.T.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.T) goto L18;
        r0 = null;
    L18:
        return (ArrayService) r0;
    }

    public sm l0() {
        Object r0 = this.r.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.r;
        monitor-enter(r1);
        r0 = this.r.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new sm(this);     // Catch: Throwable -> L11
        this.r.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.r) goto L18;
        r0 = null;
    L18:
        return (sm) r0;
    }

    public f m() {
        Object r0 = this.N.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.N;
        monitor-enter(r1);
        r0 = this.N.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new f(this);     // Catch: Throwable -> L11
        this.N.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.N) goto L18;
        r0 = null;
    L18:
        return (f) r0;
    }

    public rn m0() {
        Object r0 = this.P.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.P;
        monitor-enter(r1);
        r0 = this.P.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new rn(this);     // Catch: Throwable -> L11
        this.P.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.P) goto L18;
        r0 = null;
    L18:
        return (rn) r0;
    }

    public CmpServiceImpl n() {
        Object r0 = this.n.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.n;
        monitor-enter(r1);
        r0 = this.n.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new CmpServiceImpl(this);     // Catch: Throwable -> L11
        this.n.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.n) goto L18;
        r0 = null;
    L18:
        return (CmpServiceImpl) r0;
    }

    public xn n0() {
        Object r0 = this.g0.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.g0;
        monitor-enter(r1);
        r0 = this.g0.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new xn(this);     // Catch: Throwable -> L11
        this.g0.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.g0) goto L18;
        r0 = null;
    L18:
        return (xn) r0;
    }

    public h o() {
        Object r0 = this.L.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.L;
        monitor-enter(r1);
        r0 = this.L.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new h(this);     // Catch: Throwable -> L11
        this.L.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.L) goto L18;
        r0 = null;
    L18:
        return (h) r0;
    }

    public long o0() {
        if (this.d != 0) goto L7;
        return -1;
    L7:
        return System.currentTimeMillis() - this.d;
    }

    public String p() {
        return t0().b();
    }

    public Activity p0() {
        Activity r0 = a(k()).b();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return H();
    }

    public AppLovinSdkConfiguration q() {
        return this.u0;
    }

    public String q0() {
        return t0().c();
    }

    public b4 r() {
        Object r0 = this.t.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.t;
        monitor-enter(r1);
        r0 = this.t.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new b4(this);     // Catch: Throwable -> L11
        this.t.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.t) goto L18;
        r0 = null;
    L18:
        return (b4) r0;
    }

    public AppLovinUserSegment r0() {
        return this.g;
    }

    public j s() {
        Object r0 = this.C.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.C;
        monitor-enter(r1);
        r0 = this.C.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new j(this);     // Catch: Throwable -> L11
        this.C.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.C) goto L18;
        r0 = null;
    L18:
        return (j) r0;
    }

    public UserServiceImpl s0() {
        Object r0 = this.m.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.m;
        monitor-enter(r1);
        r0 = this.m.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new UserServiceImpl(this);     // Catch: Throwable -> L11
        this.m.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.m) goto L18;
        r0 = null;
    L18:
        return (UserServiceImpl) r0;
    }

    public f4 t() {
        Object r0 = this.O.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.O;
        monitor-enter(r1);
        r0 = this.O.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new f4(this);     // Catch: Throwable -> L11
        this.O.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.O) goto L18;
        r0 = null;
    L18:
        return (f4) r0;
    }

    public xp t0() {
        Object r0 = this.D.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.D;
        monitor-enter(r1);
        r0 = this.D.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new xp(this);     // Catch: Throwable -> L11
        this.D.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.D) goto L18;
        r0 = null;
    L18:
        return (xp) r0;
    }

    public String toString() {
        return "CoreSdk{sdkKey='" + this.a + "', enabled=" + this.m0 + ", isFirstSession=" + this.n0 + '}';
    }

    public AppLovinTermsAndPrivacyPolicyFlowSettings u() {
        return g0().getBackingConsentFlowSettings();
    }

    public rr u0() {
        Object r0 = this.f829J.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.f829J;
        monitor-enter(r1);
        r0 = this.f829J.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new rr(this);     // Catch: Throwable -> L11
        this.f829J.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.f829J) goto L18;
        r0 = null;
    L18:
        return (rr) r0;
    }

    public w4 v() {
        Object r0 = this.Q.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.Q;
        monitor-enter(r1);
        r0 = this.Q.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new w4(this);     // Catch: Throwable -> L11
        this.Q.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.Q) goto L18;
        r0 = null;
    L18:
        return (w4) r0;
    }

    public AppLovinSdk v0() {
        return this.o;
    }

    public b5 w() {
        Object r0 = this.U.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.U;
        monitor-enter(r1);
        r0 = this.U.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new b5(this);     // Catch: Throwable -> L11
        this.U.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.U) goto L18;
        r0 = null;
    L18:
        return (b5) r0;
    }

    public boolean w0() {
        return this.o0;
    }

    public l x() {
        Object r0 = this.x.get();
        if (r0 != null) goto L15;
        AtomicReference r1 = this.x;
        monitor-enter(r1);
        r0 = this.x.get();     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new l(this);     // Catch: Throwable -> L11
        this.x.set(r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r0 != this.x) goto L18;
        r0 = null;
    L18:
        return (l) r0;
    }

    public boolean x0() {
        Object r0 = this.z.get();
        Object r1 = r0;
        if (r0 != null) goto L15;
        AtomicReference r2 = this.z;
        monitor-enter(r2);
        Object r3 = this.z.get();     // Catch: Throwable -> L11
        Object r4 = r3;
        if (r3 != null) goto L9;
        Boolean r5 = (Boolean) a(oj.F3);     // Catch: Throwable -> L11
        r5.booleanValue();     // Catch: Throwable -> L11
        this.z.set(r5);     // Catch: Throwable -> L11
        r4 = r5;
    L9:
        monitor-exit(r2);     // Catch: Throwable -> L11
        r1 = r4;
    L11:
        th = move-exception;
        throw th;
    L15:
        return ((Boolean) r1).booleanValue();
    }

    public m y() {
        Object r0 = this.y.get();
        Object r1 = null;
        if (r0 != null) goto L21;
        AtomicReference r2 = this.y;
        monitor-enter(r2);
        r0 = this.y.get();     // Catch: Throwable -> L17
        if (r0 == null) goto L9;
    L15:
        monitor-exit(r2);     // Catch: Throwable -> L17
        goto L21
    L9:
        if (x0() == false) goto L11;
        r0 = new m(this);     // Catch: Throwable -> L17
    L12:
        if (r0 != null) goto L14;
        r0 = this.y;     // Catch: Throwable -> L17
    L14:
        this.y.set(r0);     // Catch: Throwable -> L17
        goto L15
    L11:
        r0 = null;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r0 == this.y) goto L25;
        r1 = r0;
    L25:
        return (m) r1;
    }

    public boolean y0() {
        Object r0 = this.i0;
        monitor-enter(r0);
        boolean r1 = this.m0;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public n z() {
        Object r0 = this.w.get();
        Object r1 = null;
        if (r0 != null) goto L21;
        AtomicReference r2 = this.w;
        monitor-enter(r2);
        r0 = this.w.get();     // Catch: Throwable -> L17
        if (r0 == null) goto L9;
    L15:
        monitor-exit(r2);     // Catch: Throwable -> L17
        goto L21
    L9:
        if (x0() == false) goto L11;
        r0 = new n(this);     // Catch: Throwable -> L17
    L12:
        if (r0 != null) goto L14;
        r0 = this.w;     // Catch: Throwable -> L17
    L14:
        this.w.set(r0);     // Catch: Throwable -> L17
        goto L15
    L11:
        r0 = null;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r0 == this.w) goto L25;
        r1 = r0;
    L25:
        return (n) r1;
    }

    public boolean z0() {
        return this.n0;
    }
}
