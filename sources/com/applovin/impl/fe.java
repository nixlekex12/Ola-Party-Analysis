package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class fe implements Comparable, AppLovinCommunicatorSubscriber {
    private final List A;
    private final List B;
    private final List C;
    private final Map D;
    private final boolean E;
    private final sn F;
    private final boolean G;
    private final String H;
    private final Map I;
    private final com.applovin.impl.sdk.k a;
    private final a b;
    private int c;
    private final boolean d;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final String p;
    private final String q;
    private String r;
    private String s;
    private final String t;
    private final String u;
    private final String v;
    private final String w;
    private final int x;
    private final List y;
    private final List z;

    public static final enum a extends Enum {
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a f = null;
        private static final /* synthetic */ a[] g = null;
        private final String a;

        static {
            b = new a("MISSING", 0, "MISSING");
            c = new a("INCOMPLETE_INTEGRATION", 1, "INCOMPLETE INTEGRATION");
            d = new a("INVALID_INTEGRATION", 2, "INVALID INTEGRATION");
            f = new a("COMPLETE", 3, "COMPLETE");
            g = a();
        }

        private a(String r1, int r2, String r3) {
            super(r1, r2);
            this.a = r3;
        }

        static /* synthetic */ String a(a r0) {
            return r0.b();
        }

        private static /* synthetic */ a[] a() {
            return new a[]{b, c, d, f};
        }

        private String b() {
            return this.a;
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) g.clone();
        }
    }

    public static final enum b extends Enum {
        public static final b d = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;
        public static final b i = null;
        private static final /* synthetic */ b[] j = null;
        private final String a;
        private final int b;
        private final String c;

        static {
            d = new b("NOT_SUPPORTED", 0, "Not Supported", -65536, "This network does not support test mode.");
            f = new b("INVALID_INTEGRATION", 1, "Invalid Integration", -65536, "Please address all the integration issue(s) marked in red above.");
            g = new b("NOT_INITIALIZED", 2, "Not Initialized", -65536, "Please configure this network in your MAX dashboard.");
            h = new b("DISABLED", 3, "Enable", -16776961, "Please re-launch the app to enable test ads.");
            i = new b("READY", 4, "", -16776961, "");
            j = a();
        }

        private b(String r1, int r2, String r3, int r4, String r5) {
            super(r1, r2);
            this.a = r3;
            this.b = r4;
            this.c = r5;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{d, f, g, h, i};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) j.clone();
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.a;
        }

        public int d() {
            return this.b;
        }
    }

    public fe(JSONObject r21, com.applovin.impl.sdk.k r22) {
        this.a = r22;
        this.p = JsonUtils.getString(r21, "name", "");
        this.q = JsonUtils.getString(r21, "display_name", "");
        this.r = JsonUtils.getString(r21, "adapter_class", "");
        this.u = JsonUtils.getString(r21, "latest_adapter_version", "");
        this.B = a(r21);
        Boolean r0 = Boolean.FALSE;
        this.k = JsonUtils.getBoolean(r21, "hide_if_missing", r0).booleanValue();
        JSONObject r7 = JsonUtils.getJSONObject(r21, "configuration", new JSONObject());
        this.z = a(r7, r22);
        this.o = JsonUtils.getBoolean(r7, "java_8_required", r0).booleanValue();
        this.E = JsonUtils.getBoolean(r7, "hide_initialization_status", r0).booleanValue();
        this.C = JsonUtils.getList(r7, "live_network_filtering_names", null);
        JSONObject r8 = JsonUtils.getJSONObject(r7, "test_mode", new JSONObject());
        this.n = JsonUtils.getBoolean(r8, "false_coppa_required", r0).booleanValue();
        JSONObject r1 = JsonUtils.getJSONObject(r8, "network_names", null);
        if (r1 != null) goto L5;
    L16:
        this.D = null;
    L17:
        JSONObject r2 = JsonUtils.getJSONObject(r21, "test_mode", new JSONObject());
        Boolean r10 = Boolean.TRUE;
        this.i = JsonUtils.getBoolean(r2, "supported", r10).booleanValue();
        this.j = JsonUtils.getBoolean(r21, "test_mode_requires_init", Boolean.FALSE).booleanValue();
        this.v = JsonUtils.getString(r2, CrashHianalyticsData.MESSAGE, null);
        this.F = new sn(JsonUtils.getJSONObject(r7, "tcf_config"), this.q);
        List r3 = JsonUtils.getList(r21, "existence_classes", null);
        if (r3 == null) goto L20;
        boolean r4 = zp.a(r3);
    L21:
        this.d = r4;
        List r11 = Collections.emptyList();
        String r5 = this.r;
        String r12 = JsonUtils.getString(r7, "init_adapter_class", null);
        if (r12 == null) goto L24;
        this.r = r12;
    L24:
        MaxAdapter r6 = ve.a(r5, r22);
        if (r6 == null) goto L62;
        this.f = true;
        String r14 = r6.getAdapterVersion();     // Catch: Throwable -> L51
        String r15 = ve.a(r6);     // Catch: Throwable -> L49
        r11 = a(r6, JsonUtils.getBoolean(r8, "is_mrec_supported", r10).booleanValue());     // Catch: Throwable -> L47
        JSONObject r9 = JsonUtils.getJSONObject(r7, "native_ad_view_config", null);     // Catch: Throwable -> L47
        if (r9 == null) goto L42;
        String r13 = JsonUtils.getString(r9, "min_adapter_version", null);     // Catch: Throwable -> L47
        if (r13 == null) goto L37;
        if (zp.a(r14, r13) >= 0) goto L37;
        boolean r16 = false;
    L95:
        String r17 = JsonUtils.getString(r9, "network_name", null);     // Catch: Throwable -> L40
    L103:
        String r18 = r17;
        boolean r19 = r6.isBeta();     // Catch: Throwable -> L45
    L99:
        Class<?> r20 = Class.forName(this.r);     // Catch: Throwable -> L57
        boolean r23 = r20.getMethod("loadNativeAd", new Class[]{MaxAdapterResponseParameters.class, Activity.class, MaxNativeAdAdapterListener.class}).getDeclaringClass().equals(r20);     // Catch: Throwable -> L57
    L63:
        this.t = r14;
        this.s = r15;
        this.y = r11;
        this.l = r23;
        this.m = r16;
        this.w = r18;
        this.A = a(r7, r14, r22);
        this.h = zp.a(JsonUtils.getString(JsonUtils.getJSONObject(r21, "alternative_network", null), "adapter_class", ""));
        this.b = a();
        if (r14.equals(this.u) == true) goto L67;
        if (r19 == true) goto L67;
        boolean r24 = true;
    L68:
        this.g = r24;
        Context r25 = com.applovin.impl.sdk.k.k();
        int r26 = this.p.lastIndexOf("_");
        if (r26 == (-1)) goto L71;
        String r27 = this.p.toLowerCase().substring(0, r26);
    L72:
        this.x = r25.getResources().getIdentifier("applovin_ic_mediation_" + r27, "drawable", r25.getPackageName());
        this.c = MaxAdapter.InitializationStatus.NOT_INITIALIZED.getCode();
        AppLovinCommunicator.getInstance(r25).subscribe(this, "adapter_initialization_status");
        LinkedHashMap r28 = r22.N().a();
        if (r28.containsKey(this.r) == false) goto L75;
        this.c = ((Integer) r28.get(this.r)).intValue();
    L75:
        JSONObject r29 = JsonUtils.getJSONObject(r7, "amazon_marketplace", null);
        if (r29 != null) goto L78;
    L90:
        this.G = false;
        HashMap r30 = null;
        this.H = null;
    L91:
        this.I = r30;
        return;
    L78:
        if (this.d == false) goto L90;
        this.G = true;
        this.H = JsonUtils.getString(r29, "test_mode_app_id", null);
        JSONObject r31 = JsonUtils.getJSONObject(r29, "test_mode_slot_ids", new JSONObject());
        r30 = new HashMap(r31.length());
        Iterator<String> r32 = r31.keys();
    L81:
        if (r32.hasNext() == false) goto L91;
        String r33 = r32.next();
        MaxAdFormat r34 = MaxAdFormat.formatFromString(r33);
        JSONObject r35 = JsonUtils.getJSONObject(r31, r33, null);
        if (r34 == null) goto L81;
        if (r35 == null) goto L81;
        String r36 = JsonUtils.getString(r35, "uuid", null);
        if (r36 == null) goto L81;
        r30.put(r34, new p0(r36, r35, r34));
        goto L81
    L71:
        r27 = this.p.toLowerCase();
    L67:
        r24 = false;
    L57:
        th = move-exception;
        r22.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L61;
        r22.L().a("MediatedNetwork", "Failed to check if adapter overrides MaxNativeAdAdapter", th);
    L61:
        r23 = false;
    L45:
        th = th;
    L54:
        com.applovin.impl.sdk.t.h("MediatedNetwork", "Failed to load adapter for network " + this.p + ". Please check that you have a compatible network SDK integrated. Error: " + th);
        r18 = r17;
        r19 = false;
    L40:
        th = th;
        r17 = null;
    L37:
        r16 = true;
        goto L95
    L42:
        r17 = null;
        r16 = false;
    L47:
        th = th;
    L53:
        r17 = null;
        r16 = false;
    L49:
        th = th;
        r15 = "";
    L51:
        th = th;
        r14 = "";
        r15 = r14;
        goto L53
    L62:
        this.f = false;
        r14 = "";
        r15 = r14;
        r23 = false;
        r19 = false;
        r18 = null;
        r16 = false;
        goto L63
    L20:
        r4 = zp.a(JsonUtils.getString(r21, "existence_class", ""));
        goto L21
    L5:
        if (r1.length() <= 0) goto L16;
        HashMap r110 = new HashMap(r1.length());
        Iterator<String> r111 = r1.keys();
    L8:
        if (r111.hasNext() == false) goto L15;
        String r112 = r111.next();
        MaxAdFormat r113 = MaxAdFormat.formatFromString(r112);
        String r114 = JsonUtils.getString(r1, r112, null);
        if (r113 == null) goto L8;
        if (TextUtils.isEmpty(r114) == true) goto L8;
        r110.put(r113, r114);
        goto L8
    L15:
        this.D = r110;
        goto L17
    }

    private a a() {
        if (this.d == false) goto L11;
        if (this.f == false) goto L8;
        a r0 = a.f;
    L15:
        if (r0 != a.b) goto L17;
        return r0;
    L17:
        Iterator r1 = this.z.iterator();
    L19:
        if (r1.hasNext() == false) goto L24;
        if (((eh) r1.next()).c() == true) goto L19;
        return a.d;
    L24:
        Iterator r2 = this.A.iterator();
    L26:
        if (r2.hasNext() == false) goto L32;
        if (((n6) r2.next()).c() == true) goto L26;
        return a.d;
    L32:
        if (this.o == true) goto L34;
        return r0;
    L34:
        if (com.applovin.impl.sdk.k.B0() == false) goto L36;
        return r0;
    L36:
        return a.d;
    L8:
        if (this.h == true) goto L13;
    L12:
        r0 = a.c;
    L13:
        r0 = a.b;
        goto L15
    L11:
        if (this.f == false) goto L13;
        goto L12
    }

    private List a(MaxAdapter r3, boolean r4) {
        ArrayList r0 = new ArrayList(5);
        if ((r3 instanceof MaxInterstitialAdapter) == false) goto L6;
        r0.add(MaxAdFormat.INTERSTITIAL);
    L6:
        if ((r3 instanceof MaxAppOpenAdapter) == false) goto L9;
        r0.add(MaxAdFormat.APP_OPEN);
    L9:
        if ((r3 instanceof MaxRewardedAdapter) == false) goto L12;
        r0.add(MaxAdFormat.REWARDED);
    L12:
        if ((r3 instanceof MaxRewardedInterstitialAdapter) == false) goto L15;
        r0.add(MaxAdFormat.REWARDED_INTERSTITIAL);
    L15:
        if ((r3 instanceof MaxAdViewAdapter) == false) goto L20;
        r0.add(MaxAdFormat.BANNER);
        r0.add(MaxAdFormat.LEADER);
        if (r4 == false) goto L20;
        r0.add(MaxAdFormat.MREC);
    L20:
        if ((r3 instanceof MaxNativeAdAdapter) == false) goto L22;
        r0.add(MaxAdFormat.NATIVE);
    L22:
        return r0;
    }

    private List a(JSONObject r3) {
        return JsonUtils.optList(JsonUtils.getJSONArray(r3, "supported_regions", null), null);
    }

    private List a(JSONObject r6, com.applovin.impl.sdk.k r7) {
        ArrayList r8 = new ArrayList();
        if (this.r.equals("com.applovin.mediation.adapters.AppLovinMediationAdapter") == false) goto L7;
        eh r0 = new eh("com.google.android.gms.permission.AD_ID", "Please add\n<uses-permission android:name=\"com.google.android.gms.permission.AD_ID\" />\nto your AndroidManifest.xml", com.applovin.impl.sdk.k.k());
        if (r0.c() == false) goto L7;
        r8.add(r0);
    L7:
        JSONObject r9 = JsonUtils.getJSONObject(r6, "permissions", new JSONObject());
        Iterator<String> r1 = r9.keys();
    L9:
        if (r1.hasNext() == false) goto L13;
        String r2 = r1.next();     // Catch: JSONException -> L12
        r8.add(new eh(r2, r9.getString(r2), com.applovin.impl.sdk.k.k()));     // Catch: JSONException -> L12
        goto L9
    L13:
        return r8;
    }

    private List a(JSONObject r7, String r8, com.applovin.impl.sdk.k r9) {
        JSONArray r0 = JsonUtils.getJSONArray(r7, "dependencies", new JSONArray());
        JSONArray r10 = JsonUtils.getJSONArray(r7, "dependencies_v2", new JSONArray());
        ArrayList r1 = new ArrayList(r0.length() + r10.length());
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r0.length()) goto L10;
        JSONObject r4 = JsonUtils.getJSONObject(r0, r3, null);
        if (r4 == null) goto L8;
        r1.add(new n6(r4, r9));
    L8:
        r3 = r3 + 1;
    L10:
        if (r2 >= r10.length()) goto L18;
        JSONObject r5 = JsonUtils.getJSONObject(r10, r2, null);
        if (r5 == null) goto L17;
        if (n6.a(r8, JsonUtils.getString(r5, "min_adapter_version", null), JsonUtils.getString(r5, "max_adapter_version", null)) == false) goto L17;
        r1.add(new n6(r5, r9));
    L17:
        r2 = r2 + 1;
        goto L10
    L18:
        return r1;
    }

    public boolean A() {
        return this.G;
    }

    public boolean B() {
        return this.o;
    }

    public boolean C() {
        return this.d;
    }

    public boolean D() {
        return this.n;
    }

    public boolean E() {
        if (this.b == a.b) goto L5;
    L7:
        return false;
    L5:
        if (this.k == false) goto L7;
        return true;
    }

    public boolean F() {
        return this.E;
    }

    public boolean G() {
        return this.l;
    }

    public boolean H() {
        return this.m;
    }

    public int a(fe r2) {
        return this.q.compareToIgnoreCase(r2.q);
    }

    public String b() {
        return this.r;
    }

    public String c() {
        return this.t;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return a((fe) r1);
    }

    public Map d() {
        return this.I;
    }

    public String e() {
        return this.H;
    }

    public List f() {
        return this.A;
    }

    public String g() {
        return this.q;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    public int h() {
        return this.x;
    }

    public int i() {
        return this.c;
    }

    public final String j() {
        StringBuilder r0 = new StringBuilder();
        r0.append("\n---------- ");
        r0.append(this.p);
        r0.append(" ----------");
        r0.append("\nStatus  - ");
        r0.append(a.a(this.b));
        r0.append("\nSDK     - ");
        String r2 = "UNAVAILABLE";
        if (this.d == true) goto L5;
    L7:
        String r1 = "UNAVAILABLE";
    L8:
        r0.append(r1);
        r0.append("\nAdapter - ");
        if (this.f == true) goto L11;
    L13:
        r0.append(r2);
        Iterator r3 = n().iterator();
    L15:
        if (r3.hasNext() == false) goto L19;
        eh r4 = (eh) r3.next();
        if (r4.c() == true) goto L15;
        r0.append("\n* MISSING ");
        r0.append(r4.b());
        r0.append(": ");
        r0.append(r4.a());
        goto L15
    L19:
        Iterator r5 = f().iterator();
    L21:
        if (r5.hasNext() == false) goto L26;
        n6 r6 = (n6) r5.next();
        if (r6.c() == true) goto L21;
        r0.append("\n* MISSING ");
        r0.append(r6.b());
        r0.append(": ");
        r0.append(r6.a());
        goto L21
    L26:
        return r0.toString();
    L11:
        if (TextUtils.isEmpty(this.t) == true) goto L13;
        r2 = this.t;
        goto L13
    L5:
        if (TextUtils.isEmpty(this.s) == true) goto L7;
        r1 = this.s;
        goto L8
    }

    public String k() {
        return this.u;
    }

    public List l() {
        return this.C;
    }

    public String m() {
        return this.p;
    }

    public List n() {
        return this.z;
    }

    public final com.applovin.impl.sdk.k o() {
        return this.a;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r4) {
        String r0 = r4.getMessageData().getString("adapter_class", "");
        if (this.r.equals(r0) == false) goto L10;
        this.c = r4.getMessageData().getInt("init_status", 0);
        MaxAdapter r5 = ve.a(r0, this.a);
        if (r5 == null) goto L11;
        String r6 = ve.a(r5);
        if (this.s.equals(r6) == true) goto L12;
        this.s = r6;
        this.a.o().a(this.s, r0);
        return;
    L12:
        return;
    L11:
        return;
    }

    public String p() {
        return this.s;
    }

    public a q() {
        return this.b;
    }

    public List r() {
        return this.y;
    }

    public List s() {
        return this.B;
    }

    public sn t() {
        return this.F;
    }

    public String toString() {
        return "MediatedNetwork{name=" + this.p + ", displayName=" + this.q + ", sdkAvailable=" + this.d + ", sdkVersion=" + this.s + ", adapterAvailable=" + this.f + ", adapterVersion=" + this.t + "}";
    }

    public String u() {
        return this.v;
    }

    public String v() {
        return this.w;
    }

    public Map w() {
        return this.D;
    }

    public b x() {
        if (this.i == false) goto L5;
        a r0 = this.b;
        if (r0 == a.f) goto L17;
        if (r0 != a.c) goto L15;
        if (C() == false) goto L15;
        if (y() == true) goto L17;
    L15:
        return b.f;
    L17:
        if (this.a.n0().c() == true) goto L21;
        return b.h;
    L21:
        if (this.j == false) goto L29;
        if (this.c == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode()) goto L27;
        if (this.c != MaxAdapter.InitializationStatus.INITIALIZING.getCode()) goto L29;
    L27:
        return b.g;
    L29:
        return b.i;
    L5:
        return b.d;
    }

    public boolean y() {
        return this.f;
    }

    public boolean z() {
        return this.g;
    }
}
