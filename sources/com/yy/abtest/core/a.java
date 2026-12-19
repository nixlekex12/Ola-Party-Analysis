package com.yy.abtest.core;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.abtest.StateCode;
import com.yy.abtest.e;
import com.yy.abtest.f;
import com.yy.abtest.g;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.api.h;
import com.yy.hiidostatis.defs.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a implements f {
    private static String w = "";
    private static final Object x = null;
    public Context a;
    public String b;
    private long c;
    private String d;
    private com.yy.abtest.b e;
    private com.yy.abtest.b f;
    private d g;
    private Map<String, com.yy.abtest.config.a> h;
    private b i;
    private Queue<Runnable> j;
    private Map<String, ArrayList<e>> k;
    private Map<String, ArrayList<com.yy.abtest.c>> l;
    private volatile boolean m;
    private volatile boolean n;
    private g o;
    private com.yy.abtest.http.c p;
    private boolean q;
    private int r;
    private boolean s;
    private boolean t;
    private Map<String, String> u;
    private Map<String, Set<com.yy.abtest.a>> v;

    /* JADX INFO: renamed from: com.yy.abtest.core.a$a, reason: collision with other inner class name */
    class RunnableC0722a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.abtest.c b;
        final /* synthetic */ long c;
        final /* synthetic */ a d;

        RunnableC0722a(a r1, String r2, com.yy.abtest.c r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.abtest.utils.d.e("YYABTestClient, getLayerConfig Timeout, experimentKey=" + this.a + ", Callback=" + this.b + ", timeout=" + this.c);
            com.yy.abtest.config.a r0 = a.f(this.d).a(this.a);
            if (r0 == null) goto L5;
            this.b.a(r0.c, StateCode.NORMAL.ordinal());
        L6:
            ArrayList r1 = (ArrayList) a.g(this.d).get(this.a);
            if (r1 == null) goto L10;
            r1.remove(this.b);
            return;
        L10:
            return;
        L5:
            this.b.a(new JSONObject(), StateCode.STATE1_OVERTIME.ordinal());
            goto L6
        }
    }

    class b extends Handler {
        final /* synthetic */ a a;

        public b(a r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r9) {
            Object r0 = r9.obj;
            if ((r0 instanceof c) == false) goto L78;
            c r1 = (c) r0;
            String r2 = r1.b;
            r2.hashCode();
            if (r2.equals("ABTEST_LAYER_CONFIG") == false) goto L7;
            Iterator r3 = a.g(r1.c).entrySet().iterator();
        L24:
            if (r3.hasNext() == false) goto L38;
            Map.Entry r4 = (Map.Entry) r3.next();
            String r5 = (String) r4.getKey();
            ArrayList r6 = (ArrayList) r4.getValue();
            com.yy.abtest.utils.d.c("handleMessage key:" + r5 + " val size:" + r6.size());
            Iterator r7 = r6.iterator();
        L27:
            if (r7.hasNext() == false) goto L24;
            com.yy.abtest.c r8 = (com.yy.abtest.c) r7.next();
            if (r1.a == StateCode.NORMAL.ordinal()) goto L30;
            if (r1.a != StateCode.STATE1_OVERTIME.ordinal()) goto L27;
            JSONObject r10 = new JSONObject();
        L34:
            r8.a(r10, r1.a);
            goto L27
        L30:
            com.yy.abtest.config.a r11 = a.f(r1.c).a(r5);
            if (r11 == null) goto L33;
            r10 = r11.c;
            goto L34
        L33:
            r10 = new JSONObject();
            goto L34
        L38:
            Iterator r12 = a.k(this.a).entrySet().iterator();
        L40:
            if (r12.hasNext() == false) goto L52;
            Map.Entry r13 = (Map.Entry) r12.next();
            String r14 = (String) r13.getKey();
            Iterator r15 = ((Set) r13.getValue()).iterator();
        L43:
            if (r15.hasNext() == false) goto L40;
            com.yy.abtest.a r16 = (com.yy.abtest.a) r15.next();
            if (r1.a != StateCode.NORMAL.ordinal()) goto L51;
            com.yy.abtest.config.a r17 = a.f(r1.c).a(r14);
            if (r17 == null) goto L49;
            JSONObject r18 = r17.c;
        L50:
            r16.a(r18, r1.a);
            goto L43
        L49:
            r18 = new JSONObject();
            goto L50
        L51:
            r18 = new JSONObject();
            goto L50
        L52:
            com.yy.abtest.utils.d.c("YYABTestClient clear IGetLayerConfigCallback");
            a.g(r1.c).clear();
            Iterator r19 = a.l(this.a).iterator();
        L54:
            if (r19.hasNext() == false) goto L56;
            a.m(this.a).removeCallbacks((Runnable) r19.next());
        L56:
            super.handleMessage(r9);
            return;
        L7:
            if (r2.equals("ABTEST_CONFIG") == false) goto L56;
            Iterator r20 = a.h(r1.c).entrySet().iterator();
        L11:
            if (r20.hasNext() == false) goto L21;
            Map.Entry r21 = (Map.Entry) r20.next();
            String r22 = (String) r21.getKey();
            Iterator r23 = ((ArrayList) r21.getValue()).iterator();
        L14:
            if (r23.hasNext() == false) goto L11;
            e r24 = (e) r23.next();
            com.yy.abtest.config.a r25 = null;
            if (r1.a != StateCode.NORMAL.ordinal()) goto L18;
            r25 = a.i(r1.c).a(r22);
        L18:
            if (r25 != null) goto L19;
            r24.a("", r1.a);
            goto L14
        L19:
            r24.a(r25.b, r1.a);
            a.j(this.a, r25.a, r25.b);
            goto L14
        L21:
            a.h(r1.c).clear();
            goto L56
        }
    }

    class c {
        public int a;
        public String b;
        public a c;
        final /* synthetic */ a d;

        public c(a r1, int r2, String r3, a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }
    }

    static {
        x = new Object();
    }

    public a() {
        this.b = "unknown";
        this.d = "";
        this.h = new ConcurrentHashMap();
        this.i = new b(this, Looper.getMainLooper());
        this.j = new ConcurrentLinkedQueue();
        this.k = new ConcurrentHashMap();
        this.l = new ConcurrentHashMap();
        this.m = false;
        this.n = false;
        this.o = null;
        this.p = null;
        this.q = false;
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = new ConcurrentHashMap();
        this.v = new ConcurrentHashMap();
    }

    static /* synthetic */ com.yy.abtest.b f(a r0) {
        return r0.f;
    }

    static /* synthetic */ Map g(a r0) {
        return r0.l;
    }

    static /* synthetic */ Map h(a r0) {
        return r0.k;
    }

    static /* synthetic */ com.yy.abtest.b i(a r0) {
        return r0.e;
    }

    static /* synthetic */ void j(a r0, String r1, String r2) {
        r0.x(r1, r2);
    }

    static /* synthetic */ Map k(a r0) {
        return r0.v;
    }

    static /* synthetic */ Queue l(a r0) {
        return r0.j;
    }

    static /* synthetic */ b m(a r0) {
        return r0.i;
    }

    private String n(Context r3) {
        if (this.b.equals("unknown") == false) goto L9;
        this.b = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionName;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        com.yy.abtest.utils.d.c("YYABTestClient, getAppVersion error: " + th.getMessage());
    L9:
        return this.b;
    }

    private String r() {
        return Build.VERSION.RELEASE;
    L4:
        e = move-exception;
        com.yy.abtest.utils.d.c("YYABTestClient, getOsVersion error: " + e.getMessage());
        return "unknown";
    }

    private String s() {
        return String.format("%s %s", new Object[]{Build.MANUFACTURER, Build.MODEL});
    L4:
        e = move-exception;
        com.yy.abtest.utils.d.c("YYABTestClient, getPhoneModelInfo error: " + e.getMessage());
        return "unknown";
    }

    private void x(String r5, String r6) {
        com.yy.abtest.utils.d.c("YYABTestClient, reportToHiido, uid=" + this.c + ",key=" + r5 + ",value=" + r6);
        if (r5.equals("") == false) goto L5;
        return;
    L5:
        if (r6.equals("") == true) goto L10;
        StatisContent r0 = new StatisContent();
        r0.g("uid", this.c);
        r0.h("exptkey", r5);
        r0.h("exptValue", r6);
        this.g.m("yyabtestactivateact", r0.j(), true, false);
        return;
    }

    public void A(String r3) {
        com.yy.abtest.utils.d.c("YYABTestClient, setAreaCode, areaCode=" + r3);
        this.u.put("areaCode", r3);
    }

    public void B(com.yy.abtest.http.c r3) {
        com.yy.abtest.utils.d.c("YYABTestClient, setHttpClient:" + r3);
        if (r3 == null) goto L6;
        this.p = r3;
        return;
    }

    public void C(String r3, int r4) {
        r3.hashCode();
        if (r3.equals("ABTEST_LAYER_CONFIG") == false) goto L5;
        this.n = true;
    L9:
        Message r0 = Message.obtain();
        r0.obj = new c(this, r4, r3, this);
        this.i.sendMessage(r0);
        return;
    L5:
        if (r3.equals("ABTEST_CONFIG") == false) goto L9;
        this.m = true;
        goto L9
    }

    public void D(long r3) {
        com.yy.abtest.utils.d.c("YYABTestClient, setUid, uid=" + r3);
        this.c = r3;
        this.u.put("userId", String.valueOf(r3));
    }

    public void E(String r3) {
        com.yy.abtest.utils.d.c("YYABTestClient, coustomUrl=" + r3);
        w = r3;
    }

    public void F(boolean r1) {
        this.q = r1;
    }

    public void G(boolean r1) {
        this.s = r1;
    }

    public boolean H() {
        return this.t;
    }

    @Override // com.yy.abtest.d
    public void a(String r5) {
        com.yy.abtest.utils.d.c("YYABTestClient, reportLayerEvent, layerid=" + r5);
        if (this.f != null) goto L7;
        com.yy.abtest.utils.d.c("YYABTestClient, reportLayerEvent, not init!!!");
        return;
    L7:
        if (this.h.containsKey(r5) == false) goto L9;
        com.yy.abtest.config.a r0 = this.h.get(r5);
    L10:
        if (r0 == null) goto L18;
        com.yy.abtest.utils.d.c("YYABTestClient, reportToHiido, uid=" + this.c + ",key=" + r0.a + ",value=" + r0.b);
        if (r0.a.equals("") == false) goto L14;
        return;
    L14:
        if (r0.b.equals("") == true) goto L20;
        StatisContent r6 = new StatisContent();
        r6.g("uid", this.c);
        r6.h("exptkey", r0.a);
        r6.h("exptValue", r0.b);
        this.g.m("yyabtestactivateact", r6.j(), true, false);
        return;
    L20:
        return;
    L18:
        com.yy.abtest.utils.d.e("YYABTestClient, reportToHiidoError, no this layerid:" + r5);
        return;
    L9:
        r0 = this.f.a(r5);
        goto L10
    }

    @Override // com.yy.abtest.d
    public void b(Context r4, String r5, String r6) {
        com.yy.abtest.utils.d.c("YYABTestClient, init, appkey=" + r5 + " appid=" + r6 + " sdkversion=2.0.58");
        this.a = r4;
        if (this.e != null) goto L6;
        this.e = new com.yy.abtest.configmanager.b(this);
    L6:
        if (this.f != null) goto L8;
        this.f = new com.yy.abtest.configmanager.c(this);
    L8:
        h r0 = new h();
        r0.f("3ed8578c54580f00a9e471db7e2381f0");
        r0.e("yytestsdk");
        r0.g(r5);
        r0.h("2.0.58");
        d r7 = HiidoSDK.o().e();
        this.g = r7;
        r7.n(r4, r0);
        this.d = HiidoSDK.o().k(r4);
        com.yy.abtest.utils.d.c("YYABTestClient, init, devieid=" + this.d);
        this.u.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r6);
        this.u.put("appVersion", n(r4));
        this.u.put("deviceId", this.d);
        this.u.put("platform", "android");
        this.u.put("systemVersion", r());
        this.u.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, s());
        this.u.put("sdkVersion", "2.0.58");
        this.u.put("yv", "0");
        DisplayMetrics r8 = r4.getResources().getDisplayMetrics();
        int r9 = r8.widthPixels;
        int r10 = r8.heightPixels;
        this.u.put(CommonCode.MapKey.HAS_RESOLUTION, r9 + "*" + r10);
        int r11 = this.r;
        if (r11 != 0) goto L11;
        this.e.init();
        this.e.b();
    L17:
        this.f.init();
        com.yy.abtest.b r12 = this.f;
    L18:
        r12.b();
        return;
    L11:
        if (r11 != 1) goto L13;
        this.e.init();
        r12 = this.e;
        goto L18
    L13:
        if (r11 == 2) goto L17;
    }

    @Override // com.yy.abtest.d
    public JSONObject c(String r4) {
        com.yy.abtest.utils.d.c("YYABTestClient, getLayerConfig, layerid=" + r4);     // Catch: Exception -> L12
        if (this.h.containsKey(r4) == true) goto L5;
        com.yy.abtest.config.a r0 = this.f.a(r4);     // Catch: Exception -> L12
        if (r0 == null) goto L10;
        com.yy.abtest.utils.d.c("YYABTestClient, getLayerConfig, uid=" + this.c + ",key=" + r0.a + ",value=" + r0.c);     // Catch: Exception -> L12
        return r0.c;
    L10:
        com.yy.abtest.utils.d.e("YYABTestClient, getLayerConfig fail: " + r4);     // Catch: Exception -> L12
        return new JSONObject();
    L5:
        return this.h.get(r4).c;
    L13:
        return new JSONObject();
    }

    @Override // com.yy.abtest.d
    public g config() {
        if (this.o != null) goto L6;
        this.o = new com.yy.abtest.core.b(this);
    L6:
        return this.o;
    }

    @Override // com.yy.abtest.d
    public void d(String r10, com.yy.abtest.c r11, long r12) {
        com.yy.abtest.utils.d.c("YYABTestClient, getLayerConfig, experimentKey=" + r10 + ", Callback=" + r11 + ", timeout=" + r12);
        if (this.f != null) goto L6;
        com.yy.abtest.utils.d.c("YYABTestClient,mLayerConfigManager not init!!!");
        return;
    L6:
        if (r11 != null) goto L10;
        com.yy.abtest.utils.d.c("YYABTestClient, getLayerConfig callback is null");
        return;
    L10:
        if (this.h.containsKey(r10) == false) goto L13;
        r11.a(this.h.get(r10).c, 0);
        return;
    L13:
        com.yy.abtest.config.a r0 = this.f.a(r10);
        if (r0 == null) goto L18;
        JSONObject r13 = r0.c;
        StateCode r14 = StateCode.NORMAL;
    L16:
        r11.a(r13, r14.ordinal());
        return;
    L18:
        if (this.n == false) goto L21;
        r13 = new JSONObject();
        r14 = StateCode.STATE2_INIT;
        goto L16
    L21:
        if (this.l.containsKey(r10) == false) goto L25;
        ArrayList<com.yy.abtest.c> r1 = this.l.get(r10);
        if (r1 == null) goto L28;
    L26:
        r1.add(r11);
        this.l.put(r10, r1);
    L28:
        if (r12 <= 0) goto L32;
        RunnableC0722a r2 = new RunnableC0722a(this, r10, r11, r12);
        this.j.add(r2);
        this.i.postDelayed(r2, r12);
        return;
    L32:
        return;
    L25:
        r1 = new ArrayList();
        goto L26
    }

    @Override // com.yy.abtest.d
    public void e(String r4, com.yy.abtest.a r5) {
        com.yy.abtest.utils.d.c("[addConfigChangedListener] layerId = " + r4);
        if (TextUtils.isEmpty(r4) == true) goto L27;
        if (r5 == null) goto L27;
        Object r0 = x;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L9:
        if (this.v.containsKey(r4) == true) goto L11;
        HashSet r1 = new HashSet();     // Catch: Throwable -> L24
        r1.add(r5);     // Catch: Throwable -> L24
        this.v.put(r4, r1);     // Catch: Throwable -> L24
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L24
        com.yy.abtest.config.a r6 = this.f.a(r4);
        if (r6 == null) goto L20;
        JSONObject r7 = r6.c;
        StateCode r2 = StateCode.NORMAL;
    L18:
        r5.a(r7, r2.ordinal());
        return;
    L20:
        if (this.n == false) goto L22;
        r7 = new JSONObject();
        r2 = StateCode.STATE2_INIT;
        goto L18
    L22:
        r7 = new JSONObject();
        r2 = StateCode.STATE6_UNINIT;
        goto L18
    L11:
        Set<com.yy.abtest.a> r3 = this.v.get(r4);     // Catch: Throwable -> L24
        if (r3 == null) goto L14;
        r3.add(r5);     // Catch: Throwable -> L24
    L27:
        com.yy.abtest.utils.d.b("[addConfigChangedListener] layerId = " + r4 + ", callback = " + r5);
    }

    public Context o() {
        return this.a;
    }

    public void p() {
        int r0 = this.r;
        if (r0 != 0) goto L5;
        this.e.b();
    L11:
        com.yy.abtest.b r1 = this.f;
    L12:
        r1.b();
        return;
    L5:
        if (r0 != 1) goto L7;
        r1 = this.e;
        goto L12
    L7:
        if (r0 == 2) goto L11;
    }

    public com.yy.abtest.http.c q() {
        com.yy.abtest.http.c r0 = this.p;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.a == null) goto L9;
        com.yy.abtest.http.dns.a.c().b(this.a);
    L9:
        return com.yy.abtest.http.a.b();
    }

    public Map<String, String> t() {
        return this.u;
    }

    public String u() {
        return w;
    }

    public boolean v() {
        return this.q;
    }

    public boolean w() {
        return this.s;
    }

    public void y(int r1) {
        this.r = r1;
    }

    public void z(String r1) {
        this.b = r1;
    }
}
