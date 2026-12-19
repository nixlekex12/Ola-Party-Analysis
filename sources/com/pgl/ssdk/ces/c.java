package com.pgl.ssdk.ces;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.browser.customtabs.g;
import androidx.core.os.e;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import com.pgl.ssdk.A;
import com.pgl.ssdk.AbstractC3974c;
import com.pgl.ssdk.B;
import com.pgl.ssdk.C;
import com.pgl.ssdk.C3988q;
import com.pgl.ssdk.C3992v;
import com.pgl.ssdk.D;
import com.pgl.ssdk.F;
import com.pgl.ssdk.H;
import com.pgl.ssdk.K;
import com.pgl.ssdk.L;
import com.pgl.ssdk.M;
import com.pgl.ssdk.Q;
import com.pgl.ssdk.S;
import com.pgl.ssdk.x;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static volatile c h = null;
    private static boolean i = false;
    private static Map<String, Object> j = null;
    private static int k = 1;
    private static K.a l;
    public Context a;
    private String b;
    private int c;
    private int d;
    private String e;
    private String f;
    private String g;

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3992v.a(C3992v.b());
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            D.a(this.a.a).a();
            C.a(this.a.a).a();
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.c$c, reason: collision with other inner class name */
    class RunnableC0600c implements Runnable {
        final /* synthetic */ c a;

        RunnableC0600c(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.b(this.a.a);
        }
    }

    private c(Context r2, String r3) {
        this.e = null;
        this.f = null;
        this.g = null;
        this.a = r2;
        this.b = r3;
    }

    public static c a(Context r5, String r6, int r7, int r8, int r9) {
        if (h != null) goto L39;
        monitor-enter(c.class);
    L35:
        th = move-exception;
        throw th;
    L7:
        if (h == null) goto L9;
    L33:
        monitor-exit(c.class);     // Catch: Throwable -> L35
        goto L39
    L9:
        if (r5 == null) goto L40;
    L16:
        if (r5 != null) goto L20;
        k = 4;     // Catch: Throwable -> L35
        monitor-exit(c.class);
        return null;
    L20:
        F.a = r7;     // Catch: Throwable -> L35
        K.a r10 = K.a(r5, "nms");     // Catch: Throwable -> L35
        if (r10 == null) goto L25;
        k = r10.a;     // Catch: Throwable -> L35
        l = r10;     // Catch: Throwable -> L35
        monitor-exit(c.class);
        return null;
    L25:
        c r11 = new c(r5, r6);     // Catch: Throwable -> L35
        h = r11;     // Catch: Throwable -> L35
        r11.c = r8;     // Catch: Throwable -> L35
        h.d = r9;     // Catch: Throwable -> L35
        h.a(r5);     // Catch: Throwable -> L35
        c r12 = h;     // Catch: Throwable -> L35
        String r13 = L.a(r5, "iid", "");     // Catch: Throwable -> L35
        if (TextUtils.isEmpty(r13) == false) goto L28;
        r13 = UUID.randomUUID().toString();     // Catch: Throwable -> L35
        L.b(r5, "iid", r13);     // Catch: Throwable -> L35
    L28:
        r12.getClass();
        if (TextUtils.isEmpty(r13) == true) goto L32;
        com.pgl.ssdk.ces.a.meta(LocationRequest.PRIORITY_LOW_POWER, null, r13);     // Catch: Throwable -> L35
    L32:
        C3992v.b(r5);     // Catch: Throwable -> L35
        k = 0;     // Catch: Throwable -> L35
        AbstractC3974c.a(new a());     // Catch: Throwable -> L35
        goto L33
    L40:
    L14:
        Application r14 = null;
    L15:
        r5 = r14.getApplicationContext();     // Catch: Throwable -> L35
        goto L16
    L12:
        r14 = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);     // Catch: Throwable -> L14
    L39:
        return h;
    }

    private void a(Context r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (i == false) goto L49;
        return;
    L49:
        com.pgl.ssdk.ces.a.meta(101, null, "1");     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, null, this.b);     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.c));     // Catch: Throwable -> L44
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L44
        r1.append(x.c(r6));     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(LocationRequest.PRIORITY_NO_POWER, null, r1.toString());     // Catch: Throwable -> L44
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L44
        String r2 = r6.getPackageName();     // Catch: Throwable -> L9
    L10:
        String r3 = "";
        if (r2 != null) goto L13;
        String r4 = "";
    L14:
        r0.append(r4);     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(106, null, r0.toString());     // Catch: Throwable -> L44
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L44
        String r7 = r6.getFilesDir().getAbsolutePath();     // Catch: Throwable -> L17
    L18:
        if (r7 != null) goto L20;
        String r8 = "";
    L21:
        r5.append(r8);     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(107, null, r5.toString());     // Catch: Throwable -> L44
        StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L44
        String r10 = r6.getApplicationInfo().sourceDir;     // Catch: Throwable -> L24
    L25:
        if (r10 != null) goto L27;
        String r11 = "";
    L28:
        r9.append(r11);     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(108, null, r9.toString());     // Catch: Throwable -> L44
        StringBuilder r12 = new StringBuilder();     // Catch: Throwable -> L44
        String r13 = Environment.getExternalStorageDirectory().getAbsolutePath();     // Catch: Throwable -> L31
    L32:
        if (r13 != null) goto L34;
        String r14 = "";
    L35:
        r12.append(r14);     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(109, null, r12.toString());     // Catch: Throwable -> L44
        StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L44
        String r16 = Environment.getDataDirectory().getPath();     // Catch: Throwable -> L38
    L39:
        if (r16 == null) goto L42;
        r3 = r16.trim();     // Catch: Throwable -> L44
    L42:
        r15.append(r3);     // Catch: Throwable -> L44
        com.pgl.ssdk.ces.a.meta(110, null, r15.toString());     // Catch: Throwable -> L44
        i = true;     // Catch: Throwable -> L44
        return;
    L38:
        r16 = null;
        goto L39
    L34:
        r14 = r13.trim();     // Catch: Throwable -> L44
    L31:
        r13 = null;
        goto L32
    L27:
        r11 = r10.trim();     // Catch: Throwable -> L44
    L24:
        r10 = null;
        goto L25
    L20:
        r8 = r7.trim();     // Catch: Throwable -> L44
    L17:
        r7 = null;
        goto L18
    L13:
        r4 = r2.trim();     // Catch: Throwable -> L44
    L9:
        r2 = null;
    }

    public static String d() {
        if (h != null) goto L5;
        return null;
    L5:
        return h.b;
    }

    public static String e() {
        if (h != null) goto L5;
        return null;
    L5:
        return h.e;
    }

    public static int f() {
        return k;
    }

    public static c g() {
        return h;
    }

    public static K.a h() {
        return l;
    }

    public Object a(int r8, Object r9) {
        String r1 = null;
        if (r8 == 123) goto L183;
        boolean r3 = false;
        if (r8 != 121) goto L13;
        if (Build.VERSION.SDK_INT < 24) goto L10;
        Locale r10 = g.a(e.a(), 0);
    L184:
        return r10.getLanguage();
    L10:
        r10 = Locale.getDefault();
        goto L184
    L13:
        if (r8 != 122) goto L20;
        r1 = TimeZone.getDefault().getDisplayName(false, 0);     // Catch: Throwable -> L16
    L17:
        if (r1 != null) goto L186;
        return "";
    L186:
        return r1.trim();
    L20:
        if (r8 != 126) goto L23;
        return z.a(this.a);
    L23:
        if (r8 != 128) goto L25;
        return "";
    L25:
        if (r8 != 120) goto L28;
        return y.b();
    L28:
        if (r8 != 124) goto L31;
        return "[]";
    L31:
        if (r8 == 130) goto L153;
        if (r8 != 145) goto L52;
        Context r11 = this.a;
        WifiManager r12 = (WifiManager) r11.getApplicationContext().getSystemService("wifi");
        String r2 = "1";
        if (r12 == null) goto L42;
        StringBuilder r4 = new StringBuilder();
        r4.append("");
        if (r12.isWifiEnabled() == false) goto L40;
        String r13 = "1";
    L41:
        r4.append(r13);
        String r14 = r4.toString();
    L43:
        TelephonyManager r15 = (TelephonyManager) r11.getSystemService("phone");
        if (r15 == null) goto L192;
        StringBuilder r0 = new StringBuilder();
        r0.append(r14);
        if (r15.getSimState() == 5) goto L49;
        r2 = "0";
    L49:
        r0.append(r2);
        return r0.toString();
    L192:
        return r14 + "0";
    L40:
        r13 = "0";
        goto L41
    L42:
        r14 = "0";
        goto L43
    L52:
        if (r8 != 125) goto L54;
        return "";
    L54:
        if (r8 != 129) goto L57;
        return A.b(this.a);
    L57:
        if (r8 != 141) goto L63;
        Context r16 = this.a;
        int r17 = -1;
        if (r16 == null) goto L195;
        r17 = Settings.System.getInt(r16.getContentResolver(), "screen_brightness", -1);     // Catch: Throwable -> L154
    L195:
        return String.valueOf(r17);
    L63:
        if (r8 != 131) goto L66;
        return S.a();
    L66:
        if (r8 != 132) goto L69;
        a((String) r9);
        goto L153
    L69:
        if (r8 != 134) goto L72;
        return D.a(this.a).b();
    L72:
        if (r8 != 140) goto L75;
        return C.a(this.a).c();
    L75:
        if (r8 != 144) goto L78;
        return C.a(this.a).b();
    L78:
        if (r8 != 133) goto L174;
        JSONObject r18 = new JSONObject();     // Catch: Throwable -> L88
        Iterator<Map.Entry<String, Object>> r19 = j.entrySet().iterator();     // Catch: Throwable -> L88
    L81:
        if (r19.hasNext() == false) goto L86;
        Map.Entry<String, Object> r5 = r19.next();     // Catch: Throwable -> L88
        if (r5.getValue() == null) goto L84;
        r18.put(r5.getKey(), r5.getValue());     // Catch: Throwable -> L88
        goto L81
    L84:
        r18.put(r5.getKey(), "");     // Catch: Throwable -> L88
        goto L81
    L86:
        r1 = r18.toString();     // Catch: Throwable -> L88
    L89:
        if (r1 != null) goto L186;
        return "{}";
    L174:
        if (r8 != 135) goto L100;
        byte[] r20 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 64).signatures[0].toByteArray();     // Catch: Throwable -> L157
        MessageDigest r21 = MessageDigest.getInstance("SHA1");     // Catch: Throwable -> L157
        if (r21 == null) goto L153;
        byte[] r22 = r21.digest(r20);     // Catch: Throwable -> L157
        StringBuilder r23 = new StringBuilder();     // Catch: Throwable -> L157
        int r6 = r22.length;     // Catch: Throwable -> L157
        int r7 = 0;
    L96:
        if (r7 >= r6) goto L98;
        r23.append(Integer.toHexString((r22[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3).toUpperCase());     // Catch: Throwable -> L157
        r23.append(":");     // Catch: Throwable -> L157
        r7 = r7 + 1;     // Catch: Throwable -> L157
        goto L96
    L98:
        Object r24 = r23.substring(0, r23.length() - 1);     // Catch: Throwable -> L157
    L201:
        return r24;
    L100:
        if (r8 != 136) goto L104;
        r24 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 64).signatures[0].toByteArray();     // Catch: Throwable -> L157
        goto L201
    L104:
        if (r8 != 201) goto L112;
        r1 = Settings.Secure.getString(this.a.getContentResolver(), "android_id");     // Catch: Throwable -> L108
    L109:
        if (r1 != null) goto L186;
        return "";
    L112:
        if (r8 != 202) goto L114;
        return "";
    L114:
        if (r8 != 236) goto L122;
        return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", new Class[]{String.class}).invoke(null, new Object[]{(String) r9});
    L182:
        return null;
    L122:
        if (r8 != 142) goto L130;
        r1 = this.a.getPackageResourcePath();     // Catch: Throwable -> L126
    L127:
        if (r1 != null) goto L186;
        return "";
    L130:
        if (r8 != 143) goto L133;
        return B.b(this.a);
    L133:
        if (r8 != 146) goto L138;
        return C3988q.b();
    L136:
        return null;
    L138:
        if (r8 != 147) goto L153;
        Context r25 = this.a;
        PackageManager r26 = r25.getPackageManager();     // Catch: Throwable -> L156
        Intent r27 = new Intent("android.intent.action.MAIN", null);     // Catch: Throwable -> L156
        r27.addCategory("android.intent.category.LAUNCHER");     // Catch: Throwable -> L156
        r27.setPackage(r25.getPackageName());     // Catch: Throwable -> L156
        List<ResolveInfo> r28 = r26.queryIntentActivities(r27, 0);     // Catch: Throwable -> L156
        if (r28 == null) goto L205;
        if (r28.isEmpty() == true) goto L205;
        ResolveInfo r29 = r28.get(0);     // Catch: Throwable -> L156
        if (r29 == null) goto L205;
        ActivityInfo r30 = r29.activityInfo;     // Catch: Throwable -> L156
        int r31 = r26.getComponentEnabledSetting(new ComponentName(r30.packageName, r30.name));     // Catch: Throwable -> L156
        if (r31 == 0) goto L150;
        if (r31 == 1) goto L150;
    L205:
        return Boolean.valueOf(r3);
    L150:
        r3 = true;
    L153:
        return null;
    L183:
        return B.a(this.a);
    }

    public void a() {
        AbstractC3974c.a(new b(this));
    }

    public void a(String r6) {
        if ("CZL-L1st".equals(r6) == false) goto L5;
        long r0 = 10000;
    L6:
        Q r2 = M.a().c();     // Catch: Throwable -> L11
        if (r2 == null) goto L9;
        r2.postDelayed(new d(this.a, r6), r0);     // Catch: Throwable -> L11
    L9:
        AbstractC3974c.a(new b(this));     // Catch: Throwable -> L11
        C3992v.a();     // Catch: Throwable -> L11
        return;
    L5:
        r0 = 0;
    }

    public void a(String r3, String r4, String r5, String r6) {
        this.e = r4;
        this.f = r5;
        com.pgl.ssdk.ces.a.meta(113, null, r3);
        com.pgl.ssdk.ces.a.meta(112, null, r5);
        com.pgl.ssdk.ces.a.meta(103, null, r4);
        com.pgl.ssdk.ces.a.meta(111, null, r6);
        H.b();     // Catch: Throwable -> L5
        S.a(this.a, this.b);     // Catch: Throwable -> L5
        a("CZL-L1st");     // Catch: Throwable -> L5
        return;
    }

    public void a(Map<String, Object> r1) {
        if (r1 == null) goto L5;
        j = r1;
        return;
    }

    public void b() {
        Map<String, Object> r0 = j;
        if (r0 == null) goto L32;
        Object r1 = r0.get("check_clz");
        if ((r1 instanceof String) == false) goto L33;
        String r2 = (String) r1;
        if (TextUtils.isEmpty(r2) == true) goto L9;
        String[] r3 = r2.split("//");
    L10:
        ArrayList r4 = new ArrayList();
        if (r3 == null) goto L20;
        if (r3.length <= 0) goto L20;
        int r5 = r3.length;
        int r6 = 0;
    L15:
        if (r6 >= r5) goto L20;
        String r7 = r3[r6];
        Class.forName(r7);     // Catch: ClassNotFoundException -> L27
        r4.add(r7);     // Catch: ClassNotFoundException -> L27
    L18:
        r6 = r6 + 1;
    L20:
        if (r4.isEmpty() == true) goto L22;
        String r8 = r4.toString();
    L24:
        if (TextUtils.isEmpty(r8) == true) goto L34;
        com.pgl.ssdk.ces.a.meta(159, null, r8);
        return;
    L34:
        return;
    L22:
        r8 = null;
        goto L24
    L9:
        r3 = null;
        goto L10
    L33:
        return;
    }

    public synchronized void b(String r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (r3.equals(this.e) == true) goto L8;
        com.pgl.ssdk.ces.a.meta(103, null, r3);     // Catch: Throwable -> L10
        S.c();     // Catch: Throwable -> L10
        this.e = r3;     // Catch: Throwable -> L10
        goto L8
    }

    public void c() {
        AbstractC3974c.a(new RunnableC0600c(this));
    }

    public synchronized void c(String r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (r3.equals(this.g) == true) goto L8;
        com.pgl.ssdk.ces.a.meta(111, null, r3);     // Catch: Throwable -> L10
        this.g = r3;     // Catch: Throwable -> L10
        S.c();     // Catch: Throwable -> L10
        goto L8
    }

    public synchronized void d(String r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (r3.equals(this.f) == true) goto L8;
        com.pgl.ssdk.ces.a.meta(112, null, r3);     // Catch: Throwable -> L10
        this.f = r3;     // Catch: Throwable -> L10
        S.c();     // Catch: Throwable -> L10
        goto L8
    }
}
