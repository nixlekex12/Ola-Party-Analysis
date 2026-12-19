package com.apm.insight.runtime.a;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static boolean a = true;
    private static boolean b = false;
    private static boolean c = false;
    private static int d = 1;
    private static boolean e = false;
    private static long f = -1;
    private static volatile b z;
    private int A;
    private int B;
    private Application g;
    private Context h;
    private List<String> i;
    private List<Long> j;
    private List<String> k;
    private List<Long> l;
    private LinkedList<a> m;
    private String n;
    private long o;
    private String p;
    private long q;
    private String r;
    private long s;
    private String t;
    private long u;
    private String v;
    private long w;
    private boolean x;
    private long y;

    private static class a {
        String a;
        String b;
        long c;

        a(String r1, String r2, long r3) {
            this.b = r2;
            this.c = r3;
            this.a = r1;
        }

        public String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.c)) + " : " + this.a + ' ' + this.b;
        }
    }

    static {
    }

    private b(@NonNull Application r3) {
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new LinkedList();
        this.x = false;
        this.y = -1;
        this.A = 50;
        this.h = r3;
        this.g = r3;
        m();     // Catch: Throwable -> L5
        return;
    }

    static /* synthetic */ int a(int r0) {
        d = r0;
        return r0;
    }

    static /* synthetic */ int a(b r0, int r1) {
        r0.B = r1;
        return r1;
    }

    static /* synthetic */ long a(long r0) {
        f = r0;
        return r0;
    }

    static /* synthetic */ long a(b r0, long r1) {
        r0.o = r1;
        return r1;
    }

    private a a(String r3, String r4, long r5) {
        if (this.m.size() < this.A) goto L7;
        a r0 = this.m.poll();
        if (r0 == null) goto L8;
        this.m.add(r0);
    L8:
        if (r0 != null) goto L11;
        a r1 = new a(r3, r4, r5);
        this.m.add(r1);
        return r1;
    L11:
        return r0;
    L7:
        r0 = null;
        goto L8
    }

    static /* synthetic */ String a(b r0) {
        return r0.n;
    }

    static /* synthetic */ String a(b r0, String r1) {
        r0.n = r1;
        return r1;
    }

    private JSONObject a(String r3, long r4) {
        JSONObject r0 = new JSONObject();
        r0.put("name", r3);     // Catch: JSONException -> L5
        r0.put(CrashHianalyticsData.TIME, r4);     // Catch: JSONException -> L5
    L4:
        return r0;
    }

    public static void a() {
        e = true;
    }

    static /* synthetic */ void a(b r0, String r1, long r2, String r4) {
        r0.a(r1, r2, r4);
    }

    private void a(String r2, long r3, String r5) {
        a r0 = a(r2, r5, r3);     // Catch: Throwable -> L4
        r0.b = r5;     // Catch: Throwable -> L4
        r0.a = r2;     // Catch: Throwable -> L4
        r0.c = r3;     // Catch: Throwable -> L4
        return;
    }

    static /* synthetic */ boolean a(b r0, boolean r1) {
        r0.x = r1;
        return r1;
    }

    static /* synthetic */ boolean a(boolean r0) {
        b = r0;
        return r0;
    }

    public static int b() {
        int r0 = d;
        if (r0 == 1) goto L5;
        return r0;
    L5:
        if (e == false) goto L9;
        return 2;
    L9:
        return 1;
    }

    static /* synthetic */ long b(b r0, long r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ String b(b r0, String r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ List b(b r0) {
        return r0.i;
    }

    static /* synthetic */ boolean b(boolean r0) {
        c = r0;
        return r0;
    }

    public static long c() {
        return f;
    }

    static /* synthetic */ long c(b r2) {
        return r2.o;
    }

    static /* synthetic */ long c(b r0, long r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ String c(b r0, String r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ boolean c(boolean r0) {
        a = r0;
        return r0;
    }

    static /* synthetic */ long d(b r0, long r1) {
        r0.u = r1;
        return r1;
    }

    public static b d() {
        if (z != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (z != null) goto L9;
        z = new b(com.apm.insight.i.h());     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return z;
    }

    static /* synthetic */ String d(b r0, String r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ List d(b r0) {
        return r0.j;
    }

    static /* synthetic */ long e(b r0, long r1) {
        r0.y = r1;
        return r1;
    }

    static /* synthetic */ String e(b r0) {
        return r0.p;
    }

    static /* synthetic */ String e(b r0, String r1) {
        r0.v = r1;
        return r1;
    }

    static /* synthetic */ long f(b r2) {
        return r2.q;
    }

    static /* synthetic */ long f(b r0, long r1) {
        r0.w = r1;
        return r1;
    }

    static /* synthetic */ int g(b r2) {
        int r0 = r2.B;
        r2.B = r0 + 1;
        return r0;
    }

    static /* synthetic */ boolean h(b r0) {
        return r0.x;
    }

    static /* synthetic */ long i(b r2) {
        return r2.s;
    }

    static /* synthetic */ String j(b r0) {
        return r0.t;
    }

    static /* synthetic */ boolean j() {
        return a;
    }

    static /* synthetic */ String k(b r0) {
        return r0.r;
    }

    static /* synthetic */ boolean k() {
        return c;
    }

    static /* synthetic */ int l(b r2) {
        int r0 = r2.B;
        r2.B = r0 - 1;
        return r0;
    }

    static /* synthetic */ boolean l() {
        return b;
    }

    static /* synthetic */ int m(b r0) {
        return r0.B;
    }

    private void m() {
        if (this.g == null) goto L6;
        Application.ActivityLifecycleCallbacks r0 = new AnonymousClass1(this);
        this.g.registerActivityLifecycleCallbacks(r0);
        return;
    }

    static /* synthetic */ long n(b r2) {
        return r2.u;
    }

    private JSONArray n() {
        JSONArray r0 = new JSONArray();
        List<String> r1 = this.i;
        if (r1 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r1.isEmpty() == true) goto L12;
        int r2 = 0;
    L9:
        if (r2 >= this.i.size()) goto L12;
        r0.put(a(this.i.get(r2), this.j.get(r2).longValue()));     // Catch: Throwable -> L13
        r2 = r2 + 1;
        goto L9
    }

    static /* synthetic */ String o(b r0) {
        return r0.v;
    }

    private JSONArray o() {
        JSONArray r0 = new JSONArray();
        List<String> r1 = this.k;
        if (r1 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r1.isEmpty() == true) goto L12;
        int r2 = 0;
    L9:
        if (r2 >= this.k.size()) goto L12;
        r0.put(a(this.k.get(r2), this.l.get(r2).longValue()));     // Catch: Throwable -> L13
        r2 = r2 + 1;
        goto L9
    }

    static /* synthetic */ long p(b r2) {
        return r2.w;
    }

    static /* synthetic */ List q(b r0) {
        return r0.k;
    }

    static /* synthetic */ List r(b r0) {
        return r0.l;
    }

    public long e() {
        return SystemClock.uptimeMillis() - this.y;
    }

    public boolean f() {
        return this.x;
    }

    public JSONObject g() {
        JSONObject r0 = new JSONObject();
        r0.put("last_create_activity", a(this.n, this.o));     // Catch: JSONException -> L5
        r0.put("last_start_activity", a(this.p, this.q));     // Catch: JSONException -> L5
        r0.put("last_resume_activity", a(this.r, this.s));     // Catch: JSONException -> L5
        r0.put("last_pause_activity", a(this.t, this.u));     // Catch: JSONException -> L5
        r0.put("last_stop_activity", a(this.v, this.w));     // Catch: JSONException -> L5
        r0.put("alive_activities", n());     // Catch: JSONException -> L5
        r0.put("finish_activities", o());     // Catch: JSONException -> L5
    L4:
        return r0;
    }

    @NonNull
    public String h() {
        return String.valueOf(this.r);
    }

    public JSONArray i() {
        JSONArray r0 = new JSONArray();
        Iterator r1 = new ArrayList(this.m).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.put(((a) r1.next()).toString());
        goto L4
    L6:
        return r0;
    }
}
