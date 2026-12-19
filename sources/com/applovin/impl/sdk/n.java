package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.applovin.impl.c4;
import com.applovin.impl.dm;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.qj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class n {
    private static final AtomicReference D = null;
    private static final AtomicReference E = null;
    private static final AtomicReference F = null;
    private final int A;
    private final k B;
    private final Context C;
    private final i a;
    private final j b;
    private final d c;
    private final e d;
    private final g e;
    private final h f;
    private final String g;
    private final String h;
    private final double i;
    private final boolean j;
    private String k;
    private long l;
    private final b m;
    private boolean n;
    private f o;
    private f p;
    private f q;
    private f r;
    private f s;
    private f t;
    private f u;
    private final int v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    class a implements dm.a {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.dm.a
        public void a(com.applovin.impl.l0.a r2) {
            n.a().set(r2);
        }
    }

    public class b {
        private final String a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;
        private final Long f;
        private final long g;
        private final int h;
        private final int i;
        final /* synthetic */ n j;

        private b(n r7) {
            this.j = r7;
            PackageManager r0 = n.a(r7).getPackageManager();
            ApplicationInfo r1 = n.a(r7).getApplicationInfo();
            File r2 = new File(r1.sourceDir);
            PackageInfo r8 = r0.getPackageInfo(n.a(r7).getPackageName(), 0);
            this.a = r0.getApplicationLabel(r1).toString();
            this.b = r8.versionName;
            this.h = r8.versionCode;
            String r3 = r1.packageName;
            this.c = r3;
            this.d = StringUtils.toShortSHA1Hash(r3);
            this.g = r2.lastModified();
            this.f = Long.valueOf(r8.firstInstallTime);
            this.i = r1.targetSdkVersion;
            this.e = r0.getInstallerPackageName(r3);
        }

        /* synthetic */ b(n r1, a r2) {
            this(r1);
        }

        public Long a() {
            return this.f;
        }

        public long b() {
            return this.g;
        }

        protected Long c() {
            k r0 = n.d(this.j);
            qj r1 = qj.f;
            Long r2 = (Long) r0.a(r1);
            if (r2 == null) goto L5;
            return r2;
        L5:
            n.d(this.j).b(r1, Long.valueOf(this.g));
            return null;
        }

        public String d() {
            return this.e;
        }

        public String e() {
            return this.a;
        }

        public String f() {
            return this.c;
        }

        public int g() {
            return this.i;
        }

        public String h() {
            return this.b;
        }

        public int i() {
            return this.h;
        }

        public String j() {
            return this.d;
        }
    }

    public static class c {
        private final String a;
        private final int b;

        public c(String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public String a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }

    protected class d {
        private f a;
        private f b;
        private f c;
        private f d;
        private f e;
        private final AudioManager f;
        final /* synthetic */ n g;

        private d(n r2) {
            this.g = r2;
            this.f = (AudioManager) n.a(r2).getSystemService("audio");
        }

        /* synthetic */ d(n r1, a r2) {
            this(r1);
        }

        protected Integer a() {
            f r0 = this.a;
            if (r0 == null) goto L9;
            if (f.a(r0) == true) goto L9;
            Integer r1 = (Integer) f.b(this.a);
            r1.intValue();
            return r1;
        L9:
            if (this.f != null) goto L19;
            return null;
        L19:
            f r8 = new f(this.g, Integer.valueOf((int) (this.f.getStreamVolume(3) * ((Float) n.d(this.g).a(oj.i4)).floatValue())), n.f(this.g), null);     // Catch: Throwable -> L14
            this.a = r8;     // Catch: Throwable -> L14
            Integer r2 = (Integer) f.b(r8);     // Catch: Throwable -> L14
            r2.intValue();     // Catch: Throwable -> L14
            return r2;
        L14:
            th = move-exception;
            n.d(this.g).L();
            if (t.a() == false) goto L18;
            n.d(this.g).L().a("DataProvider", "Unable to collect device volume", th);
        L18:
            return null;
        }

        protected int b() {
            f r0 = this.c;
            if (r0 != null) goto L5;
        L9:
            n r2 = this.g;
            f r1 = new f(r2, Integer.valueOf(n.d(r2).m().a()), n.c(this.g), null);
            this.c = r1;
        L8:
            return ((Integer) f.b(r1)).intValue();
        L5:
            if (f.a(r0) == true) goto L9;
            r1 = this.c;
            goto L8
        }

        protected String c() {
            f r0 = this.b;
            if (r0 == null) goto L10;
            if (f.a(r0) == true) goto L10;
            f r1 = this.b;
        L8:
            return (String) f.b(r1);
        L10:
            if (this.f != null) goto L13;
            return null;
        L13:
            StringBuilder r2 = new StringBuilder();
            if (x3.g() == false) goto L19;
            AudioDeviceInfo[] r3 = i1.a(this.f, 2);
            int r4 = r3.length;
            int r5 = 0;
        L16:
            if (r5 >= r4) goto L28;
            r2.append(j1.a(r3[r5]));
            r2.append(",");
            r5 = r5 + 1;
        L28:
            if (r2.length() > 0) goto L30;
        L32:
            String r6 = r2.toString();
            if (TextUtils.isEmpty(r6) == false) goto L37;
            n.d(this.g).L();
            if (t.a() == false) goto L37;
            n.d(this.g).L().a("DataProvider", "No sound outputs detected");
        L37:
            n r7 = this.g;
            r1 = new f(r7, r6, n.g(r7), null);
            this.b = r1;
            goto L8
        L30:
            if (r2.charAt(r2.length() - 1) != ',') goto L32;
            r2.deleteCharAt(r2.length() - 1);
            goto L32
        L19:
            if (this.f.isWiredHeadsetOn() == false) goto L22;
            r2.append(3);
            r2.append(",");
        L22:
            if (this.f.isBluetoothScoOn() == false) goto L25;
            r2.append(7);
            r2.append(",");
        L25:
            if (this.f.isBluetoothA2dpOn() == false) goto L28;
            r2.append(8);
            goto L28
        }

        protected Boolean d() {
            f r0 = this.d;
            if (r0 != null) goto L5;
        L9:
            AudioManager r1 = this.f;
            if (r1 != null) goto L13;
            return null;
        L13:
            f r7 = new f(this.g, Boolean.valueOf(r1.isMusicActive()), n.g(this.g), null);
            this.d = r7;
            Object r2 = f.b(r7);
        L7:
            Boolean r3 = (Boolean) r2;
            r3.booleanValue();
            return r3;
        L5:
            if (f.a(r0) == true) goto L9;
            r2 = f.b(this.d);
            goto L7
        }

        protected Boolean e() {
            f r0 = this.e;
            if (r0 != null) goto L5;
        L9:
            AudioManager r1 = this.f;
            if (r1 != null) goto L13;
            return null;
        L13:
            f r7 = new f(this.g, Boolean.valueOf(r1.isSpeakerphoneOn()), n.g(this.g), null);
            this.e = r7;
            Object r2 = f.b(r7);
        L7:
            Boolean r3 = (Boolean) r2;
            r3.booleanValue();
            return r3;
        L5:
            if (f.a(r0) == true) goto L9;
            r2 = f.b(this.e);
            goto L7
        }
    }

    protected class e {
        private f a;
        private f b;
        private f c;
        private final Intent d;
        private BatteryManager e;
        final /* synthetic */ n f;

        private e(n r4) {
            this.f = r4;
            IntentFilter r0 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            this.d = n.a(r4).registerReceiver(null, r0);
            if (x3.f() == false) goto L6;
            this.e = (BatteryManager) n.a(r4).getSystemService("batterymanager");
            return;
        }

        /* synthetic */ e(n r1, a r2) {
            this(r1);
        }

        protected Integer a() {
            f r0 = this.a;
            if (r0 == null) goto L10;
            if (f.a(r0) == true) goto L10;
            Object r1 = f.b(this.a);
        L7:
            Integer r2 = (Integer) r1;
            r2.intValue();
            return r2;
        L10:
            if (x3.f() == false) goto L14;
            BatteryManager r3 = this.e;
            if (r3 == null) goto L14;
            int r4 = r3.getIntProperty(4);
        L22:
            f r7 = new f(this.f, Integer.valueOf(r4), n.c(this.f), null);
            this.a = r7;
            r1 = f.b(r7);
        L14:
            Intent r5 = this.d;
            if (r5 != null) goto L17;
            return null;
        L17:
            int r6 = r5.getIntExtra("level", -1);
            int r8 = this.d.getIntExtra("scale", -1);
            if (r6 < 0) goto L23;
            if (r8 < 0) goto L23;
            r4 = (int) ((r6 / r8) * 100.0f);
        L23:
            return null;
        }

        protected Integer b() {
            f r0 = this.b;
            if (r0 == null) goto L10;
            if (f.a(r0) == true) goto L10;
            Object r1 = f.b(this.b);
        L7:
            Integer r2 = (Integer) r1;
            r2.intValue();
            return r2;
        L10:
            if (x3.i() == false) goto L14;
            BatteryManager r3 = this.e;
            if (r3 == null) goto L14;
            int r4 = r3.getIntProperty(6);
        L20:
            f r7 = new f(this.f, Integer.valueOf(r4), n.c(this.f), null);
            this.b = r7;
            r1 = f.b(r7);
        L14:
            Intent r5 = this.d;
            if (r5 != null) goto L17;
            return null;
        L17:
            r4 = r5.getIntExtra("status", -1);
            if (r4 >= 0) goto L20;
            return null;
        }

        protected Boolean c() {
            f r0 = this.c;
            if (r0 != null) goto L5;
        L8:
            boolean r1 = false;
            if (x3.d() == true) goto L11;
            Intent r2 = this.d;
            if (r2 != null) goto L18;
            return null;
        L18:
            int r3 = (r2.getIntExtra("plugged", -1) & 1) | 14;
            n r5 = this.f;
            if (r3 <= 0) goto L21;
            r1 = true;
        L21:
            this.c = new f(r5, Boolean.valueOf(r1), n.c(this.f), null);
        L6:
            Boolean r4 = (Boolean) f.b(this.c);
            r4.booleanValue();
            return r4;
        L11:
            if (Settings.Global.getInt(n.a(this.f).getContentResolver(), "stay_on_while_plugged_in", -1) <= 0) goto L13;
            r1 = true;
        L13:
            this.c = new f(this.f, Boolean.valueOf(r1), n.c(this.f), null);
            goto L6
        L5:
            if (f.a(r0) == true) goto L8;
            goto L6
        }
    }

    private class f {
        private final Object a;
        private final long b;
        final /* synthetic */ n c;

        private f(n r1, Object r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = a() + r3;
        }

        /* synthetic */ f(n r1, Object r2, long r3, a r5) {
            this(r1, r2, r3);
        }

        private long a() {
            return System.currentTimeMillis() / 1000;
        }

        static /* synthetic */ boolean a(f r0) {
            return r0.b();
        }

        static /* synthetic */ Object b(f r0) {
            return r0.a;
        }

        private boolean b() {
            if (((Boolean) n.d(this.c).a(oj.G3)).booleanValue() == true) goto L6;
            return true;
        L6:
            if ((this.b - a()) <= 0) goto L10;
            return false;
        L10:
            return true;
        }
    }

    protected class g {
        private int a;
        private int b;
        private int c;
        private float d;
        private float e;
        private float f;
        private double g;
        private final Boolean h;
        final /* synthetic */ n i;

        private g(n r7) {
            this.i = r7;
            if (x3.i() == false) goto L5;
            Boolean r0 = Boolean.valueOf(k1.a(n.a(r7).getResources().getConfiguration()));
        L6:
            this.h = r0;
            DisplayMetrics r1 = n.a(r7).getResources().getDisplayMetrics();
            if (r1 != null) goto L9;
            return;
        L9:
            this.f = r1.density;
            this.d = r1.xdpi;
            this.e = r1.ydpi;
            this.c = r1.densityDpi;
            Point r8 = x3.b(n.a(r7));
            int r2 = r8.x;
            this.a = r2;
            this.b = r8.y;
            this.g = Math.sqrt(Math.pow(r2, 2.0d) + Math.pow(this.b, 2.0d)) / ((double) this.d);
            return;
        L5:
            r0 = null;
            goto L6
        }

        /* synthetic */ g(n r1, a r2) {
            this(r1);
        }

        public float a() {
            return this.f;
        }

        public int b() {
            return this.c;
        }

        public int c() {
            return this.a;
        }

        public int d() {
            return this.b;
        }

        public Boolean e() {
            return this.h;
        }

        public double f() {
            return this.g;
        }

        public float g() {
            return this.d;
        }

        public float h() {
            return this.e;
        }
    }

    protected class h {
        private long a;
        private f b;
        private f c;
        private f d;
        private final ActivityManager e;
        final /* synthetic */ n f;

        private h(n r3) {
            this.f = r3;
            ActivityManager r4 = (ActivityManager) n.a(r3).getSystemService("activity");
            this.e = r4;
            if (r4 != null) goto L5;
            return;
        L5:
            ActivityManager.MemoryInfo r5 = zp.a(r4);
            if (r5 != null) goto L8;
            return;
        L8:
            this.a = r5.totalMem;
        }

        /* synthetic */ h(n r1, a r2) {
            this(r1);
        }

        protected Long a() {
            f r0 = this.b;
            if (r0 != null) goto L5;
        L9:
            ActivityManager.MemoryInfo r1 = zp.a(this.e);
            if (r1 != null) goto L13;
            return null;
        L13:
            f r7 = new f(this.f, Long.valueOf(r1.availMem), n.h(this.f), null);
            this.b = r7;
            Object r2 = f.b(r7);
        L7:
            Long r3 = (Long) r2;
            r3.longValue();
            return r3;
        L5:
            if (f.a(r0) == true) goto L9;
            r2 = f.b(this.b);
            goto L7
        }

        protected Long b() {
            f r0 = this.c;
            if (r0 != null) goto L5;
        L9:
            ActivityManager.MemoryInfo r1 = zp.a(this.e);
            if (r1 != null) goto L13;
            return null;
        L13:
            f r7 = new f(this.f, Long.valueOf(r1.threshold), n.h(this.f), null);
            this.c = r7;
            Object r2 = f.b(r7);
        L7:
            Long r3 = (Long) r2;
            r3.longValue();
            return r3;
        L5:
            if (f.a(r0) == true) goto L9;
            r2 = f.b(this.c);
            goto L7
        }

        public long c() {
            return this.a;
        }

        protected Boolean d() {
            f r0 = this.d;
            if (r0 != null) goto L5;
        L9:
            ActivityManager.MemoryInfo r1 = zp.a(this.e);
            if (r1 != null) goto L13;
            return null;
        L13:
            f r7 = new f(this.f, Boolean.valueOf(r1.lowMemory), n.h(this.f), null);
            this.d = r7;
            Object r2 = f.b(r7);
        L7:
            Boolean r3 = (Boolean) r2;
            r3.booleanValue();
            return r3;
        L5:
            if (f.a(r0) == true) goto L9;
            r2 = f.b(this.d);
            goto L7
        }
    }

    protected class i {
        private final PowerManager a;
        final /* synthetic */ n b;

        private i(n r2) {
            this.b = r2;
            this.a = (PowerManager) n.a(r2).getSystemService("power");
        }

        /* synthetic */ i(n r1, a r2) {
            this(r1);
        }

        protected Integer a() {
            if (n.b(this.b) == null) goto L9;
            if (f.a(n.b(this.b)) == true) goto L9;
        L6:
            Integer r0 = (Integer) f.b(n.b(this.b));
            r0.intValue();
            return r0;
        L9:
            if (this.a != null) goto L11;
            return null;
        L11:
            if (x3.f() == false) goto L16;
            n r1 = this.b;
            n.a(r1, new f(r1, Integer.valueOf(this.a.isPowerSaveMode() ? 1 : 0), n.c(this.b), null));
            goto L6
        L16:
            return null;
        }
    }

    protected class j {
        private final TelephonyManager a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private f g;
        final /* synthetic */ n h;

        private j(n r5) {
            this.h = r5;
            TelephonyManager r1 = (TelephonyManager) n.a(r5).getSystemService("phone");
            this.a = r1;
            if (r1 != null) goto L5;
            return;
        L5:
            this.c = r1.getSimCountryIso().toUpperCase(Locale.ENGLISH);
            this.d = r1.getNetworkOperatorName();     // Catch: Throwable -> L8
        L25:
            this.b = this.a.getNetworkOperator();     // Catch: Throwable -> L14
        L18:
            String r6 = this.b;
            if (r6 != null) goto L21;
            return;
        L21:
            int r7 = Math.min(3, r6.length());
            this.e = this.b.substring(0, r7);
            this.f = this.b.substring(r7);
            return;
        L14:
            th = move-exception;
            n.d(r5).L();
            if (t.a() == false) goto L18;
            n.d(r5).L().a("DataProvider", "Unable to collect get network operator", th);
        L8:
            th = move-exception;
            n.d(r5).L();
            if (t.a() == false) goto L25;
            n.d(r5).L().a("DataProvider", "Unable to collect carrier", th);
            goto L25
        }

        /* synthetic */ j(n r1, a r2) {
            this(r1);
        }

        public String a() {
            return this.d;
        }

        public String b() {
            return this.c;
        }

        protected Integer c() {
            f r0 = this.g;
            if (r0 == null) goto L10;
            if (f.a(r0) == true) goto L10;
            Object r1 = f.b(this.g);
        L7:
            Integer r2 = (Integer) r1;
            r2.intValue();
            return r2;
        L10:
            if (x3.a("android.permission.READ_PHONE_STATE", n.a(this.h)) == true) goto L12;
            return null;
        L12:
            if (this.a != null) goto L14;
            return null;
        L14:
            if (x3.h() == false) goto L19;
            f r7 = new f(this.h, Integer.valueOf(l1.a(this.a)), n.e(this.h), null);
            this.g = r7;
            r1 = f.b(r7);
            goto L7
        L19:
            return null;
        }

        public String d() {
            return this.e;
        }

        public String e() {
            return this.f;
        }
    }

    static {
        D = new AtomicReference();
        E = new AtomicReference();
        F = new AtomicReference();
    }

    protected n(k r11) {
        this.B = r11;
        Context r0 = k.k();
        this.C = r0;
        this.v = ((Integer) r11.a(oj.C4)).intValue();
        this.w = ((Integer) r11.a(oj.D4)).intValue();
        this.x = ((Integer) r11.a(oj.E4)).intValue();
        this.y = ((Integer) r11.a(oj.F4)).intValue();
        this.z = ((Integer) r11.a(oj.G4)).intValue();
        this.A = ((Integer) r11.a(oj.H4)).intValue();
        a r2 = null;
        this.a = new i(this, r2);
        this.b = new j(this, r2);
        this.c = new d(this, r2);
        this.d = new e(this, r2);
        this.e = new g(this, r2);
        this.f = new h(this, r2);
        if (AppLovinSdkUtils.isFireOS(r0) == false) goto L5;
        String r1 = "fireos";
    L6:
        this.g = r1;
        int r3 = AppLovinSdkUtils.getOrientation(r0);
        if (r3 != 1) goto L11;
        String r4 = "portrait";
    L9:
        this.h = r4;
        this.i = Math.round((((double) TimeZone.getDefault().getOffset(new Date().getTime())) * 10.0d) / 3600000.0d) / 10.0d;
        SensorManager r5 = (SensorManager) r0.getSystemService("sensor");
        int r6 = 0;
        if (r5 != null) goto L17;
    L19:
        boolean r7 = false;
    L20:
        this.j = r7;
        if (x3.h() == false) goto L40;
        LocaleList r8 = androidx.appcompat.app.d.a(r0.getResources().getConfiguration());
        StringBuilder r9 = new StringBuilder();
    L24:
        if (r6 >= androidx.browser.customtabs.f.a(r8)) goto L27;
        r9.append(androidx.browser.customtabs.g.a(r8, r6));
        r9.append(",");
        r6 = r6 + 1;
        goto L24
    L27:
        if (r9.length() > 0) goto L29;
    L31:
        this.k = r9.toString();
        goto L40
    L29:
        if (r9.charAt(r9.length() - 1) != ',') goto L31;
        r9.deleteCharAt(r9.length() - 1);
    L40:
        this.l = Environment.getDataDirectory().getTotalSpace();     // Catch: Throwable -> L34
    L38:
        this.m = new b(this, r2);
        return;
    L34:
        th = move-exception;
        r11.L();
        if (t.a() == false) goto L38;
        r11.L().a("DataProvider", "Unable to collect total disk space.", th);
        goto L38
    L17:
        if (r5.getDefaultSensor(4) == null) goto L19;
        r7 = true;
        goto L20
    L11:
        if (r3 != 2) goto L13;
        r4 = "landscape";
        goto L9
    L13:
        r4 = "none";
        goto L9
    L5:
        r1 = "android";
        goto L6
    }

    private /* synthetic */ void I() {
        F.set(this.c.a());
    }

    static /* synthetic */ Context a(n r0) {
        return r0.C;
    }

    static /* synthetic */ f a(n r0, f r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ AtomicReference a() {
        return D;
    }

    public static void a(com.applovin.impl.l0.a r1) {
        D.set(r1);
    }

    public static void a(c r1) {
        E.set(r1);
    }

    private boolean a(String r2) {
        if (b(r2) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private int b(String r2) {
        return Settings.Secure.getInt(this.C.getContentResolver(), r2);
    L4:
        return -1;
    }

    static /* synthetic */ f b(n r0) {
        return r0.o;
    }

    private boolean b() {
        String r0 = Build.TAGS;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(c("lz}$blpz")) == false) goto L7;
        return true;
    }

    static /* synthetic */ int c(n r0) {
        return r0.x;
    }

    private String c(String r8) {
        int r0 = r8.length();
        int[] r1 = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] r2 = new char[r0];
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L9;
        r2[r3] = r8.charAt(r3);
        int r4 = 9;
    L5:
        if (r4 < 0) goto L7;
        r2[r3] = (char) (r2[r3] ^ r1[r4]);
        r4 = r4 - 1;
        goto L5
    L7:
        r3 = r3 + 1;
        goto L3
    L9:
        return new String(r2);
    }

    private boolean c() {
        String[] r0 = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        int r2 = 0;
    L4:
        if (r2 >= 9) goto L10;
        if (new File(c(r0[r2])).exists() == true) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    static /* synthetic */ k d(n r0) {
        return r0.B;
    }

    static /* synthetic */ int e(n r0) {
        return r0.A;
    }

    static /* synthetic */ int f(n r0) {
        return r0.w;
    }

    static /* synthetic */ int g(n r0) {
        return r0.y;
    }

    static /* synthetic */ int h(n r0) {
        return r0.v;
    }

    public static /* synthetic */ void i(n r0) {
        r0.I();
    }

    public long A() {
        return this.l;
    }

    protected Integer B() {
        return (Integer) F.get();
    }

    protected boolean C() {
        if (this.C.getResources().getConfiguration().keyboard != 2) goto L5;
        boolean r0 = true;
    L6:
        boolean r3 = this.C.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
        boolean r4 = this.C.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        if (r0 == false) goto L11;
        if (r3 == true) goto L13;
        if (r4 == false) goto L11;
        return true;
    L13:
        return true;
    L11:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    protected boolean D() {
        if (b() == true) goto L7;
        if (c() == true) goto L7;
        return false;
    L7:
        return true;
    L13:
        return false;
    }

    public boolean E() {
        return this.j;
    }

    protected boolean F() {
        if (x3.h() == true) goto L5;
        return false;
    L5:
        ConnectivityManager r0 = (ConnectivityManager) this.C.getSystemService("connectivity");
        if (r0 != null) goto L18;
        return false;
    L18:
        if (m1.a(r0) != 3) goto L20;
        return true;
    L20:
        return false;
    L13:
        th = move-exception;
        this.B.L();
        if (t.a() == false) goto L17;
        this.B.L().a("DataProvider", "Unable to collect constrained network info.", th);
    L17:
        return false;
    }

    public boolean G() {
        return this.n;
    }

    protected boolean H() {
        f r0 = this.q;
        if (r0 != null) goto L5;
    L9:
        f r1 = new f(this, Boolean.valueOf(zp.j()), this.y, null);
        this.q = r1;
    L8:
        return ((Boolean) f.b(r1)).booleanValue();
    L5:
        if (f.a(r0) == true) goto L9;
        r1 = this.q;
        goto L8
    }

    protected void J() {
        sm r0 = this.B.l0();
        dm r1 = new dm(this.B, new a(this));
        sm.b r2 = sm.b.f;
        r0.a(r1, r2);
        this.B.l0().a(new kn(this.B, true, "setDeviceVolume", new q1(this)), r2);
    }

    public com.applovin.impl.l0.a d() {
        com.applovin.impl.l0.a r0 = com.applovin.impl.l0.b(this.C);
        if (r0 != null) goto L7;
        return new com.applovin.impl.l0.a();
    L7:
        if (((Boolean) this.B.a(oj.I3)).booleanValue() == true) goto L9;
        r0 = new com.applovin.impl.l0.a();
    L15:
        String r2 = null;
        if (this.B.C0().get() == false) goto L19;
        List<String> r1 = this.B.g0().getTestDeviceAdvertisingIds();
    L22:
        if (r1 == null) goto L32;
        String r3 = r0.a();
        if (StringUtils.isValidString(r3) == false) goto L26;
        this.n = r1.contains(r3);
    L26:
        c r4 = h();
        if (r4 == null) goto L30;
        r2 = r4.a();
    L30:
        if (StringUtils.isValidString(r2) == false) goto L34;
        boolean r5 = r1.contains(r2) | this.n;
    L33:
        this.n = r5;
    L34:
        return r0;
    L32:
        r5 = false;
        goto L33
    L19:
        if (this.B.I() == null) goto L21;
        r1 = this.B.I().getTestDeviceAdvertisingIds();
        goto L22
    L21:
        r1 = null;
        goto L22
    L9:
        if (r0.c() == true) goto L11;
    L13:
        D.set(r0);
        goto L15
    L11:
        if (((Boolean) this.B.a(oj.H3)).booleanValue() == true) goto L13;
        r0.a("");
        goto L13
    }

    protected long e() {
        List r0 = Arrays.asList(StringUtils.emptyIfNull(Settings.Secure.getString(this.C.getContentResolver(), "enabled_accessibility_services")).split(":"));
        if (r0.contains("AccessibilityMenuService") == false) goto L5;
        long r1 = 256;
    L7:
        if (r0.contains("SelectToSpeakService") == false) goto L10;
        r1 = r1 | 512;
    L10:
        if (r0.contains("SoundAmplifierService") == false) goto L13;
        r1 = r1 | 2;
    L13:
        if (r0.contains("SpeechToTextAccessibilityService") == false) goto L16;
        r1 = r1 | 128;
    L16:
        if (r0.contains("SwitchAccessService") == false) goto L19;
        r1 = r1 | 4;
    L19:
        if ((this.C.getResources().getConfiguration().uiMode & 48) != 32) goto L22;
        r1 = r1 | 1024;
    L22:
        if (a("accessibility_enabled") == false) goto L25;
        r1 = r1 | 8;
    L25:
        if (a("touch_exploration_enabled") == false) goto L28;
        r1 = r1 | 16;
    L28:
        if (x3.f() == false) goto L36;
        if (a("accessibility_display_inversion_enabled") == false) goto L33;
        r1 = r1 | 32;
    L33:
        if (a("skip_first_use_hints") == false) goto L36;
        r1 = r1 | 64;
    L36:
        if (a("lock_screen_allow_remote_input") == false) goto L39;
        r1 = r1 | 2048;
    L39:
        if (a("enabled_accessibility_audio_description_by_default") == false) goto L42;
        r1 = r1 | 4096;
    L42:
        if (a("accessibility_shortcut_on_lock_screen") == false) goto L45;
        r1 = r1 | 8192;
    L45:
        if (a("wear_talkback_enabled") == false) goto L48;
        r1 = r1 | 16384;
    L48:
        if (a("hush_gesture_used") == false) goto L51;
        r1 = r1 | 32768;
    L51:
        if (a("high_text_contrast_enabled") == false) goto L54;
        r1 = r1 | 65536;
    L54:
        if (a("accessibility_display_magnification_enabled") == false) goto L57;
        r1 = r1 | 131072;
    L57:
        if (a("accessibility_display_magnification_navbar_enabled") == false) goto L60;
        r1 = r1 | 262144;
    L60:
        if (a("accessibility_captioning_enabled") == false) goto L63;
        r1 = r1 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L63:
        if (a("accessibility_display_daltonizer_enabled") == false) goto L66;
        r1 = r1 | 1048576;
    L66:
        if (a("accessibility_autoclick_enabled") == false) goto L69;
        r1 = r1 | 2097152;
    L69:
        if (a("accessibility_large_pointer_icon") == false) goto L72;
        r1 = r1 | 4194304;
    L72:
        if (a("reduce_bright_colors_activated") == false) goto L75;
        r1 = r1 | 8388608;
    L75:
        if (a("reduce_bright_colors_persist_across_reboots") == false) goto L78;
        r1 = r1 | 16777216;
    L78:
        if (a("tty_mode_enabled") == false) goto L81;
        r1 = r1 | 33554432;
    L81:
        if (a("rtt_calling_mode") == false) goto L84;
        r1 = r1 | 67108864;
    L84:
        if (a("accessibility_floating_menu_fade_enabled") == false) goto L87;
        r1 = r1 | 134217728;
    L87:
        if (a("accessibility_show_window_magnification_prompt") == false) goto L90;
        r1 = r1 | 268435456;
    L90:
        if (a("accessibility_floating_menu_migration_tooltip_prompt") == false) goto L92;
        r1 = r1 | 536870912;
    L92:
        int r2 = b("accessibility_magnification_mode");
        if (r2 != 0) goto L96;
        long r4 = 1073741824;
    L95:
        r1 = r1 | r4;
    L104:
        int r3 = b("accessibility_button_mode");
        if (r3 != 0) goto L108;
        long r5 = 17179869184L;
    L107:
        r1 = r1 | r5;
    L110:
        int r6 = b("accessibility_floating_menu_size");
        if (r6 != 0) goto L114;
        long r7 = 68719476736L;
    L113:
        r1 = r1 | r7;
    L116:
        int r8 = b("accessibility_floating_menu_icon_type");
        if (r8 != 0) goto L120;
        long r9 = 274877906944L;
    L122:
        return r1 | r9;
    L120:
        if (r8 != 1) goto L123;
        r9 = 549755813888L;
        goto L122
    L123:
        return r1;
    L114:
        if (r6 != 1) goto L116;
        r7 = 137438953472L;
        goto L113
    L108:
        if (r3 != 1) goto L110;
        r5 = 34359738368L;
        goto L107
    L96:
        if (r2 != 1) goto L99;
        r4 = 2147483648L;
        goto L95
    L99:
        if (r2 != 2) goto L102;
        r4 = 4294967296L;
        goto L95
    L102:
        if (r2 != 3) goto L104;
        r4 = 8589934592L;
        goto L95
    L5:
        r1 = 0;
        goto L7
    }

    protected com.applovin.impl.l0.a f() {
        return (com.applovin.impl.l0.a) D.get();
    }

    public b g() {
        return this.m;
    }

    public c h() {
        return (c) E.get();
    }

    public d i() {
        return this.c;
    }

    public e j() {
        return this.d;
    }

    protected Float k() {
        f r0 = this.r;
        if (r0 == null) goto L10;
        if (f.a(r0) == true) goto L10;
        f r1 = this.r;
    L7:
        Float r2 = (Float) f.b(r1);
        r2.floatValue();
        return r2;
    L10:
        if (this.B.e0() != null) goto L13;
        return null;
    L13:
        r1 = new f(this, Float.valueOf(this.B.e0().a()), this.v, null);
        this.r = r1;
        goto L7
    }

    protected Float l() {
        f r0 = this.s;
        if (r0 == null) goto L10;
        if (f.a(r0) == true) goto L10;
        f r1 = this.s;
    L7:
        Float r2 = (Float) f.b(r1);
        r2.floatValue();
        return r2;
    L10:
        if (this.B.e0() != null) goto L13;
        return null;
    L13:
        r1 = new f(this, Float.valueOf(this.B.e0().b()), this.v, null);
        this.s = r1;
        goto L7
    }

    public g m() {
        return this.e;
    }

    protected float n() {
        return Settings.System.getFloat(this.C.getContentResolver(), "font_scale");
    L4:
        e = move-exception;
        this.B.L();
        if (t.a() == false) goto L12;
        this.B.L().a("DataProvider", "Error collecting font scale", e);
        return -1.0f;
    L12:
        return -1.0f;
    }

    protected Long o() {
        f r0 = this.p;
        if (r0 != null) goto L5;
    L16:
        f r8 = new f(this, Long.valueOf(Environment.getDataDirectory().getFreeSpace()), this.y, null);     // Catch: Throwable -> L10
        this.p = r8;     // Catch: Throwable -> L10
        Long r1 = (Long) f.b(r8);     // Catch: Throwable -> L10
        r1.longValue();     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        this.B.L();
        if (t.a() == false) goto L18;
        this.B.L().a("DataProvider", "Unable to collect free space.", th);
        return null;
    L18:
        return null;
    L5:
        if (f.a(r0) == true) goto L16;
        Long r2 = (Long) f.b(this.p);
        r2.longValue();
        return r2;
    }

    public String p() {
        return this.k;
    }

    public h q() {
        return this.f;
    }

    protected String r() {
        f r0 = this.t;
        if (r0 != null) goto L5;
    L9:
        f r1 = new f(this, c4.g(this.B), this.A, null);
        this.t = r1;
    L8:
        return (String) f.b(r1);
    L5:
        if (f.a(r0) == true) goto L9;
        r1 = this.t;
        goto L8
    }

    public String s() {
        ActivityManager r0 = (ActivityManager) this.C.getSystemService("activity");
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDeviceConfigurationInfo().getGlEsVersion();
    }

    public String t() {
        return this.h;
    }

    public String u() {
        return this.g;
    }

    public i v() {
        return this.a;
    }

    protected Integer w() {
        f r0 = this.u;
        if (r0 != null) goto L5;
    L16:
        f r7 = new f(this, Integer.valueOf((int) ((Settings.System.getInt(this.C.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)), this.w, null);     // Catch: Settings.SettingNotFoundException -> L10
        this.u = r7;     // Catch: Settings.SettingNotFoundException -> L10
        Integer r1 = (Integer) f.b(r7);     // Catch: Settings.SettingNotFoundException -> L10
        r1.intValue();     // Catch: Settings.SettingNotFoundException -> L10
        return r1;
    L10:
        e = move-exception;
        this.B.L();
        if (t.a() == false) goto L18;
        this.B.L().a("DataProvider", "Unable to collect screen brightness", e);
        return null;
    L18:
        return null;
    L5:
        if (f.a(r0) == true) goto L16;
        Integer r2 = (Integer) f.b(this.u);
        r2.intValue();
        return r2;
    }

    protected JSONArray x() {
        if (x3.f() == true) goto L5;
        JSONArray r0 = new JSONArray();
        JsonUtils.putStringIfValid(r0, Build.CPU_ABI);
        JsonUtils.putStringIfValid(r0, Build.CPU_ABI2);
        return r0;
    L5:
        return CollectionUtils.toJSONArray(Build.SUPPORTED_ABIS);
    }

    public j y() {
        return this.b;
    }

    public double z() {
        return this.i;
    }
}
