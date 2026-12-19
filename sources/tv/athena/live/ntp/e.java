package tv.athena.live.ntp;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import org.json.JSONObject;
import tv.athena.klog.api.KLog;

/* JADX INFO: loaded from: classes12.dex */
public class e {
    private static final e b = null;
    private static final b c = null;
    private static final d d = null;
    private static float e;
    private static float f;
    private static int g;
    private static int h;
    private String a;

    public static class a {
        public long a;
        public long b;
        public String c;
        public long d;
        public long e;
        public long f;
        public long g;

        public a() {
        }

        public static String b(a r5, a r6) {
            if (r5 == null) goto L10;
            if (r6 == null) goto L10;
            JSONObject r1 = new JSONObject();     // Catch: Exception -> L8
            r1.put("anchor_ntp_time", r5.b);     // Catch: Exception -> L8
            r1.put("audience_ntp_time", r6.b);     // Catch: Exception -> L8
            r1.put("anchor_ntp_server", r5.c);     // Catch: Exception -> L8
            r1.put("audience_ntp_server", r6.c);     // Catch: Exception -> L8
            r1.put("anchor_ntp_client_time", r5.d);     // Catch: Exception -> L8
            r1.put("audience_ntp_client_time", r6.d);     // Catch: Exception -> L8
            r1.put("anchor_client_time", r5.g);     // Catch: Exception -> L8
            r1.put("audience_client_time", r6.g);     // Catch: Exception -> L8
            return r1.toString();
        L8:
            e = move-exception;
            tv.athena.live.utils.a.d("TrueTime", "getNtpReportExt", e);
        L10:
            return "";
        }

        public static a c(String r3) {
            JSONObject r0 = new JSONObject(r3);     // Catch: Exception -> L4
            a r4 = new a();     // Catch: Exception -> L4
            r4.a = r0.optLong("current_time");     // Catch: Exception -> L4
            r4.c = r0.optString("anchor_ntp_server");     // Catch: Exception -> L4
            r4.b = r0.optLong("anchor_ntp_time");     // Catch: Exception -> L4
            r4.e = r0.optLong("anchor_ntp_client_clock_time");     // Catch: Exception -> L4
            r4.d = r0.optLong("anchor_ntp_client_time");     // Catch: Exception -> L4
            r4.f = r0.optLong("anchor_client_clock_time");     // Catch: Exception -> L4
            r4.g = r0.optLong("anchor_client_time");     // Catch: Exception -> L4
            return r4;
        L4:
            e = move-exception;
            KLog.e("TrueTime", "getTimeInfo", e, new Object[0]);
            return null;
        }

        public JSONObject a() {
            JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
            r0.put("current_time", this.a);     // Catch: Exception -> L4
            r0.put("anchor_ntp_server", this.c);     // Catch: Exception -> L4
            r0.put("anchor_ntp_time", this.b);     // Catch: Exception -> L4
            r0.put("anchor_ntp_client_clock_time", this.e);     // Catch: Exception -> L4
            r0.put("anchor_ntp_client_time", this.d);     // Catch: Exception -> L4
            r0.put("anchor_client_clock_time", this.f);     // Catch: Exception -> L4
            r0.put("anchor_client_time", this.g);     // Catch: Exception -> L4
            return r0;
        L4:
            e = move-exception;
            KLog.e("TrueTime", "getJSONObject", e, new Object[0]);
            return null;
        }
    }

    static {
        b = new e();
        c = new b();
        d = new d();
        e = 100.0f;
        f = 100.0f;
        g = 750;
        h = 30000;
    }

    private e() {
        this.a = "time.google.com";
    }

    private static long a() {
        d r0 = d;
        if (r0.n() == false) goto L5;
        long r1 = r0.c();
    L7:
        if (r1 != 0) goto L10;
        tv.athena.live.utils.a.f("TrueTime", "expected CachedDeviceCurrentTime from last boot to be cached. couldn't find it.");
        return -1;
    L10:
        return r1;
    L5:
        r1 = c.d();
        goto L7
    }

    private static long b() {
        d r0 = d;
        if (r0.n() == false) goto L5;
        long r1 = r0.d();
    L7:
        if (r1 != 0) goto L10;
        tv.athena.live.utils.a.f("TrueTime", "expected device time from last boot to be cached. couldn't find it.");
        return -1;
    L10:
        return r1;
    L5:
        r1 = c.e();
        goto L7
    }

    private static String c() {
        d r0 = d;
        if (r0.n() == false) goto L5;
        String r1 = r0.e();
    L7:
        if (TextUtils.isEmpty(r1) == false) goto L10;
        tv.athena.live.utils.a.f("TrueTime", "expected SNTP Server from last boot to be cached. couldn't find it.");
        return "";
    L10:
        return r1;
    L5:
        r1 = c.f();
        goto L7
    }

    private static long d() {
        d r0 = d;
        if (r0.n() == false) goto L5;
        long r1 = r0.f();
    L7:
        if (r1 != 0) goto L10;
        tv.athena.live.utils.a.f("TrueTime", "expected SNTP time from last boot to be cached. couldn't find it.");
        return -1;
    L10:
        return r1;
    L5:
        r1 = c.g();
        goto L7
    }

    public static e e() {
        return b;
    }

    public static a f() {
        if (i() == true) goto L5;
        return null;
    L5:
        if (j() == (-1)) goto L10;
        a r0 = new a();
        r0.a = j();
        r0.c = c();
        r0.b = d();
        r0.e = b();
        r0.d = a();
        r0.f = SystemClock.elapsedRealtime();
        r0.g = System.currentTimeMillis();
        return r0;
    L10:
        return null;
    }

    public static boolean i() {
        if (d.n() == false) goto L5;
    L8:
        return true;
    L5:
        if (c.h() == true) goto L8;
        return false;
    }

    public static long j() {
        if (i() == true) goto L6;
        tv.athena.live.utils.a.f("TrueTime", "You need to call init() on TrueTime at least once.");
        return -1;
    L6:
        long r3 = d();
        if (r3 != (-1)) goto L9;
        return -1;
    L9:
        long r5 = b();
        if (r5 != (-1)) goto L13;
        return -1;
    L13:
        return r3 + (SystemClock.elapsedRealtime() - r5);
    }

    static synchronized void l() {
        monitor-enter(e.class);
        d r1 = d;     // Catch: Throwable -> L12
        if (r1.n() == true) goto L9;
        tv.athena.live.utils.a.f("TrueTime", "---- SNTP client not available. not caching TrueTime info in disk");     // Catch: Throwable -> L12
        monitor-exit(e.class);
        return;
    L9:
        c.a(r1);     // Catch: Throwable -> L12
        monitor-exit(e.class);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void g() {
        h(this.a);
    }

    protected void h(String r1) {
        k(r1);
        l();
    }

    void k(String r7) {
        d.k(r7, e, f, g, h);
    }

    public synchronized e m(String r1) {
        monitor-enter(this);
        this.a = r1;     // Catch: Throwable -> L6
        e r2 = b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r2;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized e n(Context r3) {
        monitor-enter(this);
        c.c(new c(r3));     // Catch: Throwable -> L6
        e r4 = b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }
}
