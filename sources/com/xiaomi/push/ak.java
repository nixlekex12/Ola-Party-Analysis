package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.channel.commonutils.android.Region;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ak {
    protected static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f87a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ak f88a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static boolean f89a;
    protected static final Map<String, ag> b = null;
    private static String c;
    private static String d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f90a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private aj f91a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected b f92a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f93a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<String, ah> f94a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final long f95b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f96b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private long f97c;

    public interface a {
        ak a(Context r1, aj r2, b r3, String r4);
    }

    public interface b {
        String a(String r1);
    }

    static {
        b = new HashMap();
        f89a = false;
    }

    protected ak(Context r8, aj r9, b r10, String r11) {
        this(r8, r9, r10, r11, null, null);
    }

    protected ak(Context r5, aj r6, b r7, String r8, String r9, String r10) {
        this.f94a = new HashMap();
        this.f93a = "0";
        this.f90a = 0;
        this.f95b = 15;
        this.f97c = 0;
        this.f96b = "isp_prov_city_country_ip";
        this.f92a = r7;
        if (r6 != null) goto L5;
        r6 = new al(this);
    L5:
        this.f91a = r6;
        this.f93a = r8;
        if (r9 != null) goto L9;
        r9 = r5.getPackageName();
    L9:
        c = r9;
        if (r10 != null) goto L13;
        r10 = f();
    L13:
        d = r10;
    }

    public static synchronized ak a() {
        monitor-enter(ak.class);
        ak r1 = f88a;     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        monitor-exit(ak.class);
        return r1;
    L9:
        throw new IllegalStateException("the host manager is not initialized yet.");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static String m260a() {
        Context r0 = a;
        if (r0 != null) goto L18;
        return "unknown";
    L18:
        ConnectivityManager r1 = (ConnectivityManager) r0.getSystemService("connectivity");     // Catch: Throwable -> L17
        if (r1 != null) goto L8;
        return "unknown";
    L8:
        NetworkInfo r2 = r1.getActiveNetworkInfo();     // Catch: Throwable -> L17
        if (r2 != null) goto L12;
        return "unknown";
    L12:
        if (r2.getType() != 1) goto L15;
        return "WIFI-UNKNOWN";
    L15:
        return r2.getTypeName() + "-" + r2.getSubtypeName();
    L17:
        return "unknown";
    }

    static String a(String r6) {
        int r0 = r6.length();     // Catch: UnsupportedEncodingException -> L11
        byte[] r1 = r6.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L11
        int r2 = 0;
    L4:
        if (r2 >= r1.length) goto L9;
        byte r3 = r1[r2];     // Catch: UnsupportedEncodingException -> L11
        int r4 = r3 & 240;     // Catch: UnsupportedEncodingException -> L11
        if (r4 == 240) goto L8;
        byte r5 = (byte) (((r3 >> 4) + r0) & 15);     // Catch: UnsupportedEncodingException -> L11
        r1[r2] = (byte) (((r3 & 15) ^ r5) | r4);     // Catch: UnsupportedEncodingException -> L11
    L8:
        r2 = r2 + 1;     // Catch: UnsupportedEncodingException -> L11
        goto L4
    L9:
        return new String(r1);
    L11:
        return r6;
    }

    private ArrayList<ag> a(ArrayList<String> r19) {
        m272f();
        Map<String, ah> r3 = this.f94a;
        monitor-enter(r3);
        m266a();     // Catch: Throwable -> L102
        Iterator<String> r0 = this.f94a.keySet().iterator();     // Catch: Throwable -> L102
    L6:
        if (r0.hasNext() == false) goto L10;
        String r4 = r0.next();     // Catch: Throwable -> L102
        if (r19.contains(r4) == true) goto L6;
        r19.add(r4);     // Catch: Throwable -> L102
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L102
        Map<String, ag> r5 = b;
        monitor-enter(r5);
        Object[] r1 = r5.values().toArray();     // Catch: Throwable -> L99
        int r6 = r1.length;     // Catch: Throwable -> L99
        int r7 = 0;
    L14:
        if (r7 >= r6) goto L19;
        ag r8 = (ag) r1[r7];     // Catch: Throwable -> L99
        if (r8.b() == true) goto L18;
        b.remove(r8.f84b);     // Catch: Throwable -> L99
    L18:
        r7 = r7 + 1;     // Catch: Throwable -> L99
        goto L14
    L19:
        monitor-exit(r5);     // Catch: Throwable -> L99
        if (r19.contains(m267b()) == true) goto L23;
        r19.add(m267b());
    L23:
        ArrayList<ag> r9 = new ArrayList(r19.size());
        int r2 = 0;
    L25:
        if (r2 >= r19.size()) goto L107;
        r9.add(null);
        r2 = r2 + 1;
        goto L25
    L107:
    L88:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("failed to get bucket " + e.getMessage());
    L90:
        int r10 = 0;
    L92:
        if (r10 >= r19.size()) goto L97;
        ag r11 = r9.get(r10);
        if (r11 == null) goto L96;
        a(r19.get(r10), r11);
    L96:
        r10 = r10 + 1;
        goto L92
    L97:
        m270d();
        return r9;
    L28:
        if (y.d(a) == false) goto L30;
        String r12 = "wifi";
    L31:
        String r13 = a(r19, r12, this.f93a, true);     // Catch: Exception -> L88
        if (TextUtils.isEmpty(r13) == true) goto L90;
        JSONObject r14 = new JSONObject(r13);     // Catch: Exception -> L88
        com.xiaomi.channel.commonutils.logger.b.b(r13);     // Catch: Exception -> L88
        if ("OK".equalsIgnoreCase(r14.getString("S")) == false) goto L90;
        JSONObject r15 = r14.getJSONObject("R");     // Catch: Exception -> L88
        String r16 = r15.getString("province");     // Catch: Exception -> L88
        String r17 = r15.getString("city");     // Catch: Exception -> L88
        String r18 = r15.getString("isp");     // Catch: Exception -> L88
        String r20 = r15.getString("ip");     // Catch: Exception -> L88
        String r110 = r15.getString("country");     // Catch: Exception -> L88
        JSONObject r21 = r15.getJSONObject(r12);     // Catch: Exception -> L88
        com.xiaomi.channel.commonutils.logger.b.c("get bucket: net=" + r18 + ", hosts=" + r21.toString());     // Catch: Exception -> L88
        int r111 = 0;
    L37:
        if (r111 >= r19.size()) goto L60;
        String r112 = r19.get(r111);     // Catch: Exception -> L88
        JSONArray r113 = r21.optJSONArray(r112);     // Catch: Exception -> L88
        if (r113 != null) goto L41;
        com.xiaomi.channel.commonutils.logger.b.m189a("no bucket found for " + r112);     // Catch: Exception -> L88
        JSONObject r114 = r21;
    L59:
        r111 = r111 + 1;     // Catch: Exception -> L88
        r21 = r114;
        goto L37
    L41:
        ag r22 = new ag(r112);     // Catch: Exception -> L88
        int r115 = 0;
    L43:
        if (r115 >= r113.length()) goto L49;
        String r116 = r113.getString(r115);     // Catch: Exception -> L88
        if (TextUtils.isEmpty(r116) == true) goto L48;
        r22.a(new ap(r116, r113.length() - r115));     // Catch: Exception -> L88
    L48:
        r115 = r115 + 1;     // Catch: Exception -> L88
        r21 = r21;
        goto L43
    L49:
        r114 = r21;
        r9.set(r111, r22);     // Catch: Exception -> L88
        r22.g = r110;     // Catch: Exception -> L88
        r22.c = r16;     // Catch: Exception -> L88
        r22.e = r18;     // Catch: Exception -> L88
        r22.f = r20;     // Catch: Exception -> L88
        r22.d = r17;     // Catch: Exception -> L88
        if (r15.has("stat-percent") == false) goto L53;
        r22.a(r15.getDouble("stat-percent"));     // Catch: Exception -> L88
    L53:
        if (r15.has("stat-domain") == false) goto L56;
        r22.b(r15.getString("stat-domain"));     // Catch: Exception -> L88
    L56:
        if (r15.has(RemoteMessageConst.TTL) == false) goto L58;
        r22.a(((long) r15.getInt(RemoteMessageConst.TTL)) * 1000);     // Catch: Exception -> L88
    L58:
        m265a(r22.a());     // Catch: Exception -> L88
        goto L59
    L60:
        JSONObject r23 = r15.optJSONObject("reserved");     // Catch: Exception -> L88
        if (r23 == null) goto L90;
        long r24 = 604800000;
        if (r15.has("reserved-ttl") == false) goto L65;
        r24 = ((long) r15.getInt("reserved-ttl")) * 1000;     // Catch: Exception -> L88
    L65:
        Iterator<String> r25 = r23.keys();     // Catch: Exception -> L88
    L67:
        if (r25.hasNext() == false) goto L90;
        String r26 = r25.next();     // Catch: Exception -> L88
        JSONArray r27 = r23.optJSONArray(r26);     // Catch: Exception -> L88
        if (r27 == null) goto L70;
        ag r28 = new ag(r26);     // Catch: Exception -> L88
        r28.a(r24);     // Catch: Exception -> L88
        int r117 = 0;
    L73:
        if (r117 >= r27.length()) goto L78;
        String r118 = r27.getString(r117);     // Catch: Exception -> L88
        if (TextUtils.isEmpty(r118) == true) goto L77;
        r28.a(new ap(r118, r27.length() - r117));     // Catch: Exception -> L88
    L77:
        r117 = r117 + 1;     // Catch: Exception -> L88
        goto L73
    L78:
        Map<String, ag> r29 = b;     // Catch: Exception -> L88
        monitor-enter(r29);     // Catch: Exception -> L88
        if (this.f91a.a(r26) == false) goto L83;
        r29.put(r26, r28);     // Catch: Throwable -> L85
    L83:
        monitor-exit(r29);     // Catch: Throwable -> L85
        goto L67
    L85:
        th = move-exception;
        throw th;     // Catch: Exception -> L88
    L70:
        com.xiaomi.channel.commonutils.logger.b.m189a("no bucket found for " + r26);     // Catch: Exception -> L88
        goto L67
    L30:
        r12 = "wap";
    L99:
        th = move-exception;
        throw th;
    L102:
        th = move-exception;
        throw th;
    }

    public static synchronized void a(Context r9, aj r10, b r11, String r12, String r13, String r14) {
        monitor-enter(ak.class);
        Context r1 = r9.getApplicationContext();     // Catch: Throwable -> L15
        a = r1;     // Catch: Throwable -> L15
        if (r1 != null) goto L8;
        a = r9;     // Catch: Throwable -> L15
    L8:
        if (f88a != null) goto L13;
        a r2 = f87a;     // Catch: Throwable -> L15
        if (r2 != null) goto L12;
        f88a = new ak(r9, r10, r11, r12, r13, r14);     // Catch: Throwable -> L15
        goto L13
    L12:
        f88a = r2.a(r9, r10, r11, r12);     // Catch: Throwable -> L15
    L13:
        monitor-exit(ak.class);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public static synchronized void a(a r1) {
        monitor-enter(ak.class);
        f87a = r1;     // Catch: Throwable -> L7
        f88a = null;     // Catch: Throwable -> L7
        monitor-exit(ak.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void a(String r4, String r5) {
        Map<String, ag> r0 = b;
        ag r1 = r0.get(r4);
        monitor-enter(r0);
        if (r1 != null) goto L6;
        ag r2 = new ag(r4);     // Catch: Throwable -> L9
        r2.a(604800000);     // Catch: Throwable -> L9
        r2.m253a(r5);     // Catch: Throwable -> L9
        r0.put(r4, r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L6:
        r1.m253a(r5);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private byte[] m261a() {
        return ac.m248a(a.getPackageName() + "_key_salt");
    }

    public static void b() {
        ak r0 = a();
        r0.g();
        r0.m264a();
        r0.m270d();
        com.xiaomi.channel.commonutils.logger.b.m189a("region changed so clear cached hosts");
    }

    private String e() {
        return "host_fallbacks";
    }

    private String f() {
        PackageInfo r0 = a.getPackageManager().getPackageInfo(a.getPackageName(), 16384);     // Catch: Exception -> L8
        if (r0 == null) goto L6;
        return r0.versionName;
    L6:
        return "0";
    L11:
        return "0";
    }

    private void g() {
        Map<String, ag> r0 = b;
        monitor-enter(r0);
        r0.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ag m262a(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        return a(new URL(r2).getHost(), true);
    L7:
        throw new IllegalArgumentException("the url is empty");
    }

    public ag a(String r3, boolean r4) {
        if (TextUtils.isEmpty(r3) == true) goto L22;
        if (this.f91a.a(r3) == true) goto L8;
        return null;
    L8:
        ag r0 = c(r3);
        if (r0 != null) goto L11;
    L13:
        if (r4 == false) goto L20;
        if (y.m704a(a) == false) goto L20;
        ag r5 = e(r3);
        if (r5 == null) goto L20;
        return r5;
    L20:
        return new am(this, r3, r0);
    L11:
        if (r0.b() == false) goto L13;
        return r0;
    L22:
        throw new IllegalArgumentException("the host is empty");
    }

    protected String a(ArrayList<String> r7, String r8, String r9, boolean r10) {
        ArrayList<String> r11 = new ArrayList();
        ArrayList r0 = new ArrayList();
        if (r8.equals("wap") == false) goto L5;
        r0.add(new v("conpt", a(y.m701a(a))));
    L5:
        if (r10 == false) goto L7;
        r0.add(new v("reserved", "1"));
    L7:
        r0.add(new v("list", ad.a(r7, ",")));
        r0.add(new v("countrycode", com.xiaomi.push.service.a.a(a).b()));
        r0.add(new v("push_sdk_vc", String.valueOf(BuildConfig.VERSION_CODE)));
        ag r12 = c(m267b());
        String r13 = String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", new Object[]{m267b()});
        if (r12 != null) goto L22;
        r11.add(r13);
        Map<String, ag> r14 = b;
        monitor-enter(r14);
        ag r15 = r14.get(m267b());     // Catch: Throwable -> L19
        if (r15 == null) goto L17;
        Iterator<String> r16 = r15.a(true).iterator();     // Catch: Throwable -> L19
    L15:
        if (r16.hasNext() == false) goto L17;
        r11.add(String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", new Object[]{r16.next()}));     // Catch: Throwable -> L19
    L17:
        monitor-exit(r14);     // Catch: Throwable -> L19
    L23:
        Iterator<String> r17 = r11.iterator();
        IOException e = null;
    L25:
        if (r17.hasNext() == false) goto L38;
        Uri.Builder r18 = Uri.parse(r17.next()).buildUpon();
        Iterator r19 = r0.iterator();
    L28:
        if (r19.hasNext() == false) goto L42;
        x r1 = (x) r19.next();
        r18.appendQueryParameter(r1.a(), r1.b());
        goto L28
    L42:
        b r110 = this.f92a;     // Catch: IOException -> L36
        if (r110 != null) goto L35;
        return y.a(a, new URL(r18.toString()));
    L35:
        return r110.a(r18.toString());
    L36:
        e = e;
        goto L25
    L38:
        if (e != null) goto L40;
        return null;
    L40:
        com.xiaomi.channel.commonutils.logger.b.m189a("network exception: " + e.getMessage());
        throw e;
    L19:
        th = move-exception;
        throw th;
    L22:
        r11 = r12.a(r13);
        goto L23
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected JSONObject m263a() {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L15
        r1.put("ver", 2);     // Catch: Throwable -> L15
        JSONArray r2 = new JSONArray();     // Catch: Throwable -> L15
        Iterator<ah> r3 = this.f94a.values().iterator();     // Catch: Throwable -> L15
    L6:
        if (r3.hasNext() == false) goto L8;
        r2.put(r3.next().m257a());     // Catch: Throwable -> L15
        goto L6
    L8:
        r1.put(RemoteMessageConst.DATA, r2);     // Catch: Throwable -> L15
        JSONArray r4 = new JSONArray();     // Catch: Throwable -> L15
        Iterator<ag> r5 = b.values().iterator();     // Catch: Throwable -> L15
    L10:
        if (r5.hasNext() == false) goto L12;
        r4.put(r5.next().m252a());     // Catch: Throwable -> L15
        goto L10
    L12:
        r1.put("reserved", r4);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r1;
    L15:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m264a() {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        this.f94a.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m265a(String r1) {
        this.f96b = r1;
    }

    public void a(String r4, ag r5) {
        if (TextUtils.isEmpty(r4) == true) goto L20;
        if (r5 == null) goto L20;
        if (this.f91a.a(r4) == false) goto L18;
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        m266a();     // Catch: Throwable -> L15
        if (this.f94a.containsKey(r4) == false) goto L12;
        this.f94a.get(r4).a(r5);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        ah r1 = new ah(r4);     // Catch: Throwable -> L15
        r1.a(r5);     // Catch: Throwable -> L15
        this.f94a.put(r4, r1);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L18:
        return;
    L20:
        throw new IllegalArgumentException("the argument is invalid " + r4 + ", " + r5);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean m266a() {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (f89a == true) goto L17;
        f89a = true;     // Catch: Throwable -> L19
        this.f94a.clear();     // Catch: Throwable -> L19
        String r1 = c();     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r1) == true) goto L14;
        m268b(r1);     // Catch: Throwable -> L12
        com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L19
        return true;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return false;
    L12:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("load bucket failure: " + th.getMessage());     // Catch: Throwable -> L19
        goto L14
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return true;
    }

    public ag b(String r2) {
        return a(r2, true);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected String m267b() {
        String r0 = com.xiaomi.push.service.a.a(a).a();
        if (TextUtils.isEmpty(r0) == false) goto L6;
        return "resolver.msg.global.xiaomi.net";
    L6:
        if (Region.Global.name().equals(r0) == false) goto L9;
        return "resolver.msg.global.xiaomi.net";
    L9:
        if (Region.Europe.name().equals(r0) == false) goto L13;
        return "fr.resolver.msg.global.xiaomi.net";
    L13:
        if (Region.Russia.name().equals(r0) == false) goto L17;
        return "ru.resolver.msg.global.xiaomi.net";
    L17:
        if (Region.India.name().equals(r0) == false) goto L20;
        return "mb.resolver.msg.global.xiaomi.net";
    L20:
        return "resolver.msg.global.xiaomi.net";
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m268b(String r8) {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        this.f94a.clear();     // Catch: Throwable -> L26
        JSONObject r1 = new JSONObject(r8);     // Catch: Throwable -> L26
        if (r1.optInt("ver") != 2) goto L25;
        JSONArray r9 = r1.optJSONArray(RemoteMessageConst.DATA);     // Catch: Throwable -> L26
        int r2 = 0;
        if (r9 == null) goto L12;
        int r3 = 0;
    L10:
        if (r3 >= r9.length()) goto L12;
        ah r4 = new ah().a(r9.getJSONObject(r3));     // Catch: Throwable -> L26
        this.f94a.put(r4.m255a(), r4);     // Catch: Throwable -> L26
        r3 = r3 + 1;     // Catch: Throwable -> L26
    L12:
        JSONArray r10 = r1.optJSONArray("reserved");     // Catch: Throwable -> L26
        if (r10 != null) goto L15;
    L22:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L15:
        if (r2 >= r10.length()) goto L22;
        JSONObject r5 = r10.getJSONObject(r2);     // Catch: Throwable -> L26
        String r6 = r5.optString("host");     // Catch: Throwable -> L26
        if (TextUtils.isEmpty(r6) == true) goto L21;
        ag r7 = new ag(r6).a(r5);     // Catch: JSONException -> L20 Throwable -> L26
        b.put(r7.f84b, r7);     // Catch: JSONException -> L20 Throwable -> L26
        com.xiaomi.channel.commonutils.logger.b.m189a("load local reserved host for " + r7.f84b);     // Catch: JSONException -> L20 Throwable -> L26
    L20:
        com.xiaomi.channel.commonutils.logger.b.m189a("parse reserved host fail.");     // Catch: Throwable -> L26
    L21:
        r2 = r2 + 1;     // Catch: Throwable -> L26
        goto L15
    L25:
        throw new JSONException("Bad version");     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    protected ag c(String r3) {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        m266a();     // Catch: Throwable -> L12
        ah r4 = this.f94a.get(r3);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        if (r4 == null) goto L10;
        ag r5 = r4.a();
        if (r5 == null) goto L17;
        return r5;
    L17:
        return null;
    L10:
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    protected String c() {
        File r1 = new File(a.getFilesDir(), e());     // Catch: Throwable -> L15
        if (r1.isFile() == false) goto L14;
        FileInputStream r2 = new FileInputStream(r1);     // Catch: Throwable -> L15
        BufferedInputStream r3 = new BufferedInputStream(r2);     // Catch: Throwable -> L12
        String r4 = new String(com.xiaomi.channel.commonutils.android.b.a(m261a(), h.a(r3)), StandardCharsets.UTF_8);     // Catch: Throwable -> L10
        com.xiaomi.channel.commonutils.logger.b.b("load host fallbacks = " + r4);     // Catch: Throwable -> L10
        h.a(r3);
        h.a(r2);
        return r4;
    L10:
        th = th;
    L27:
        com.xiaomi.channel.commonutils.logger.b.m189a("load host exception " + th.getMessage());     // Catch: Throwable -> L20
        h.a(r3);
        h.a(r2);
    L19:
        return null;
    L20:
        th = move-exception;
        h.a(r3);
        h.a(r2);
        throw th;
    L12:
        th = th;
        r3 = null;
        goto L27
    L14:
        h.a(null);
        h.a(null);
    L15:
        th = th;
        r3 = null;
        r2 = null;
        goto L27
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m269c() {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        m266a();     // Catch: Throwable -> L21
        ArrayList<String> r1 = new ArrayList(this.f94a.keySet());     // Catch: Throwable -> L21
        int r2 = r1.size() - 1;     // Catch: Throwable -> L21
    L5:
        if (r2 < 0) goto L12;
        ah r3 = this.f94a.get(r1.get(r2));     // Catch: Throwable -> L21
        if (r3 == null) goto L11;
        if (r3.a() == null) goto L11;
        r1.remove(r2);     // Catch: Throwable -> L21
    L11:
        r2 = r2 - 1;     // Catch: Throwable -> L21
        goto L5
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L21
        ArrayList<ag> r4 = a(r1);
        int r5 = 0;
    L15:
        if (r5 >= r1.size()) goto L20;
        if (r4.get(r5) == null) goto L19;
        a(r1.get(r5), r4.get(r5));
    L19:
        r5 = r5 + 1;
        goto L15
    L20:
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public ag d(String r2) {
        Map<String, ag> r0 = b;
        monitor-enter(r0);
        ag r3 = r0.get(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    protected String d() {
        if ("com.xiaomi.xmsf".equals(c) == false) goto L7;
        return c;
    L7:
        return c + ":pushservice";
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m270d() {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        BufferedOutputStream r1 = null;
        String r2 = m263a().toString();     // Catch: Throwable -> L21 Exception -> L24
        com.xiaomi.channel.commonutils.logger.b.b("persist host fallbacks = " + r2);     // Catch: Throwable -> L21 Exception -> L24
        if (TextUtils.isEmpty(r2) == true) goto L17;
        FileOutputStream r3 = a.openFileOutput(e(), 0);     // Catch: Throwable -> L21 Exception -> L24
    L42:
        BufferedOutputStream r4 = new BufferedOutputStream(r3);     // Catch: Throwable -> L13 Exception -> L15
        r4.write(com.xiaomi.channel.commonutils.android.b.b(m261a(), r2.getBytes(StandardCharsets.UTF_8)));     // Catch: Exception -> L11 Throwable -> L31
        r4.flush();     // Catch: Exception -> L11 Throwable -> L31
        r1 = r4;
    L18:
        h.a(r1);     // Catch: Throwable -> L34
    L19:
        h.a(r3);     // Catch: Throwable -> L34
        monitor-exit(r0);     // Catch: Throwable -> L34
        return;
    L11:
        Exception e = e;
    L27:
        com.xiaomi.channel.commonutils.logger.b.m189a("persist bucket failure: " + e.getMessage());     // Catch: Throwable -> L31
        h.a(r4);     // Catch: Throwable -> L34
        goto L19
    L15:
        e = e;
        r4 = null;
    L26:
        e = e;
    L13:
        th = th;
        Closeable r5 = null;
    L23:
        th = th;
    L32:
        h.a(r5);     // Catch: Throwable -> L34
        h.a(r3);     // Catch: Throwable -> L34
        throw th;     // Catch: Throwable -> L34
    L17:
        r3 = null;
    L31:
        th = th;
    L24:
        e = e;
        r3 = null;
        r4 = null;
    L21:
        th = th;
        r3 = null;
        r5 = null;
    L34:
        th = move-exception;
        throw th;
    }

    protected ag e(String r7) {
        if ((System.currentTimeMillis() - this.f97c) <= ((this.f90a * 60) * 1000)) goto L13;
        this.f97c = System.currentTimeMillis();
        ArrayList<String> r0 = new ArrayList();
        r0.add(r7);
        ag r8 = a(r0).get(0);
        if (r8 == null) goto L8;
        this.f90a = 0;
        return r8;
    L8:
        long r1 = this.f90a;
        if (r1 >= 15) goto L14;
        this.f90a = r1 + 1;
        return null;
    L14:
        return null;
    L13:
        return null;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public void m271e() {
        String r1 = d();
        File r2 = new File(a.getFilesDir(), r1);     // Catch: Exception -> L12
        if (r2.exists() == false) goto L10;
        boolean r3 = r2.delete();     // Catch: Exception -> L12
        StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L12
        r4.append("Delete old host fallbacks file ");     // Catch: Exception -> L12
        r4.append(r1);     // Catch: Exception -> L12
        if (r3 == false) goto L8;
        String r5 = " successful.";
    L9:
        r4.append(r5);     // Catch: Exception -> L12
        com.xiaomi.channel.commonutils.logger.b.m189a(r4.toString());     // Catch: Exception -> L12
    L15:
        return;
    L8:
        r5 = " failed.";
        goto L9
    L10:
        com.xiaomi.channel.commonutils.logger.b.b("Old host fallbacks file " + r1 + " does not exist.");     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("Delete old host fallbacks file " + r1 + " error: " + e.getMessage());
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public void m272f() {
        Map<String, ah> r0 = this.f94a;
        monitor-enter(r0);
        Iterator<ah> r1 = this.f94a.values().iterator();     // Catch: Throwable -> L20
    L6:
        if (r1.hasNext() == false) goto L9;
        r1.next().a(true);     // Catch: Throwable -> L20
    L9:
        boolean r2 = false;
    L10:
        if (r2 == true) goto L18;
        Iterator<String> r3 = this.f94a.keySet().iterator();     // Catch: Throwable -> L20
    L13:
        if (r3.hasNext() == false) goto L17;
        String r4 = r3.next();     // Catch: Throwable -> L20
        if (this.f94a.get(r4).m256a().isEmpty() == false) goto L13;
        this.f94a.remove(r4);     // Catch: Throwable -> L20
        goto L9
    L17:
        r2 = true;
        goto L10
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }
}
