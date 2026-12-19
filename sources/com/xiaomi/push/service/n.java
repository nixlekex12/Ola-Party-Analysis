package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.push.db;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile n a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f756a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f757a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f758a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final SharedPreferences f759a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f760a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final AtomicInteger f761a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f762a;
    private String b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final AtomicInteger f763b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final boolean f764b;
    private final AtomicInteger c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private final boolean f765c;

    private static class a {
        public static String a() {
            return "support_wifi_digest";
        }

        public static String a(String r2) {
            return String.format("HB_%s", new Object[]{r2});
        }

        public static String b() {
            return "record_support_wifi_digest_reported";
        }

        public static String b(String r2) {
            return String.format("HB_dead_time_%s", new Object[]{r2});
        }

        public static String c() {
            return "record_hb_count_start";
        }

        public static String d() {
            return "record_short_hb_count";
        }

        public static String e() {
            return "record_long_hb_count";
        }

        public static String f() {
            return "record_hb_change";
        }

        public static String g() {
            return "record_mobile_ptc";
        }

        public static String h() {
            return "record_wifi_ptc";
        }

        public static String i() {
            return "record_ptc_start";
        }

        public static String j() {
            return "keep_short_hb_effective_time";
        }
    }

    private n(Context r8) {
        this.f761a = new AtomicInteger(0);
        this.f760a = null;
        this.f762a = false;
        this.b = null;
        this.f763b = new AtomicInteger(0);
        this.c = new AtomicInteger(0);
        this.f756a = -1;
        this.f758a = r8;
        this.f765c = com.xiaomi.channel.commonutils.android.f.m180a(r8);
        this.f764b = false;
        SharedPreferences r9 = r8.getSharedPreferences("hb_record", 0);
        this.f759a = r9;
        long r0 = System.currentTimeMillis();
        if (r9.getLong(a.c(), -1) != (-1)) goto L5;
        r9.edit().putLong(a.c(), r0).apply();
    L5:
        long r5 = r9.getLong(a.i(), -1);
        this.f757a = r5;
        if (r5 != (-1)) goto L9;
        this.f757a = r0;
        r9.edit().putLong(a.i(), r0).apply();
        return;
    }

    private int a() {
        if (TextUtils.isEmpty(this.f760a) == true) goto L9;
        return this.f759a.getInt(a.a(this.f760a), -1);
    L10:
        return -1;
    L9:
        return -1;
    }

    public static n a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(n.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new n(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(n.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private void a(String r1, String r2, Map<String, String> r3) {
    }

    private void a(boolean r9) {
        if (m675c() == true) goto L5;
        return;
    L5:
        if (r9 == false) goto L7;
        AtomicInteger r0 = this.f763b;
    L8:
        int r1 = r0.incrementAndGet();
        Object[] r2 = new Object[2];
        String r3 = "short";
        if (r9 == false) goto L11;
        Object r5 = "short";
    L12:
        r2[0] = r5;
        r2[1] = Integer.valueOf(r1);
        com.xiaomi.channel.commonutils.logger.b.b(String.format("[HB] %s ping interval count: %s", r2));
        if (r1 < 5) goto L27;
        if (r9 == false) goto L16;
        String r4 = a.d();
    L17:
        int r6 = this.f759a.getInt(r4, 0) + r1;
        this.f759a.edit().putInt(r4, r6).apply();
        Object[] r7 = new Object[2];
        if (r9 == true) goto L21;
        r3 = "long";
    L21:
        r7[0] = r3;
        r7[1] = Integer.valueOf(r6);
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("[HB] accumulate %s hb count(%s) and write to file. ", r7));
        if (r9 == false) goto L24;
        AtomicInteger r10 = this.f763b;
    L25:
        r10.set(0);
        return;
    L24:
        r10 = this.c;
        goto L25
    L16:
        r4 = a.e();
        goto L17
    L27:
        return;
    L11:
        r5 = "long";
        goto L12
    L7:
        r0 = this.c;
        goto L8
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m673a() {
        int r0 = Math.max(5, 3);
        if (this.f761a.get() < r0) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        if (r3.startsWith("W-") == false) goto L8;
        return true;
    L8:
        if (r3.startsWith("M-") == true) goto L13;
        return false;
    L13:
        return true;
    }

    private long b() {
        return this.f759a.getLong(a.j(), -1);
    }

    private void b(String r10) {
        if ("WIFI-ID-UNKNOWN".equals(r10) == false) goto L10;
        String r11 = this.f760a;
        if (r11 != null) goto L7;
    L9:
        r10 = null;
        goto L10
    L7:
        if (r11.startsWith("W-") == false) goto L9;
    L11:
        int r12 = this.f759a.getInt(a.a(this.f760a), -1);
        long r5 = this.f759a.getLong(a.b(this.f760a), -1);
        long r7 = System.currentTimeMillis();
        if (r12 != (-1)) goto L14;
    L20:
        this.f761a.getAndSet(0);
        if (TextUtils.isEmpty(this.f760a) == false) goto L23;
    L26:
        this.f762a = false;
    L27:
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("[HB] network changed, netid:%s, %s", new Object[]{this.f760a, Boolean.valueOf(this.f762a)}));
        return;
    L23:
        if (a() != (-1)) goto L26;
        this.f762a = true;
        goto L27
    L14:
        if (r5 != (-1)) goto L18;
        SharedPreferences.Editor r13 = this.f759a.edit().putLong(a.b(this.f760a), r7 + c());
    L16:
        r13.apply();
        goto L20
    L18:
        if (r7 <= r5) goto L20;
        r13 = this.f759a.edit().remove(a.a(this.f760a)).remove(a.b(this.f760a));
    L10:
        this.f760a = r10;
        goto L11
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m674b() {
        if (TextUtils.isEmpty(this.f760a) == false) goto L5;
        return false;
    L5:
        if (this.f760a.startsWith("M-") == false) goto L10;
        return true;
    L10:
        return false;
    }

    private long c() {
        return 777600000;
    }

    private void c(String r6) {
        if (a(r6) == true) goto L5;
        return;
    L5:
        this.f759a.edit().putInt(a.a(r6), 235000).apply();
        this.f759a.edit().putLong(a.b(this.f760a), System.currentTimeMillis() + c()).apply();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m675c() {
        return false;
    }

    private void d(String r7) {
        if (m675c() == true) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r7) == false) goto L9;
        return;
    L9:
        if (r7.startsWith("W-") == false) goto L12;
        String r0 = "W";
    L14:
        String r1 = String.valueOf(235000);
        String r2 = String.valueOf(System.currentTimeMillis() / 1000);
        StringBuilder r3 = new StringBuilder();
        r3.append(r7);
        r3.append(":::");
        r3.append(r0);
        r3.append(":::");
        r3.append(r1);
        r3.append(":::");
        r3.append(r2);
        String r8 = this.f759a.getString(a.f(), null);
        if (TextUtils.isEmpty(r8) == false) goto L17;
        String r9 = r3.toString();
    L18:
        this.f759a.edit().putString(a.f(), r9).apply();
        return;
    L17:
        r9 = r8 + "###" + r3.toString();
        goto L18
    L12:
        if (r7.startsWith("M-") == false) goto L20;
        r0 = "M";
        goto L14
    }

    private boolean d() {
        if (b() < System.currentTimeMillis()) goto L5;
        boolean r0 = true;
    L7:
        if (this.f765c == true) goto L9;
    L12:
        return false;
    L9:
        if (this.f764b == true) goto L14;
        if (r0 == false) goto L12;
        return true;
    L14:
        return true;
    L5:
        r0 = false;
        goto L7
    }

    private void e() {
        if (this.f759a.getBoolean(a.a(), false) == true) goto L6;
        this.f759a.edit().putBoolean(a.a(), true).apply();
        return;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m676e() {
        long r0 = this.f759a.getLong(a.c(), -1);
        if (r0 != (-1)) goto L5;
        return false;
    L5:
        long r2 = System.currentTimeMillis();
        if (r0 <= r2) goto L9;
        return true;
    L9:
        if ((r2 - r0) < 259200000) goto L11;
        return true;
    L11:
        return false;
    }

    private void f() {
        int r0 = this.f756a;
        if (r0 == 0) goto L7;
        if (r0 == 1) goto L6;
        String r1 = null;
    L9:
        if (TextUtils.isEmpty(r1) == false) goto L11;
        return;
    L11:
        if (this.f759a.getLong(a.i(), -1) != (-1)) goto L13;
        this.f757a = System.currentTimeMillis();
        this.f759a.edit().putLong(a.i(), this.f757a).apply();
    L13:
        int r2 = this.f759a.getInt(r1, 0);
        this.f759a.edit().putInt(r1, r2 + 1).apply();
        return;
    L6:
        r1 = a.h();
        goto L9
    L7:
        r1 = a.g();
        goto L9
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    private boolean m677f() {
        if (this.f757a != (-1)) goto L5;
        return false;
    L5:
        long r0 = System.currentTimeMillis();
        long r3 = this.f757a;
        if (r3 <= r0) goto L9;
        return true;
    L9:
        if ((r0 - r3) < 259200000) goto L11;
        return true;
    L11:
        return false;
    }

    private void g() {
        if (m675c() == false) goto L60;
        String r1 = this.f759a.getString(a.f(), null);
        char r9 = 1;
        char r11 = 0;
        if (TextUtils.isEmpty(r1) == true) goto L21;
        String[] r2 = r1.split("###");
        if (r2 == null) goto L21;
        int r3 = 0;
    L10:
        if (r3 >= r2.length) goto L19;
        if (TextUtils.isEmpty(r2[r3]) == true) goto L18;
        String[] r12 = r2[r3].split(":::");
        if (r12 == null) goto L18;
        if (r12.length < 4) goto L18;
        String r13 = r12[r11];
        String r14 = r12[r9];
        String r15 = r12[2];
        String r16 = r12[3];
        HashMap r10 = new HashMap();
        r10.put("event", "change");
        r10.put("model", Build.MODEL);
        r10.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, r14);
        r10.put("net_name", r13);
        r10.put("interval", r15);
        r10.put("timestamp", r16);
        a("category_hb_change", null, r10);
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] report hb changed events.");
    L18:
        r3 = r3 + 1;
        r9 = 1;
        r11 = 0;
        goto L10
    L19:
        this.f759a.edit().remove(a.f()).apply();
    L21:
        if (this.f759a.getBoolean(a.a(), false) == false) goto L26;
        if (this.f759a.getBoolean(a.b(), false) == true) goto L26;
        HashMap r4 = new HashMap();
        r4.put("event", "support");
        r4.put("model", Build.MODEL);
        r4.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        a("category_hb_change", null, r4);
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] report support wifi digest events.");
        this.f759a.edit().putBoolean(a.b(), true).apply();
    L26:
        if (m676e() == false) goto L34;
        int r5 = this.f759a.getInt(a.d(), 0);
        int r6 = this.f759a.getInt(a.e(), 0);
        if (r5 > 0) goto L30;
        if (r6 > 0) goto L30;
    L32:
        long r7 = System.currentTimeMillis();
        this.f759a.edit().putInt(a.d(), 0).putInt(a.e(), 0).putLong(a.c(), r7).apply();
    L30:
        long r8 = this.f759a.getLong(a.c(), -1);
        String r17 = String.valueOf(235000);
        String r18 = String.valueOf(r8);
        String r19 = String.valueOf(System.currentTimeMillis());
        JSONObject r110 = new JSONObject();     // Catch: Throwable -> L47
        r110.put("interval", r17);     // Catch: Throwable -> L47
        r110.put("c_short", String.valueOf(r5));     // Catch: Throwable -> L47
        r110.put("c_long", String.valueOf(r6));     // Catch: Throwable -> L47
        r110.put("count", String.valueOf(r5 + r6));     // Catch: Throwable -> L47
        r110.put("start_time", r18);     // Catch: Throwable -> L47
        r110.put("end_time", r19);     // Catch: Throwable -> L47
        String r20 = r110.toString();     // Catch: Throwable -> L47
        HashMap r21 = new HashMap();     // Catch: Throwable -> L47
        r21.put("event", "long_and_short_hb_count");     // Catch: Throwable -> L47
        a("category_hb_count", r20, r21);     // Catch: Throwable -> L47
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] report short/long hb count events.");     // Catch: Throwable -> L47
    L34:
        if (m677f() == false) goto L61;
        String r22 = String.valueOf(this.f757a);
        String r23 = String.valueOf(System.currentTimeMillis());
        int r24 = this.f759a.getInt(a.g(), 0);
        if (r24 > 0) goto L53;
    L40:
        int r111 = 0;
    L41:
        int r25 = this.f759a.getInt(a.h(), r111);
        if (r25 > 0) goto L49;
    L45:
        this.f757a = System.currentTimeMillis();
        this.f759a.edit().putLong(a.i(), this.f757a).apply();
        return;
    L49:
        JSONObject r112 = new JSONObject();     // Catch: Throwable -> L48
        r112.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, "W");     // Catch: Throwable -> L48
        r112.put("ptc", r25);     // Catch: Throwable -> L48
        r112.put("start_time", r22);     // Catch: Throwable -> L48
        r112.put("end_time", r23);     // Catch: Throwable -> L48
        String r26 = r112.toString();     // Catch: Throwable -> L48
        HashMap r27 = new HashMap();     // Catch: Throwable -> L48
        r27.put("event", "ptc_event");     // Catch: Throwable -> L48
        a("category_lc_ptc", r26, r27);     // Catch: Throwable -> L48
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] report ping timeout count events of wifi network.");     // Catch: Throwable -> L48
    L44:
        this.f759a.edit().putInt(a.h(), 0).apply();
        goto L45
    L53:
        JSONObject r113 = new JSONObject();     // Catch: Throwable -> L39
        r113.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, "M");     // Catch: Throwable -> L39
        r113.put("ptc", r24);     // Catch: Throwable -> L39
        r113.put("start_time", r22);     // Catch: Throwable -> L39
        r113.put("end_time", r23);     // Catch: Throwable -> L39
        String r28 = r113.toString();     // Catch: Throwable -> L39
        HashMap r114 = new HashMap();     // Catch: Throwable -> L39
        r114.put("event", "ptc_event");     // Catch: Throwable -> L39
        a("category_lc_ptc", r28, r114);     // Catch: Throwable -> L39
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] report ping timeout count events of mobile network.");     // Catch: Throwable -> L39
        this.f759a.edit().putInt(a.g(), 0).apply();
    L39:
        r111 = 0;
        this.f759a.edit().putInt(a.g(), 0).apply();
        goto L41
    L61:
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m678a() {
        long r0 = com.xiaomi.push.by.b();
        boolean r3 = true;
        if (this.f765c == false) goto L14;
        if (m674b() == true) goto L14;
        if (at.a(this.f758a).a(db.bg.a(), true) == false) goto L9;
    L10:
        int r2 = a();
        if (r2 == (-1)) goto L14;
        r0 = r2;
        goto L14
    L9:
        if (b() >= System.currentTimeMillis()) goto L10;
    L14:
        if (TextUtils.isEmpty(this.f760a) == false) goto L16;
    L24:
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] ping interval:" + r0);
        return r0;
    L16:
        if ("WIFI-ID-UNKNOWN".equals(this.f760a) == true) goto L24;
        if (this.f756a != 1) goto L24;
        if (r0 < 300000) goto L23;
        r3 = false;
    L23:
        a(r3);
        goto L24
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m679a() {
    }

    public void a(int r5) {
        long r0 = System.currentTimeMillis() + ((long) (r5 * 1000));
        this.f759a.edit().putLong(a.j(), r0).apply();
    }

    public synchronized void a(NetworkInfo r5) {
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        if (d() == false) goto L25;
        String r1 = null;
        if (r5 != null) goto L8;
        b(null);     // Catch: Throwable -> L27
    L21:
        this.f756a = -1;     // Catch: Throwable -> L27
        goto L25
    L8:
        if (r5.getType() != 0) goto L16;
        String r6 = r5.getSubtypeName();     // Catch: Throwable -> L27
        if (TextUtils.isEmpty(r6) == false) goto L12;
    L14:
        b(r1);     // Catch: Throwable -> L27
        this.f756a = 0;     // Catch: Throwable -> L27
        goto L25
    L12:
        if (GrsBaseInfo.CountryCodeSource.UNKNOWN.equalsIgnoreCase(r6) == true) goto L14;
        r1 = "M-" + r6;     // Catch: Throwable -> L27
        goto L14
    L16:
        if (r5.getType() != 1) goto L18;
    L22:
        b("WIFI-ID-UNKNOWN");     // Catch: Throwable -> L27
        this.f756a = 1;     // Catch: Throwable -> L27
        goto L25
    L18:
        if (r5.getType() == 6) goto L22;
        b(null);     // Catch: Throwable -> L27
    L25:
        monitor-exit(this);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m680a(String r3) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L7;
        e();     // Catch: Throwable -> L13
    L7:
        if (d() == true) goto L9;
    L11:
        monitor-exit(this);
        return;
    L9:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        b("W-" + r3);     // Catch: Throwable -> L13
        goto L11
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m681b() {
        if (d() == false) goto L14;
        f();
        if (this.f762a == true) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(this.f760a) == false) goto L9;
        return;
    L9:
        if (this.f760a.equals(this.b) == false) goto L17;
        this.f761a.getAndIncrement();
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] ping timeout count:" + this.f761a);
        if (m673a() == false) goto L18;
        com.xiaomi.channel.commonutils.logger.b.m189a("[HB] change hb interval for net:" + this.f760a);
        c(this.f760a);
        this.f762a = false;
        this.f761a.getAndSet(0);
        d(this.f760a);
        return;
    L18:
        return;
    L17:
        return;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m682c() {
        if (d() == false) goto L6;
        this.b = this.f760a;
        return;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m683d() {
        if (d() == false) goto L8;
        g();
        if (this.f762a == false) goto L9;
        this.f761a.getAndSet(0);
        return;
    L9:
        return;
    }
}
