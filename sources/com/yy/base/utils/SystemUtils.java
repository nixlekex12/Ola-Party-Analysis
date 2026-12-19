package com.yy.base.utils;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.ClipboardManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.core.view.v3;
import androidx.core.view.w3;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class SystemUtils {
    private static final String[] a = null;
    private static Context b;
    private static int c;
    private static boolean d;
    private static int e;
    private static int f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static Runnable j;
    private static String k;
    private static String l;
    private static volatile String m;
    private static volatile String n;
    private static int o;
    private static int p;
    private static volatile String q;
    private static volatile String r;
    private static volatile String s;
    private static volatile String t;

    public static final enum ButtonOrder extends Enum<ButtonOrder> {
        private static final /* synthetic */ ButtonOrder[] $VALUES = null;
        public static final ButtonOrder LEFT_TO_RIGHT = null;
        public static final ButtonOrder RIGHT_TO_LEFT = null;

        static {
            ButtonOrder r0 = new ButtonOrder("LEFT_TO_RIGHT", 0);
            LEFT_TO_RIGHT = r0;
            ButtonOrder r1 = new ButtonOrder("RIGHT_TO_LEFT", 1);
            RIGHT_TO_LEFT = r1;
            $VALUES = new ButtonOrder[]{r0, r1};
        }

        private ButtonOrder(String r1, int r2) {
            super(r1, r2);
        }

        public static ButtonOrder valueOf(String r1) {
            return (ButtonOrder) Enum.valueOf(ButtonOrder.class, r1);
        }

        public static ButtonOrder[] values() {
            return (ButtonOrder[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.a.l("SystemUtilsImpl", "countryNewGet:%s,accountCountry:%s", new Object[]{this.a, this.b});
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;

        b(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.a.l("SystemUtils", this.a, new Object[0]);
        }
    }

    static class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.gc();
        }
    }

    static {
        a = new String[]{"M040", "M045"};
        e = -1;
        f = -1;
        g = true;
        h = true;
        i = true;
        j = new c();
        m = "";
        n = "";
        o = -1;
        p = -1;
        q = "";
        r = "";
        s = "";
        t = "";
    }

    public SystemUtils() {
    }

    public static void A(String r4) {
        if (com.yy.base.a.b == false) goto L5;
        com.yy.base.f.h(5000, new a(e(), r4));
    L5:
        q = r4;
        k = null;
        g();
    }

    private static void a() {
        if (b == null) goto L6;
        return;
    L6:
        throw new RuntimeException("context has not been initialized! You MUST call this only after initialize() is invoked.");
    }

    public static int b() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    @Deprecated
    public static int c() {
        return com.yy.base.utils.bridge.d.b();
    }

    public static String d() {
        if (p1.G(s) == true) goto L5;
        String r1 = l();
        if (p1.E(r1) == false) goto L10;
        r1 = Locale.getDefault().getCountry();
        x("Locale country:" + r1);
    L10:
        if (p1.E(r1) == false) goto L16;
        r1 = q1.o(com.yy.base.b.a()).getNetworkCountryIso();     // Catch: Exception -> L13
        x("net country:" + r1);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        x("net country:" + e.toString());
    L16:
        if (p1.G(r1) == false) goto L19;
        s = r1;
    L19:
        return s;
    L5:
        return s;
    }

    public static String e() {
        if (p1.G(q) == true) goto L5;
        String r0 = d();
        if (p1.G(r0) == false) goto L10;
        q = r0;
    L10:
        return q;
    L5:
        return q;
    }

    public static String f() {
        if (TextUtils.isEmpty(l) == false) goto L6;
        l = Locale.getDefault().getLanguage();
    L6:
        return l;
    }

    public static String g() {
        if (TextUtils.isEmpty(k) == false) goto L6;
        k = f() + "_" + e();
    L6:
        return k;
    }

    public static String h() {
        if (p1.G(m) == true) goto L5;
        m = Locale.getDefault().getCountry();
        return m;
    L5:
        return m;
    }

    @Keep
    public static List<ApplicationInfo> hookGetInstalledApplications() {
        return new ArrayList();
    }

    public static int i(Context r3) {
        int r0 = e;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        if (Build.VERSION.SDK_INT < 29) goto L17;
        e = j(r3);
    L13:
        if (e > 0) goto L16;
        e = Math.round(r3.getResources().getDisplayMetrics().density * 48.0f);
    L16:
        return e;
    L17:
        Class<?> r1 = Class.forName("com.android.internal.R$dimen");     // Catch: Exception -> L10
        Object r2 = r1.newInstance();     // Catch: Exception -> L10
        int r4 = ((Integer) r1.getField("navigation_bar_height").get(r2)).intValue();     // Catch: Exception -> L10
        e = r3.getResources().getDimensionPixelSize(r4);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.a.e(e);
        goto L13
    }

    public static int j(Context r5) {
        if (r5 != null) goto L4;
        r5 = com.yy.base.b.a();
    L4:
        int r1 = r5.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (r1 > 0) goto L7;
        return 0;
    L7:
        return r5.getResources().getDimensionPixelSize(r1);
    }

    public static String k() {
        if (p1.G(n) == true) goto L5;
        n = q1.o(com.yy.base.b.a()).getNetworkCountryIso();     // Catch: Exception -> L8
    L11:
        return n;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L11
    L5:
        return n;
    }

    public static String l() {
        if (p1.G(r) == true) goto L5;
        r = q1.o(com.yy.base.b.a()).getSimCountryIso();     // Catch: Exception -> L12
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L12
        r1.append("sim country:");     // Catch: Exception -> L12
        if (r == null) goto L9;
        String r2 = r;     // Catch: Exception -> L12
    L10:
        r1.append(r2);     // Catch: Exception -> L12
        x(r1.toString());     // Catch: Exception -> L12
    L15:
        return r;
    L9:
        r2 = "";
    L12:
        e = move-exception;
        x("sim country:" + e.toString());
        goto L15
    L5:
        return r;
    }

    public static int m(Context r5) {
    L15:
        e = move-exception;
        c = p(r5);
        d = true;
        com.yy.base.a.e(e);
    L18:
        return c;
    L4:
        if ((r5 instanceof Activity) == false) goto L10;
        if (Build.VERSION.SDK_INT <= 33) goto L10;
        int r1 = v3.a(androidx.core.view.g1.a(((Activity) r5).getWindow().getDecorView()), w3.a()).top;     // Catch: Exception -> L15
        c = r1;     // Catch: Exception -> L15
        d = true;     // Catch: Exception -> L15
        return r1;
    L10:
        if (d == true) goto L12;
        int r2 = r5.getResources().getIdentifier("status_bar_height", "dimen", "android");     // Catch: Exception -> L15
        c = r5.getResources().getDimensionPixelSize(r2);     // Catch: Exception -> L15
        d = true;     // Catch: Exception -> L15
        goto L18
    L12:
        return c;
    }

    public static String n() {
        return Locale.getDefault().getLanguage();
    }

    public static String o() {
        if (p1.G(t) == true) goto L5;
        t = Locale.getDefault().getCountry();
        if (p1.E(t) == false) goto L10;
        t = e();
    L10:
        return t;
    L5:
        return t;
    }

    private static int p(Context r1) {
        if (r1 == null) goto L11;
        return Math.round(r1.getResources().getDisplayMetrics().density * 25.0f);
    L5:
        e = move-exception;
        com.yy.base.a.e(e);
        return 0;
    L11:
        return 0;
    }

    public static void q(Context r0) {
        if (r0 == null) goto L5;
        b = r0.getApplicationContext();
        return;
    }

    public static boolean r(long r3) {
        if (r3 < 900000000) goto L7;
        if (r3 > 900099999) goto L7;
        return true;
    L7:
        if ((r3 & 4294967295L) < 65535) goto L12;
        return false;
    L12:
        return true;
    }

    public static boolean s(String r3) {
        boolean r0 = true;
        if (com.yy.base.b.a().getPackageManager().getPackageInfo(r3, 0) != null) goto L12;
        r0 = false;
    L12:
        return r0;
    L8:
        com.yy.base.a.c("SystemUtilsImpl", "can not find package: %s", new Object[]{r3});
        return false;
    }

    public static boolean t() {
        return "asus".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean u() {
        Enumeration<NetworkInterface> r0 = NetworkInterface.getNetworkInterfaces();     // Catch: Throwable -> L20
        if (r0 == null) goto L18;
        Iterator r1 = Collections.list(r0).iterator();     // Catch: Throwable -> L20
    L6:
        if (r1.hasNext() == false) goto L35;
        NetworkInterface r2 = (NetworkInterface) r1.next();     // Catch: Throwable -> L20
        if (r2.isUp() == false) goto L6;
        if (r2.getInterfaceAddresses().size() == 0) goto L6;
        if ("tun0".equals(r2.getName()) == true) goto L16;
        if ("ppp0".equals(r2.getName()) == false) goto L6;
        return true;
    L16:
        return true;
    L35:
        return false;
    L18:
        return false;
    L34:
        return false;
    }

    public static boolean v(Context r5) {
        ViewGroup r0 = (ViewGroup) ((Activity) r5).getWindow().getDecorView();
        if (r0 == null) goto L14;
        int r2 = 0;
    L6:
        if (r2 >= r0.getChildCount()) goto L14;
        r0.getChildAt(r2).getContext().getPackageName();
        if (r0.getChildAt(r2).getId() == (-1)) goto L13;
        if ("navigationBarBackground".equals(r5.getResources().getResourceEntryName(r0.getChildAt(r2).getId())) == false) goto L13;
        return true;
    L13:
        r2 = r2 + 1;
    L14:
        return false;
    }

    @Deprecated
    public static boolean w() {
        return com.yy.base.utils.bridge.d.e();
    }

    private static void x(String r1) {
        if (com.yy.base.b.a() != null) goto L6;
        Log.i("SystemUtils", r1);
        return;
    L6:
        com.yy.base.f.e(new b(r1));
    }

    static void y(Context r0, String r1) {
        if (r0 == null) goto L13;
        if (r1 == null) goto L14;
        ClipboardManager r2 = q1.f(r0);
        if (r2 == null) goto L15;
        r2.setText(r1);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.a.e(e);
        return;
    L15:
        return;
    L14:
        return;
    }

    public static void z(String r1) {
        a();
        y(b, r1);
    }
}
