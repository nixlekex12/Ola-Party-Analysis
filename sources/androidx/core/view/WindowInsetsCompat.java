package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsets$Builder;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class WindowInsetsCompat {

    @NonNull
    public static final WindowInsetsCompat b = null;
    private final l a;

    public static final class Type {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface InsetsType {
        }

        public static int a() {
            return TJ.FLAG_FORCESSE3;
        }

        static int b(int r3) {
            if (r3 != 1) goto L5;
            return 0;
        L5:
            if (r3 != 2) goto L7;
            return 1;
        L7:
            if (r3 != 4) goto L9;
            return 2;
        L9:
            if (r3 != 8) goto L11;
            return 3;
        L11:
            if (r3 != 16) goto L13;
            return 4;
        L13:
            if (r3 != 32) goto L15;
            return 5;
        L15:
            if (r3 != 64) goto L17;
            return 6;
        L17:
            if (r3 != 128) goto L19;
            return 7;
        L19:
            if (r3 != 256) goto L22;
            return 8;
        L22:
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + r3);
        }

        public static int c() {
            return 7;
        }

        public static int d() {
            return 16;
        }
    }

    @RequiresApi
    @SuppressLint({"SoonBlockedPrivateApi"})
    static class a {
        private static Field a;
        private static Field b;
        private static Field c;
        private static boolean d;

        static {
            Field r0 = View.class.getDeclaredField("mAttachInfo");     // Catch: ReflectiveOperationException -> L4
            a = r0;     // Catch: ReflectiveOperationException -> L4
            r0.setAccessible(true);     // Catch: ReflectiveOperationException -> L4
            Class<?> r1 = Class.forName("android.view.View$AttachInfo");     // Catch: ReflectiveOperationException -> L4
            Field r2 = r1.getDeclaredField("mStableInsets");     // Catch: ReflectiveOperationException -> L4
            b = r2;     // Catch: ReflectiveOperationException -> L4
            r2.setAccessible(true);     // Catch: ReflectiveOperationException -> L4
            Field r3 = r1.getDeclaredField("mContentInsets");     // Catch: ReflectiveOperationException -> L4
            c = r3;     // Catch: ReflectiveOperationException -> L4
            r3.setAccessible(true);     // Catch: ReflectiveOperationException -> L4
            d = true;     // Catch: ReflectiveOperationException -> L4
            return;
        L4:
            e = move-exception;
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
        }

        @Nullable
        public static WindowInsetsCompat a(@NonNull View r4) {
            if (d == true) goto L5;
        L17:
            return null;
        L5:
            if (r4.isAttachedToWindow() == false) goto L17;
            Object r0 = a.get(r4.getRootView());     // Catch: IllegalAccessException -> L15
            if (r0 == null) goto L17;
            Rect r2 = (Rect) b.get(r0);     // Catch: IllegalAccessException -> L15
            Rect r1 = (Rect) c.get(r0);     // Catch: IllegalAccessException -> L15
            if (r2 == null) goto L17;
            if (r1 == null) goto L17;
            WindowInsetsCompat r3 = new b().b(androidx.core.graphics.e.c(r2)).c(androidx.core.graphics.e.c(r1)).a();     // Catch: IllegalAccessException -> L15
            r3.t(r3);     // Catch: IllegalAccessException -> L15
            r3.d(r4.getRootView());     // Catch: IllegalAccessException -> L15
            return r3;
        L15:
            e = move-exception;
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
            goto L17
        }
    }

    public static final class b {
        private final f a;

        public b() {
            int r0 = Build.VERSION.SDK_INT;
            if (r0 < 30) goto L7;
            f r1 = new e();
        L5:
            this.a = r1;
            return;
        L7:
            if (r0 < 29) goto L9;
            r1 = new d();
            goto L5
        L9:
            r1 = new c();
            goto L5
        }

        public b(@NonNull WindowInsetsCompat r3) {
            int r0 = Build.VERSION.SDK_INT;
            if (r0 < 30) goto L7;
            f r1 = new e(r3);
        L5:
            this.a = r1;
            return;
        L7:
            if (r0 < 29) goto L9;
            r1 = new d(r3);
            goto L5
        L9:
            r1 = new c(r3);
            goto L5
        }

        @NonNull
        public WindowInsetsCompat a() {
            return this.a.b();
        }

        @NonNull
        @Deprecated
        public b b(@NonNull androidx.core.graphics.e r2) {
            this.a.d(r2);
            return this;
        }

        @NonNull
        @Deprecated
        public b c(@NonNull androidx.core.graphics.e r2) {
            this.a.f(r2);
            return this;
        }
    }

    @RequiresApi
    private static class c extends f {
        private static Field e;
        private static boolean f;
        private static Constructor<WindowInsets> g;
        private static boolean h;
        private WindowInsets c;
        private androidx.core.graphics.e d;

        static {
        }

        c() {
            this.c = h();
        }

        c(@NonNull WindowInsetsCompat r1) {
            super(r1);
            this.c = r1.v();
        }

        @Nullable
        private static WindowInsets h() {
            if (f == false) goto L33;
        L9:
            Field r0 = e;
            if (r0 == null) goto L18;
            WindowInsets r1 = (WindowInsets) r0.get(null);     // Catch: ReflectiveOperationException -> L15
            if (r1 == null) goto L18;
            return new WindowInsets(r1);
        L15:
            e = move-exception;
            Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e);
        L18:
            if (h == false) goto L37;
        L24:
            Constructor<WindowInsets> r2 = g;
            if (r2 != null) goto L31;
        L30:
            return null;
        L31:
            return r2.newInstance(new Object[]{new Rect()});
        L28:
            e = move-exception;
            Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e);
            goto L30
        L37:
            g = WindowInsets.class.getConstructor(new Class[]{Rect.class});     // Catch: ReflectiveOperationException -> L21
        L23:
            h = true;
        L21:
            e = move-exception;
            Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e);
            goto L23
        L33:
            e = WindowInsets.class.getDeclaredField("CONSUMED");     // Catch: ReflectiveOperationException -> L6
        L8:
            f = true;
        L6:
            e = move-exception;
            Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
            goto L8
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        @NonNull
        WindowInsetsCompat b() {
            a();
            WindowInsetsCompat r0 = WindowInsetsCompat.w(this.c);
            r0.r(this.b);
            r0.u(this.d);
            return r0;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void d(@Nullable androidx.core.graphics.e r1) {
            this.d = r1;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void f(@NonNull androidx.core.graphics.e r5) {
            WindowInsets r0 = this.c;
            if (r0 == null) goto L6;
            this.c = r0.replaceSystemWindowInsets(r5.a, r5.b, r5.c, r5.d);
            return;
        }
    }

    @RequiresApi
    private static class d extends f {
        final WindowInsets$Builder c;

        d() {
            this.c = new WindowInsets$Builder();
        }

        d(@NonNull WindowInsetsCompat r2) {
            super(r2);
            WindowInsets r3 = r2.v();
            if (r3 == null) goto L5;
            WindowInsets$Builder r0 = new WindowInsets$Builder(r3);
        L6:
            this.c = r0;
            return;
        L5:
            r0 = new WindowInsets$Builder();
            goto L6
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        @NonNull
        WindowInsetsCompat b() {
            a();
            WindowInsetsCompat r0 = WindowInsetsCompat.w(androidx.core.splashscreen.c.a(this.c));
            r0.r(this.b);
            return r0;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void c(@NonNull androidx.core.graphics.e r2) {
            n3.a(this.c, r2.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void d(@NonNull androidx.core.graphics.e r2) {
            m3.a(this.c, r2.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void e(@NonNull androidx.core.graphics.e r2) {
            o3.a(this.c, r2.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void f(@NonNull androidx.core.graphics.e r2) {
            l3.a(this.c, r2.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void g(@NonNull androidx.core.graphics.e r2) {
            k3.a(this.c, r2.e());
        }
    }

    @RequiresApi
    private static class e extends d {
        e() {
        }

        e(@NonNull WindowInsetsCompat r1) {
            super(r1);
        }
    }

    private static class f {
        private final WindowInsetsCompat a;
        androidx.core.graphics.e[] b;

        f() {
            this(new WindowInsetsCompat(null));
        }

        f(@NonNull WindowInsetsCompat r1) {
            this.a = r1;
        }

        protected final void a() {
            androidx.core.graphics.e[] r0 = this.b;
            if (r0 == null) goto L19;
            androidx.core.graphics.e r1 = r0[Type.b(1)];
            androidx.core.graphics.e r2 = this.b[Type.b(2)];
            if (r2 != null) goto L7;
            r2 = this.a.f(2);
        L7:
            if (r1 != null) goto L9;
            r1 = this.a.f(1);
        L9:
            f(androidx.core.graphics.e.a(r1, r2));
            androidx.core.graphics.e r3 = this.b[Type.b(16)];
            if (r3 == null) goto L12;
            e(r3);
        L12:
            androidx.core.graphics.e r4 = this.b[Type.b(32)];
            if (r4 == null) goto L15;
            c(r4);
        L15:
            androidx.core.graphics.e r5 = this.b[Type.b(64)];
            if (r5 == null) goto L20;
            g(r5);
            return;
        L20:
            return;
        }

        @NonNull
        WindowInsetsCompat b() {
            throw null;
        }

        void c(@NonNull androidx.core.graphics.e r1) {
        }

        void d(@NonNull androidx.core.graphics.e r1) {
            throw null;
        }

        void e(@NonNull androidx.core.graphics.e r1) {
        }

        void f(@NonNull androidx.core.graphics.e r1) {
            throw null;
        }

        void g(@NonNull androidx.core.graphics.e r1) {
        }
    }

    @RequiresApi
    private static class g extends l {
        private static boolean h;
        private static Method i;
        private static Class<?> j;
        private static Field k;
        private static Field l;

        @NonNull
        final WindowInsets c;
        private androidx.core.graphics.e[] d;
        private androidx.core.graphics.e e;
        private WindowInsetsCompat f;
        androidx.core.graphics.e g;

        static {
        }

        g(@NonNull WindowInsetsCompat r1, @NonNull WindowInsets r2) {
            super(r1);
            this.c = r2;
        }

        g(@NonNull WindowInsetsCompat r2, @NonNull g r3) {
            this(r2, new WindowInsets(r3.c));
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.e t(int r4, boolean r5) {
            androidx.core.graphics.e r0 = androidx.core.graphics.e.e;
            int r1 = 1;
        L4:
            if (r1 > 256) goto L10;
            if ((r4 & r1) == 0) goto L9;
            r0 = androidx.core.graphics.e.a(r0, u(r1, r5));
        L9:
            r1 = r1 << 1;
            goto L4
        L10:
            return r0;
        }

        private androidx.core.graphics.e v() {
            WindowInsetsCompat r0 = this.f;
            if (r0 == null) goto L7;
            return r0.h();
        L7:
            return androidx.core.graphics.e.e;
        }

        @Nullable
        private androidx.core.graphics.e w(@NonNull View r5) {
            if (Build.VERSION.SDK_INT >= 30) goto L27;
            if (h == true) goto L7;
            x();
        L7:
            Method r1 = i;
            if (r1 != null) goto L10;
        L25:
            return null;
        L10:
            if (j == null) goto L25;
            if (k == null) goto L25;
            Object r6 = r1.invoke(r5, new Object[0]);     // Catch: ReflectiveOperationException -> L23
            if (r6 != null) goto L19;
            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());     // Catch: ReflectiveOperationException -> L23
            return null;
        L19:
            Rect r7 = (Rect) k.get(l.get(r6));     // Catch: ReflectiveOperationException -> L23
            if (r7 != null) goto L22;
            return null;
        L22:
            return androidx.core.graphics.e.c(r7);
        L23:
            e = move-exception;
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            goto L25
        L27:
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);     // Catch: ReflectiveOperationException -> L5
            Class<?> r1 = Class.forName("android.view.View$AttachInfo");     // Catch: ReflectiveOperationException -> L5
            j = r1;     // Catch: ReflectiveOperationException -> L5
            k = r1.getDeclaredField("mVisibleInsets");     // Catch: ReflectiveOperationException -> L5
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");     // Catch: ReflectiveOperationException -> L5
            k.setAccessible(true);     // Catch: ReflectiveOperationException -> L5
            l.setAccessible(true);     // Catch: ReflectiveOperationException -> L5
        L7:
            h = true;
            return;
        L5:
            e = move-exception;
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            goto L7
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void d(@NonNull View r1) {
            androidx.core.graphics.e r2 = w(r1);
            if (r2 != null) goto L5;
            r2 = androidx.core.graphics.e.e;
        L5:
            q(r2);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void e(@NonNull WindowInsetsCompat r2) {
            r2.t(this.f);
            r2.s(this.g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public boolean equals(Object r2) {
            if (super.equals(r2) == true) goto L7;
            return false;
        L7:
            return Objects.equals(this.g, ((g) r2).g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        public androidx.core.graphics.e g(int r2) {
            return t(r2, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        final androidx.core.graphics.e k() {
            if (this.e != null) goto L6;
            this.e = androidx.core.graphics.e.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
        L6:
            return this.e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat m(int r3, int r4, int r5, int r6) {
            b r0 = new b(WindowInsetsCompat.w(this.c));
            r0.c(WindowInsetsCompat.o(k(), r3, r4, r5, r6));
            r0.b(WindowInsetsCompat.o(i(), r3, r4, r5, r6));
            return r0.a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        boolean o() {
            return this.c.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public void p(androidx.core.graphics.e[] r1) {
            this.d = r1;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void q(@NonNull androidx.core.graphics.e r1) {
            this.g = r1;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void r(@Nullable WindowInsetsCompat r1) {
            this.f = r1;
        }

        @NonNull
        protected androidx.core.graphics.e u(int r5, boolean r6) {
            if (r5 == 1) goto L63;
            androidx.core.graphics.e r2 = null;
            if (r5 != 2) goto L7;
            if (r6 == false) goto L55;
            androidx.core.graphics.e r7 = v();
            androidx.core.graphics.e r8 = i();
            return androidx.core.graphics.e.b(Math.max(r7.a, r8.a), 0, Math.max(r7.c, r8.c), Math.max(r7.d, r8.d));
        L55:
            androidx.core.graphics.e r9 = k();
            WindowInsetsCompat r10 = this.f;
            if (r10 == null) goto L58;
            r2 = r10.h();
        L58:
            int r11 = r9.d;
            if (r2 == null) goto L62;
            r11 = Math.min(r11, r2.d);
        L62:
            return androidx.core.graphics.e.b(r9.a, 0, r9.c, r11);
        L7:
            if (r5 != 8) goto L9;
            androidx.core.graphics.e[] r12 = this.d;
            if (r12 == null) goto L36;
            r2 = r12[Type.b(8)];
        L36:
            if (r2 == null) goto L38;
            return r2;
        L38:
            androidx.core.graphics.e r13 = k();
            androidx.core.graphics.e r14 = v();
            int r15 = r13.d;
            if (r15 > r14.d) goto L41;
            androidx.core.graphics.e r16 = this.g;
            if (r16 == null) goto L51;
            if (r16.equals(androidx.core.graphics.e.e) == true) goto L51;
            int r17 = this.g.d;
            if (r17 <= r14.d) goto L51;
            return androidx.core.graphics.e.b(0, 0, 0, r17);
        L51:
            return androidx.core.graphics.e.e;
        L41:
            return androidx.core.graphics.e.b(0, 0, 0, r15);
        L9:
            if (r5 == 16) goto L32;
            if (r5 == 32) goto L30;
            if (r5 == 64) goto L28;
            if (r5 != 128) goto L17;
            WindowInsetsCompat r18 = this.f;
            if (r18 == null) goto L21;
            p r19 = r18.e();
        L22:
            if (r19 == null) goto L26;
            return androidx.core.graphics.e.b(r19.b(), r19.d(), r19.c(), r19.a());
        L26:
            return androidx.core.graphics.e.e;
        L21:
            r19 = f();
            goto L22
        L17:
            return androidx.core.graphics.e.e;
        L28:
            return l();
        L30:
            return h();
        L32:
            return j();
        L63:
            if (r6 == false) goto L67;
            return androidx.core.graphics.e.b(0, Math.max(v().b, k().b), 0, 0);
        L67:
            return androidx.core.graphics.e.b(0, k().b, 0, 0);
        }
    }

    @RequiresApi
    private static class h extends g {
        private androidx.core.graphics.e m;

        h(@NonNull WindowInsetsCompat r1, @NonNull WindowInsets r2) {
            super(r1, r2);
        }

        h(@NonNull WindowInsetsCompat r1, @NonNull h r2) {
            super(r1, r2);
            this.m = r2.m;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat b() {
            return WindowInsetsCompat.w(this.c.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat c() {
            return WindowInsetsCompat.w(this.c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        final androidx.core.graphics.e i() {
            if (this.m != null) goto L6;
            this.m = androidx.core.graphics.e.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
        L6:
            return this.m;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        boolean n() {
            return this.c.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public void s(@Nullable androidx.core.graphics.e r1) {
            this.m = r1;
        }
    }

    @RequiresApi
    private static class i extends h {
        i(@NonNull WindowInsetsCompat r1, @NonNull WindowInsets r2) {
            super(r1, r2);
        }

        i(@NonNull WindowInsetsCompat r1, @NonNull i r2) {
            super(r1, r2);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat a() {
            return WindowInsetsCompat.w(q3.a(this.c));
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof i) == true) goto L8;
            return false;
        L8:
            i r6 = (i) r5;
            if (Objects.equals(this.c, r6.c) == true) goto L11;
        L13:
            return false;
        L11:
            if (Objects.equals(this.g, r6.g) == false) goto L13;
            return true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @Nullable
        p f() {
            return p.e(p3.a(this.c));
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public int hashCode() {
            return this.c.hashCode();
        }
    }

    @RequiresApi
    private static class j extends i {
        private androidx.core.graphics.e n;
        private androidx.core.graphics.e o;
        private androidx.core.graphics.e p;

        j(@NonNull WindowInsetsCompat r1, @NonNull WindowInsets r2) {
            super(r1, r2);
        }

        j(@NonNull WindowInsetsCompat r1, @NonNull j r2) {
            super(r1, r2);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        androidx.core.graphics.e h() {
            if (this.o != null) goto L6;
            this.o = androidx.core.graphics.e.d(t3.a(this.c));
        L6:
            return this.o;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        androidx.core.graphics.e j() {
            if (this.n != null) goto L6;
            this.n = androidx.core.graphics.e.d(r3.a(this.c));
        L6:
            return this.n;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        androidx.core.graphics.e l() {
            if (this.p != null) goto L6;
            this.p = androidx.core.graphics.e.d(s3.a(this.c));
        L6:
            return this.p;
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat m(int r2, int r3, int r4, int r5) {
            return WindowInsetsCompat.w(u3.a(this.c, r2, r3, r4, r5));
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.l
        public void s(@Nullable androidx.core.graphics.e r1) {
        }
    }

    @RequiresApi
    private static class k extends j {

        @NonNull
        static final WindowInsetsCompat q = null;

        static {
            q = WindowInsetsCompat.w(WindowInsets.CONSUMED);
        }

        k(@NonNull WindowInsetsCompat r1, @NonNull WindowInsets r2) {
            super(r1, r2);
        }

        k(@NonNull WindowInsetsCompat r1, @NonNull k r2) {
            super(r1, r2);
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        final void d(@NonNull View r1) {
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        @NonNull
        public androidx.core.graphics.e g(int r2) {
            return androidx.core.graphics.e.d(v3.a(this.c, m.a(r2)));
        }
    }

    private static class l {

        @NonNull
        static final WindowInsetsCompat b = null;
        final WindowInsetsCompat a;

        static {
            b = new b().a().a().b().c();
        }

        l(@NonNull WindowInsetsCompat r1) {
            this.a = r1;
        }

        @NonNull
        WindowInsetsCompat a() {
            return this.a;
        }

        @NonNull
        WindowInsetsCompat b() {
            return this.a;
        }

        @NonNull
        WindowInsetsCompat c() {
            return this.a;
        }

        void d(@NonNull View r1) {
        }

        void e(@NonNull WindowInsetsCompat r1) {
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof l) == true) goto L8;
            return false;
        L8:
            l r6 = (l) r5;
            if (o() == r6.o()) goto L11;
        L19:
            return false;
        L11:
            if (n() != r6.n()) goto L19;
            if (androidx.core.util.c.a(k(), r6.k()) == false) goto L19;
            if (androidx.core.util.c.a(i(), r6.i()) == false) goto L19;
            if (androidx.core.util.c.a(f(), r6.f()) == false) goto L19;
            return true;
        }

        @Nullable
        p f() {
            return null;
        }

        @NonNull
        androidx.core.graphics.e g(int r1) {
            return androidx.core.graphics.e.e;
        }

        @NonNull
        androidx.core.graphics.e h() {
            return k();
        }

        public int hashCode() {
            return androidx.core.util.c.b(new Object[]{Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f()});
        }

        @NonNull
        androidx.core.graphics.e i() {
            return androidx.core.graphics.e.e;
        }

        @NonNull
        androidx.core.graphics.e j() {
            return k();
        }

        @NonNull
        androidx.core.graphics.e k() {
            return androidx.core.graphics.e.e;
        }

        @NonNull
        androidx.core.graphics.e l() {
            return k();
        }

        @NonNull
        WindowInsetsCompat m(int r1, int r2, int r3, int r4) {
            return b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(androidx.core.graphics.e[] r1) {
        }

        void q(@NonNull androidx.core.graphics.e r1) {
        }

        void r(@Nullable WindowInsetsCompat r1) {
        }

        public void s(androidx.core.graphics.e r1) {
        }
    }

    @RequiresApi
    private static final class m {
        static int a(int r4) {
            int r1 = 0;
            int r2 = 1;
        L4:
            if (r2 > 256) goto L33;
            if ((r4 & r2) == 0) goto L32;
            if (r2 != 1) goto L9;
            int r3 = w3.a();
        L31:
            r1 = r1 | r3;
            goto L32
        L9:
            if (r2 != 2) goto L11;
            r3 = x3.a();
            goto L31
        L11:
            if (r2 != 4) goto L13;
            r3 = y3.a();
            goto L31
        L13:
            if (r2 != 8) goto L15;
            r3 = z3.a();
            goto L31
        L15:
            if (r2 != 16) goto L17;
            r3 = a4.a();
            goto L31
        L17:
            if (r2 != 32) goto L19;
            r3 = b4.a();
            goto L31
        L19:
            if (r2 != 64) goto L21;
            r3 = c4.a();
            goto L31
        L21:
            if (r2 != 128) goto L32;
            r3 = d4.a();
        L32:
            r2 = r2 << 1;
            goto L4
        L33:
            return r1;
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        WindowInsetsCompat r0 = k.q;
    L6:
        b = r0;
        return;
    L5:
        r0 = l.b;
        goto L6
    }

    @RequiresApi
    private WindowInsetsCompat(@NonNull WindowInsets r3) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 30) goto L7;
        l r1 = new k(this, r3);
    L5:
        this.a = r1;
        return;
    L7:
        if (r0 < 29) goto L10;
        r1 = new j(this, r3);
        goto L5
    L10:
        if (r0 < 28) goto L12;
        r1 = new i(this, r3);
        goto L5
    L12:
        r1 = new h(this, r3);
        goto L5
    }

    public WindowInsetsCompat(@Nullable WindowInsetsCompat r3) {
        if (r3 == null) goto L28;
        l r4 = r3.a;
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 30) goto L11;
        if ((r4 instanceof k) == false) goto L11;
        l r1 = new k(this, (k) r4);
    L9:
        this.a = r1;
        r4.e(this);
        return;
    L11:
        if (r0 < 29) goto L16;
        if ((r4 instanceof j) == false) goto L16;
        r1 = new j(this, (j) r4);
    L16:
        if (r0 < 28) goto L21;
        if ((r4 instanceof i) == false) goto L21;
        r1 = new i(this, (i) r4);
    L21:
        if ((r4 instanceof h) == false) goto L24;
        r1 = new h(this, (h) r4);
        goto L9
    L24:
        if ((r4 instanceof g) == false) goto L26;
        r1 = new g(this, (g) r4);
        goto L9
    L26:
        r1 = new l(this);
        goto L9
    L28:
        this.a = new l(this);
    }

    static androidx.core.graphics.e o(@NonNull androidx.core.graphics.e r5, int r6, int r7, int r8, int r9) {
        int r0 = Math.max(0, r5.a - r6);
        int r2 = Math.max(0, r5.b - r7);
        int r3 = Math.max(0, r5.c - r8);
        int r1 = Math.max(0, r5.d - r9);
        if (r0 != r6) goto L9;
        if (r2 != r7) goto L9;
        if (r3 != r8) goto L9;
        if (r1 != r9) goto L9;
        return r5;
    L9:
        return androidx.core.graphics.e.b(r0, r2, r3, r1);
    }

    @NonNull
    @RequiresApi
    public static WindowInsetsCompat w(@NonNull WindowInsets r1) {
        return x(r1, null);
    }

    @NonNull
    @RequiresApi
    public static WindowInsetsCompat x(@NonNull WindowInsets r1, @Nullable View r2) {
        WindowInsetsCompat r0 = new WindowInsetsCompat((WindowInsets) androidx.core.util.h.g(r1));
        if (r2 != null) goto L5;
    L7:
        return r0;
    L5:
        if (ViewCompat.a0(r2) == false) goto L7;
        r0.t(ViewCompat.O(r2));
        r0.d(r2.getRootView());
        goto L7
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat a() {
        return this.a.a();
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat b() {
        return this.a.b();
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat c() {
        return this.a.c();
    }

    void d(@NonNull View r2) {
        this.a.d(r2);
    }

    @Nullable
    public p e() {
        return this.a.f();
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof WindowInsetsCompat) == true) goto L10;
        return false;
    L10:
        return androidx.core.util.c.a(this.a, ((WindowInsetsCompat) r2).a);
    }

    @NonNull
    public androidx.core.graphics.e f(int r2) {
        return this.a.g(r2);
    }

    @NonNull
    @Deprecated
    public androidx.core.graphics.e g() {
        return this.a.h();
    }

    @NonNull
    @Deprecated
    public androidx.core.graphics.e h() {
        return this.a.i();
    }

    public int hashCode() {
        l r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @Deprecated
    public int i() {
        return this.a.k().d;
    }

    @Deprecated
    public int j() {
        return this.a.k().a;
    }

    @Deprecated
    public int k() {
        return this.a.k().c;
    }

    @Deprecated
    public int l() {
        return this.a.k().b;
    }

    @Deprecated
    public boolean m() {
        return !this.a.k().equals(androidx.core.graphics.e.e);
    }

    @NonNull
    public WindowInsetsCompat n(@IntRange int r2, @IntRange int r3, @IntRange int r4, @IntRange int r5) {
        return this.a.m(r2, r3, r4, r5);
    }

    public boolean p() {
        return this.a.n();
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat q(int r2, int r3, int r4, int r5) {
        return new b(this).c(androidx.core.graphics.e.b(r2, r3, r4, r5)).a();
    }

    void r(androidx.core.graphics.e[] r2) {
        this.a.p(r2);
    }

    void s(@NonNull androidx.core.graphics.e r2) {
        this.a.q(r2);
    }

    void t(@Nullable WindowInsetsCompat r2) {
        this.a.r(r2);
    }

    void u(@Nullable androidx.core.graphics.e r2) {
        this.a.s(r2);
    }

    @Nullable
    @RequiresApi
    public WindowInsets v() {
        l r0 = this.a;
        if ((r0 instanceof g) == true) goto L7;
        return null;
    L7:
        return ((g) r0).c;
    }
}
