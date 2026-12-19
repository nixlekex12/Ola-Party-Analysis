package com.applovin.impl;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.WindowManager;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x3 {
    private static final Map a = null;

    public static class a {
        int a;
        int b;
        int c;
        int d;

        /* JADX INFO: renamed from: com.applovin.impl.x3$a$a, reason: collision with other inner class name */
        public static class C0149a {
            private int a;
            private int b;
            private int c;
            private int d;

            C0149a() {
            }

            public C0149a a(int r1) {
                this.c = r1;
                return this;
            }

            public a a() {
                return new a(this.a, this.b, this.c, this.d);
            }

            public C0149a b(int r1) {
                this.d = r1;
                return this;
            }

            public C0149a c(int r1) {
                this.a = r1;
                return this;
            }

            public C0149a d(int r1) {
                this.b = r1;
                return this;
            }

            public String toString() {
                return "CompatibilityUtils.ScreenCornerRadii.ScreenCornerRadiiBuilder(topLeft=" + this.a + ", topRight=" + this.b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ")";
            }
        }

        a(int r1, int r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public int a() {
            return this.c;
        }

        protected boolean a(Object r1) {
            return r1 instanceof a;
        }

        public int b() {
            return this.d;
        }

        public int c() {
            return this.a;
        }

        public int d() {
            return this.b;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (r6.a(this) == true) goto L12;
            return false;
        L12:
            if (c() == r6.c()) goto L15;
            return false;
        L15:
            if (d() == r6.d()) goto L18;
            return false;
        L18:
            if (a() == r6.a()) goto L21;
            return false;
        L21:
            if (b() == r6.b()) goto L23;
            return false;
        L23:
            return true;
        }

        public int hashCode() {
            return ((((((c() + 59) * 59) + d()) * 59) + a()) * 59) + b();
        }

        public String toString() {
            return "CompatibilityUtils.ScreenCornerRadii(topLeft=" + c() + ", topRight=" + d() + ", bottomLeft=" + a() + ", bottomRight=" + b() + ")";
        }
    }

    static {
        a = new HashMap(2);
    }

    private static int a(int r0, Display r1) {
        RoundedCorner r2 = p90.a(r1, r0);
        if (r2 != null) goto L7;
        return -1;
    L7:
        return q90.a(r2);
    }

    public static Point a(Context r3) {
        StrictMode.VmPolicy r0 = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        Display r4 = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r1 = new DisplayMetrics();
        r4.getMetrics(r1);
        Point r5 = new Point(r1.widthPixels, r1.heightPixels);
        StrictMode.setVmPolicy(r0);
        return r5;
    }

    public static a a(Context r3, com.applovin.impl.sdk.k r4) {
        a r0 = null;
        if (((Boolean) r4.a(oj.g4)).booleanValue() == true) goto L5;
    L11:
        return r0;
    L5:
        if (m() == false) goto L11;
        StrictMode.VmPolicy r5 = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        WindowManager r6 = (WindowManager) r3.getSystemService("window");
        if (r6 != null) goto L13;
    L10:
        StrictMode.setVmPolicy(r5);
        goto L11
    L13:
        Display r7 = r6.getDefaultDisplay();     // Catch: Throwable -> L12
        r0 = new a.C0149a().c(a(0, r7)).d(a(1, r7)).a(a(3, r7)).b(a(2, r7)).a();     // Catch: Throwable -> L12
        goto L10
    }

    public static void a() {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());     // Catch: Throwable -> L4
        return;
    }

    public static boolean a(String r1, Context r2) {
        if (r2.getPackageManager().checkPermission(r1, r2.getPackageName()) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static Point b(Context r6) {
        int r0 = AppLovinSdkUtils.getOrientation(r6);
        Map r1 = a;
        if (r1.containsKey(Integer.valueOf(r0)) == true) goto L5;
        Point r2 = new Point();
        r2.x = 480;
        r2.y = 320;
        StrictMode.VmPolicy r3 = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        WindowManager r7 = (WindowManager) r6.getSystemService("window");
        if (r7 == null) goto L15;
        Display r4 = r7.getDefaultDisplay();
        if (b() == false) goto L12;
        Rect r8 = s90.a(r90.a(r7));
        r2 = new Point(r8.width(), r8.height());
        goto L15
    L12:
        if (d() == false) goto L14;
        r4.getRealSize(r2);
        goto L15
    L14:
        r4.getSize(r2);
    L15:
        StrictMode.setVmPolicy(r3);
        r1.put(Integer.valueOf(r0), r2);
        return r2;
    L5:
        return (Point) r1.get(Integer.valueOf(r0));
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean c() {
        if (Build.VERSION.SDK_INT < 34) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean d() {
        return true;
    }

    public static boolean e() {
        return true;
    }

    public static boolean f() {
        return true;
    }

    public static boolean g() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean h() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean i() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean j() {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean k() {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean l() {
        if (Build.VERSION.SDK_INT < 33) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean m() {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        return true;
    L5:
        return false;
    }
}
