package com.yy.framework.core.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class t {
    private static final String[] b = null;
    private static final String[] c = null;
    private static final String[] d = null;
    private static boolean e;
    private static boolean f;
    private static Context g;
    private static final Runnable h = null;
    static volatile boolean i;

    @ColorInt
    private int a;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t.a();
        }
    }

    private static class b implements Runnable {
        private Context a;
        private View b;

        class a implements Runnable {
            final /* synthetic */ InputMethodManager a;
            final /* synthetic */ b b;

            a(b r1, InputMethodManager r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager r0 = this.a;     // Catch: Exception -> L8
                if (r0 != null) goto L5;
                return;
            L5:
                if (r0.isActive() == false) goto L14;
                this.a.hideSoftInputFromWindow(b.a(this.b).getWindowToken(), 0);     // Catch: Exception -> L8
                b.b(this.b, null);     // Catch: Exception -> L8
                return;
            L14:
                return;
            L8:
                e = move-exception;
                com.yy.base.a.d("Devicemanage", e);
            }
        }

        private b() {
        }

        /* synthetic */ b(u r1) {
            this();
        }

        static /* bridge */ /* synthetic */ View a(b r0) {
            return r0.b;
        }

        static /* bridge */ /* synthetic */ void b(b r0, View r1) {
            r0.b = r1;
        }

        static /* bridge */ /* synthetic */ b c(b r0, Context r1, View r2) {
            return r0.d(r1, r2);
        }

        private b d(Context r1, View r2) {
            this.a = r1;
            this.b = r2;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager r0 = f0.a(this.a);
            this.a = null;
            com.yy.base.f.i(new a(this, r0));
        }
    }

    static {
        b = new String[]{"GT-N7100", "GT-9300", "GT-I9300"};
        c = new String[]{"GT-N7100"};
        d = new String[]{"Xiaomi", "Meizu"};
        i();     // Catch: Throwable -> L5
    L7:
        h = new a();
        i = false;
        return;
    L5:
        th = move-exception;
        com.yy.base.a.d("DeviceManager", th);
        goto L7
    }

    public t(Context r2) {
        this.a = -2;
        g = r2;
        w();
    }

    public static void B(Activity r1, View r2) {
        if (r2 != null) goto L6;
        r2 = r1.getCurrentFocus();
        if (r2 != null) goto L6;
        return;
    L6:
        f0.a(r1).showSoftInput(r2, 2);
    }

    public static void E(Context r1) {
        if (g != null) goto L6;
        g = r1;
    L6:
        if (g != null) goto L9;
        return;
    L9:
        if (v(r1) == false) goto L11;
        return;
    L11:
        w0.a();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.m));
        Window r2 = k();
        r2.clearFlags(Segment.SHARE_MINIMUM);
        r2.addFlags(2048);
        if (l(r2, 512) == false) goto L15;
        d();
        return;
    }

    public static void G(Context r1, View r2, ViewGroup.LayoutParams r3) {
        if ((r1 instanceof Activity) == false) goto L9;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.getParent() == null) goto L11;
        h(r1, r3);
        ((Activity) r1).getWindowManager().updateViewLayout(r2, r3);
        return;
    L11:
        return;
    }

    static /* bridge */ /* synthetic */ void a() {
        d();
    }

    private static void b() {
        if (t() == true) goto L9;
        Window r0 = k();
        if (l(r0, 512) == false) goto L7;
        r0.getDecorView().removeCallbacks(h);
        return;
    L7:
        r0.addFlags(512);
        return;
    }

    private static void c() {
        b();
        f();
    }

    private static void d() {
        e(false);
    }

    private static void e(boolean r5) {
        Window r0 = k();
        View r1 = r0.getDecorView();
        Runnable r2 = h;
        r1.removeCallbacks(r2);
        if (r5 == false) goto L5;
        r1.postDelayed(r2, 1500);
        return;
    L5:
        r0.clearFlags(512);
    }

    private static void f() {
        e(true);
    }

    public static void h(Context r2, ViewGroup.LayoutParams r3) {
        if ((r3 instanceof WindowManager.LayoutParams) == false) goto L17;
        WindowManager.LayoutParams r4 = (WindowManager.LayoutParams) r3;
        int r0 = r4.type;
        if (r0 < 1) goto L10;
        if (r0 > 99) goto L10;
        r4.token = null;
    L10:
        if (r0 == 2) goto L12;
        return;
    L12:
        if (v(r2) == true) goto L14;
        int r5 = (r4.flags & (-2049)) | Segment.SHARE_MINIMUM;
    L15:
        r4.flags = r5;
        return;
    L14:
        r5 = (r4.flags & (-1025)) | 2048;
        goto L15
    }

    public static void i() {
    }

    public static void j(Activity r3, View r4) {
        if (v(r3) == true) goto L9;
        if (a1.f().n(r3) == false) goto L9;
        if (a1.h() == 2) goto L9;
    L11:
        if ((r4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L15;
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4.getLayoutParams();
        r5.setMargins(r5.leftMargin, r5.topMargin + SystemUtils.d(r3), r5.rightMargin, r5.bottomMargin);
        return;
    L15:
        return;
    L9:
        if (com.yy.framework.bridge.b.b() == true) goto L11;
    }

    @Nullable
    private static Window k() {
        Context r0 = g;
        if ((r0 instanceof Activity) == true) goto L5;
        return null;
    L5:
        return ((Activity) r0).getWindow();
    }

    private static final boolean l(Window r0, int r1) {
        WindowManager.LayoutParams r2 = r0.getAttributes();
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if ((r2.flags & r1) == 0) goto L7;
        return true;
    }

    public static void n(Context r2, View r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L8;
        com.yy.base.f.e(b.c(new b(null), r2, r3));
        return;
    L8:
        return;
    }

    private void o(Activity r1, View r2) {
        n(r1, r2);
    }

    public static void r(Context r1) {
        if (g != null) goto L6;
        g = r1;
    L6:
        if (g != null) goto L9;
        return;
    L9:
        if (v(r1) == true) goto L11;
        return;
    L11:
        w0.a();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.m));
        Window r2 = k();
        r2.clearFlags(2048);
        r2.addFlags(Segment.SHARE_MINIMUM);
        if (SystemUtils.d(g) == 0) goto L14;
    L15:
        c();
        return;
    L14:
        if (SystemUtils.h() == true) goto L15;
    }

    public static boolean t() {
        if (e == true) goto L5;
        e = true;
        String r0 = Build.MODEL;
        return f;
    L5:
        return f;
    }

    public static boolean u() {
        if ((k().getAttributes().flags & Segment.SHARE_MINIMUM) == 1024) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean v(Context r2) {
        if ((r2 instanceof Activity) == true) goto L5;
        return false;
    L5:
        if ((((Activity) r2).getWindow().getAttributes().flags & Segment.SHARE_MINIMUM) == 1024) goto L9;
        return true;
    L9:
        return false;
    }

    private void w() {
        Window r0 = k();
        if (r0 == null) goto L6;
        this.a = r0.getNavigationBarColor();
        return;
    }

    public void A(Activity r5) {
        if (i == true) goto L5;
        return;
    L5:
        i = false;
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.e.n, Boolean.TRUE));
        return;
    L8:
        if (s(r5) == true) goto L10;
        return;
    L10:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.e.n, Boolean.FALSE));
        x(r5, 0);
    }

    public void C(int r4) {
        Window r0 = k();
        if (r0 != null) goto L5;
        return;
    L5:
        View r1 = r0.getDecorView();
        if (r4 != (-2)) goto L12;
        r4 = this.a;
        if (r4 != (-2)) goto L12;
        r4 = -2;
    L12:
        if (r4 == (-2)) goto L14;
        r0.clearFlags(134217728);
        r0.addFlags(Integer.MIN_VALUE);
        r0.setNavigationBarColor(r4);
    L14:
        r1.setSystemUiVisibility(0);
    }

    public void D() {
        E(g);
    }

    public void F(Activity r1) {
        g = r1;
        w();
    }

    public void g(boolean r4) {
        Window r0 = k();
        if (Build.VERSION.SDK_INT < 23) goto L10;
        int r1 = r0.getDecorView().getSystemUiVisibility();
        if (r4 == false) goto L7;
        int r5 = r1 | Segment.SIZE;
    L8:
        r0.getDecorView().setSystemUiVisibility(r5);
        r0.setStatusBarColor(0);
        return;
    L7:
        r5 = r1 & (-8193);
        goto L8
    }

    public void m(Activity r2) {
        o(r2, k().getDecorView());
    }

    public void p() {
        Window r0 = k();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.getDecorView();
        r0.getDecorView().setSystemUiVisibility(5894);
    }

    public void q() {
        r(g);
    }

    @RequiresApi
    boolean s(Activity r2) {
        if (r2.getWindow().getAttributes().layoutInDisplayCutoutMode != 1) goto L5;
        return true;
    L5:
        return false;
    }

    void x(Activity r3, int r4) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        WindowManager.LayoutParams r0 = r3.getWindow().getAttributes();
        r0.layoutInDisplayCutoutMode = r4;
        r3.getWindow().setAttributes(r0);
        return;
    }

    public void y(Activity r5) {
        if (i == false) goto L5;
        return;
    L5:
        i = true;
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.e.n, Boolean.TRUE));
        return;
    L8:
        if (s(r5) == false) goto L10;
        return;
    L10:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.e.n, Boolean.TRUE));
        x(r5, 1);
    }

    public void z() {
        Window r0 = k();
        int r1 = Build.VERSION.SDK_INT;
        int r2 = ((r0.getDecorView().getSystemUiVisibility() | 256) | Segment.SHARE_MINIMUM) | 4096;
        r0.getDecorView().setSystemUiVisibility(r2);
        if (r1 < 28) goto L6;
        WindowManager.LayoutParams r3 = r0.getAttributes();
        r3.layoutInDisplayCutoutMode = 1;
        r0.setAttributes(r3);
    L6:
        if (r1 > 21) goto L9;
        r0.addFlags(67108864);
        return;
    }
}
