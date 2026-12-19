package com.yy.base;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static b a;
    public static boolean b;
    public static boolean c;
    public static boolean d;

    /* JADX INFO: renamed from: com.yy.base.a$a, reason: collision with other inner class name */
    public static class C0797a implements b {
        public static final C0797a a = null;

        static {
            a = new C0797a();
        }

        public C0797a() {
        }

        @Override // com.yy.base.a.b
        public void a(String r2, String r3, Object... r4) {
            if (a.c == false) goto L6;
            Log.e(r2, a.a(r3, r4));
            return;
        }

        @Override // com.yy.base.a.b
        public void b(String r2, Throwable r3) {
            if (a.c == false) goto L6;
            Log.w(r2, r3);
            return;
        }

        @Override // com.yy.base.a.b
        public void c(String r2, String r3, Object... r4) {
            if (a.c == false) goto L6;
            Log.e(r2, a.a(r3, r4));
            return;
        }

        @Override // com.yy.base.a.b
        public void d(String r1, String r2, Object... r3) {
            boolean r4 = a.b;
        }

        @Override // com.yy.base.a.b
        public void d(String r2, Throwable r3) {
            if (a.c == false) goto L6;
            Log.e(r2, "", r3);
            return;
        }

        @Override // com.yy.base.a.b
        public void e(String r2, Throwable r3) {
            if (a.c == false) goto L6;
            Log.e(r2, "", r3);
            return;
        }

        @Override // com.yy.base.a.b
        public void i(String r2, String r3, Object... r4) {
            if (a.c == false) goto L6;
            Log.i(r2, a.a(r3, r4));
            return;
        }

        @Override // com.yy.base.a.b
        public void w(String r2, String r3, Object... r4) {
            if (a.c == false) goto L6;
            Log.w(r2, a.a(r3, r4));
            return;
        }
    }

    public interface b {
        void a(String r1, String r2, Object... r3);

        void b(String r1, Throwable r2);

        void c(String r1, String r2, Object... r3);

        void d(String r1, String r2, Object... r3);

        void d(String r1, Throwable r2);

        void e(String r1, Throwable r2);

        void i(String r1, String r2, Object... r3);

        void w(String r1, String r2, Object... r3);
    }

    static {
        a = C0797a.a;
        b = true;
        c = true;
    }

    static /* bridge */ /* synthetic */ String a(String r0, Object[] r1) {
        return j(r0, r1);
    }

    public static void b(String r3, String r4, Object... r5) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.d("Frameworks::" + r3, r4, r5);
        return;
    }

    public static void c(String r3, String r4, Object... r5) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.a("Frameworks::" + r3, r4, r5);
        return;
    }

    public static void d(String r3, Throwable r4) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.d("Frameworks::" + r3, r4);
        return;
    }

    public static void e(Throwable r2) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.d("Frameworks::", r2);
        return;
    }

    public static void f(String r3, String r4) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.c("Frameworks::" + r3, r4, new Object[0]);
    L6:
        if (b == true) goto L8;
        return;
    L8:
        if (d == true) goto L11;
        return;
    L11:
        throw new RuntimeException("HgRouter::" + r4);
    }

    public static void g(String r3, String r4, Throwable r5, Object... r6) {
        b r0 = a;
        if (r0 == null) goto L5;
        r0.c("Frameworks::" + r3, r4, r6);
    L5:
        k(r5);
    }

    public static void h(String r3, Throwable r4) {
        b r0 = a;
        if (r0 == null) goto L5;
        r0.e("Frameworks::" + r3, r4);
    L5:
        k(r4);
    }

    public static void i(Throwable r2) {
        b r0 = a;
        if (r0 == null) goto L5;
        r0.e("Frameworks::", r2);
    L5:
        k(r2);
    }

    private static String j(String r1, Object... r2) {
        if (r2.length <= 0) goto L9;
        return String.format(Locale.getDefault(), r1, r2);
    L10:
        return r1;
    L9:
        return r1;
    }

    private static void k(Throwable r1) {
        if (b == true) goto L5;
        return;
    L5:
        if ((r1 instanceof RuntimeException) == false) goto L9;
        throw ((RuntimeException) r1);
    L9:
        throw new RuntimeException(r1);
    }

    public static void l(String r3, String r4, Object... r5) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.i("Frameworks::" + r3, r4, r5);
        return;
    }

    public static void m(boolean r2, String r3) {
        if (r2 == false) goto L4;
        return;
    L4:
        if (b == true) goto L7;
        c("Frameworks::", r3, new Object[0]);
        return;
    L7:
        throw new RuntimeException("HgRouter::" + r3);
    }

    public static void n(Object r1) {
        if (r1 == null) goto L4;
        boolean r2 = true;
    L5:
        m(r2, "obj is null");
        return;
    L4:
        r2 = false;
        goto L5
    }

    public static void o(Object r0, String r1) {
        if (r0 == null) goto L4;
        boolean r2 = true;
    L5:
        m(r2, r1);
        return;
    L4:
        r2 = false;
        goto L5
    }

    public static void p(b r0) {
        a = r0;
    }

    public static void q(String r3, String r4, Object... r5) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.w("Frameworks::" + r3, r4, r5);
        return;
    }

    public static void r(String r3, Throwable r4) {
        b r0 = a;
        if (r0 == null) goto L6;
        r0.b("Frameworks::" + r3, r4);
        return;
    }
}
