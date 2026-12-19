package com.apm.insight.b;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.runtime.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static boolean b = false;
    private static int t = 2;
    c a;
    private int c;
    private volatile int d;
    private int e;
    private int f;
    private f g;
    private b h;
    private long i;
    private long j;
    private int k;
    private long l;
    private String m;
    private String n;
    private com.apm.insight.b.e o;
    private volatile boolean p;
    private boolean q;
    private final u r;
    private volatile boolean s;
    private Runnable u;

    private static class a {
        long a;
        long b;
        long c;
        boolean d;
        int e;
        StackTraceElement[] f;

        private a() {
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }

        void a() {
            this.a = -1;
            this.b = -1;
            this.c = -1;
            this.e = -1;
            this.f = null;
        }
    }

    private static class b {
        final int a;
        a b;
        final List<a> c;
        private int d;

        public b(int r2) {
            this.a = r2;
            this.c = new ArrayList(r2);
        }

        a a() {
            a r0 = this.b;
            AnonymousClass1 r1 = null;
            if (r0 == null) goto L6;
            this.b = null;
            return r0;
        L6:
            return new a(r1);
        }

        void a(a r3) {
            int r0 = this.c.size();
            int r1 = this.a;
            if (r0 >= r1) goto L5;
            this.c.add(r3);
            int r4 = this.c.size();
        L6:
            this.d = r4;
            return;
        L5:
            int r2 = this.d % r1;
            this.d = r2;
            a r5 = this.c.set(r2, r3);
            r5.a();
            this.b = r5;
            r4 = this.d + 1;
            goto L6
        }
    }

    public interface c {
    }

    public static class d {
        long a;
        long b;
        long c;
        long d;
        long e;
    }

    public static class e {
        public long a;
        long b;
        long c;
        int d;
        int e;
        long f;
        long g;
        String h;
        public String i;
        String j;
        d k;

        public e() {
        }

        private void a(JSONObject r8) {
            r8.put("block_uuid", this.j);
            r8.put("sblock_uuid", this.j);
            if (this.k == null) goto L5;
            boolean r0 = true;
        L6:
            r8.put("belong_frame", r0);
            d r1 = this.k;
            if (r1 == null) goto L10;
            r8.put("vsyncDelayTime", this.c - (r1.a / 1000000));
            r8.put("doFrameTime", (this.k.b / 1000000) - this.c);
            d r2 = this.k;
            r8.put("inputHandlingTime", (r2.c / 1000000) - (r2.b / 1000000));
            d r3 = this.k;
            r8.put("animationsTime", (r3.d / 1000000) - (r3.c / 1000000));
            d r4 = this.k;
            r8.put("performTraversalsTime", (r4.e / 1000000) - (r4.d / 1000000));
            r8.put("drawTime", this.b - (this.k.e / 1000000));
            return;
        L10:
            return;
        L5:
            r0 = false;
            goto L6
        }

        public JSONObject a() {
            JSONObject r0 = new JSONObject();
            r0.put(RemoteMessageConst.MessageBody.MSG, h.a(this.h));     // Catch: JSONException -> L5
            r0.put("cpuDuration", this.g);     // Catch: JSONException -> L5
            r0.put("duration", this.f);     // Catch: JSONException -> L5
            r0.put("type", this.d);     // Catch: JSONException -> L5
            r0.put("count", this.e);     // Catch: JSONException -> L5
            r0.put("messageCount", this.e);     // Catch: JSONException -> L5
            r0.put("lastDuration", this.b - this.c);     // Catch: JSONException -> L5
            r0.put("start", this.a);     // Catch: JSONException -> L5
            r0.put("end", this.b);     // Catch: JSONException -> L5
            a(r0);     // Catch: JSONException -> L5
        L7:
            return r0;
        L5:
            e = move-exception;
            e.printStackTrace();
            goto L7
        }

        void b() {
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.h = null;
            this.j = null;
            this.k = null;
            this.i = null;
        }
    }

    private static class f {
        int a;
        int b;
        e c;
        List<e> d;

        f(int r2) {
            this.d = new ArrayList();
            this.a = r2;
        }

        e a(int r2) {
            e r0 = this.c;
            if (r0 == null) goto L5;
            r0.d = r2;
            this.c = null;
            return r0;
        L5:
            e r1 = new e();
            r1.d = r2;
            return r1;
        }

        List<e> a() {
            ArrayList r0 = new ArrayList();
            int r3 = 0;
            if (this.d.size() != this.a) goto L12;
            int r1 = this.b;
        L6:
            if (r1 >= this.d.size()) goto L9;
            r0.add(this.d.get(r1));
            r1 = r1 + 1;
        L9:
            if (r3 >= (this.b - 1)) goto L14;
            r0.add(this.d.get(r3));
            r3 = r3 + 1;
        L14:
            return r0;
        L12:
            if (r3 >= this.d.size()) goto L14;
            r0.add(this.d.get(r3));
            r3 = r3 + 1;
            goto L12
        }

        void a(e r3) {
            int r0 = this.d.size();
            int r1 = this.a;
            if (r0 >= r1) goto L5;
            this.d.add(r3);
            int r4 = this.d.size();
        L6:
            this.b = r4;
            return;
        L5:
            int r2 = this.b % r1;
            this.b = r2;
            e r5 = this.d.set(r2, r3);
            r5.b();
            this.c = r5;
            r4 = this.b + 1;
            goto L6
        }
    }

    static {
    }

    public h(int r2) {
        this(r2, false);
    }

    public h(int r3, boolean r4) {
        this.e = 100;
        this.f = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.u = new AnonymousClass2(this);
        this.a = new AnonymousClass1(this);
        if (r4 == false) goto L5;
    L8:
        u r5 = new u("looper_monitor");
        this.r = r5;
        r5.b();
        this.h = new b(300);
        r5.a(this.u, 300);
        return;
    L5:
        if (b == true) goto L8;
        this.r = null;
    }

    private static long a(int r2) {
        if (r2 >= 0) goto L8;
        return 0;
    L8:
        return com.apm.insight.runtime.g.a(r2);
    L10:
        return 0;
    }

    static /* synthetic */ b a(h r0) {
        return r0.h;
    }

    static /* synthetic */ String a(h r0, String r1) {
        r0.n = r1;
        return r1;
    }

    public static String a(String r9) {
        if (TextUtils.isEmpty(r9) == false) goto L43;
        return "unknown message";
    L43:
        String[] r3 = r9.split(":");     // Catch: Throwable -> L40
        if (r3.length != 2) goto L10;
        String r4 = r3[1];     // Catch: Throwable -> L40
    L12:
        if (r9.contains("{") == true) goto L14;
    L17:
        String r5 = r9;
    L19:
        if (r9.contains("@") == false) goto L24;
        String[] r2 = r9.split("@");     // Catch: Throwable -> L38
        if (r2.length <= 1) goto L24;
        r9 = r2[0];     // Catch: Throwable -> L38
    L24:
        if (r9.contains("(") == false) goto L34;
        if (r9.contains(")") == false) goto L34;
        if (r9.endsWith(" null") == true) goto L34;
        String[] r6 = r9.split("\\(");     // Catch: Throwable -> L38
        if (r6.length <= 1) goto L32;
        r9 = r6[1];     // Catch: Throwable -> L38
    L32:
        r9 = r9.replace(")", "");     // Catch: Throwable -> L38
    L34:
        if (r9.startsWith(" ") == false) goto L36;
        r9 = r9.replace(" ", "");     // Catch: Throwable -> L38
    L36:
        return r9 + r4;
    L39:
        return r5;
    L14:
        if (r9.contains("}") == false) goto L17;
        r5 = r9.split("\\{")[0];     // Catch: Throwable -> L40
        r9 = r5 + r9.split("\\}")[1];     // Catch: Throwable -> L38
        goto L19
    L10:
        r4 = "";
    L45:
        return r9;
    }

    private void a(int r7, long r8, String r10) {
        a(r7, r8, r10, true);
    }

    private void a(int r5, long r6, String r8, boolean r9) {
        this.q = true;
        e r7 = this.g.a(r5);
        r7.f = r6 - this.i;
        if (r9 == false) goto L5;
        long r0 = SystemClock.currentThreadTimeMillis();
        r7.g = r0 - this.l;
        this.l = r0;
    L6:
        r7.e = this.c;
        r7.h = r8;
        r7.i = this.m;
        r7.a = this.i;
        r7.b = r6;
        r7.c = this.j;
        this.g.a(r7);
        this.c = 0;
        this.i = r6;
        return;
    L5:
        r7.g = -1;
        goto L6
    }

    static /* synthetic */ void a(h r0, boolean r1, long r2) {
        r0.a(r1, r2);
    }

    private void a(boolean r10, long r11) {
        int r0 = this.d + 1;
        this.d = r0;
        this.d = r0 & 65535;
        this.q = false;
        if (this.i >= 0) goto L6;
        this.i = r11;
    L6:
        if (this.j >= 0) goto L9;
        this.j = r11;
    L9:
        if (this.k >= 0) goto L11;
        this.k = Process.myTid();
        this.l = SystemClock.currentThreadTimeMillis();
    L11:
        long r2 = r11 - this.i;
        int r1 = this.f;
        if (r2 <= r1) goto L27;
        long r3 = this.j;
        if ((r11 - r3) <= r1) goto L26;
        if (r10 == false) goto L21;
        if (this.c != 0) goto L19;
        a(1, r11, "no message running");
        goto L27
    L19:
        a(9, r3, this.m);
        int r4 = 1;
        boolean r5 = false;
        String r6 = "no message running";
    L23:
        h r7 = this;
    L25:
        r7.a(r4, r11, r6, r5);
        goto L27
    L21:
        if (this.c != 0) goto L24;
        r4 = 8;
        r6 = this.n;
        r5 = true;
        goto L23
    L24:
        r7 = this;
        r7.a(9, r3, this.m, false);
        r4 = 8;
        r6 = this.n;
        r5 = true;
        goto L25
    L26:
        a(9, r11, this.n);
    L27:
        this.j = r11;
    }

    static /* synthetic */ boolean a(h r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ int b(h r0) {
        return r0.d;
    }

    static /* synthetic */ String b(h r0, String r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean c(h r0) {
        return r0.s;
    }

    static /* synthetic */ int d() {
        return t;
    }

    static /* synthetic */ Runnable d(h r0) {
        return r0.u;
    }

    static /* synthetic */ u e(h r0) {
        return r0.r;
    }

    private void e() {
        this.e = 100;
        this.f = 300;
    }

    static /* synthetic */ int f(h r2) {
        int r0 = r2.c;
        r2.c = r0 + 1;
        return r0;
    }

    static /* synthetic */ String g(h r0) {
        return r0.n;
    }

    public e a(long r4) {
        e r0 = new e();
        r0.h = this.n;
        r0.i = this.m;
        r0.f = r4 - this.j;
        r0.g = a(this.k) - this.l;
        r0.e = this.c;
        return r0;
    }

    public void a() {
        if (this.p == false) goto L5;
        return;
    L5:
        this.p = true;
        e();
        this.g = new f(this.e);
        this.o = new AnonymousClass3(this);
        i.a();
        i.a(this.o);
        k.a(k.a());
    }

    void b() {
        a();
    }

    public JSONArray c() {
        JSONArray r0 = new JSONArray();
        List<e> r1 = this.g.a();     // Catch: Throwable -> L15
        if (r1 != null) goto L6;
        return r0;
    L6:
        int r2 = 0;
        Iterator<e> r3 = r1.iterator();     // Catch: Throwable -> L15
    L8:
        if (r3.hasNext() == false) goto L14;
        e r4 = r3.next();     // Catch: Throwable -> L15
        if (r4 == null) goto L8;
        r2 = r2 + 1;     // Catch: Throwable -> L15
        r0.put(r4.a().put("id", r2));     // Catch: Throwable -> L15
    L14:
        return r0;
    }
}
