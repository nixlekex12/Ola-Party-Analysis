package com.duowan.sword.plugin;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class s {
    private static g a;
    private static final g b = null;

    public static class a implements g {
        public a() {
        }

        @Override // com.duowan.sword.plugin.g
        public void a(String r2, String r3, Object... r4) {
            if (r4 != null) goto L4;
        L7:
            Log.e(r2, r3);
            return;
        L4:
            if (r4.length == 0) goto L7;
            r3 = String.format(r3, r4);
            goto L7
        }

        @Override // com.duowan.sword.plugin.g
        public void b(String r2, Throwable r3, String r4, Object... r5) {
            if (r5 != null) goto L12;
        L7:
            if (r4 != null) goto L9;
            r4 = "";
        L9:
            Log.e(r2, r4 + "  " + Log.getStackTraceString(r3));     // Catch: Exception -> L11
            return;
        L14:
            return;
        L12:
            if (r5.length == 0) goto L7;
            r4 = String.format(r4, r5);     // Catch: Exception -> L11
            goto L7
        }

        @Override // com.duowan.sword.plugin.g
        public void d(String r1, String r2, Object... r3) {
            if (t.f() == true) goto L5;
            return;
        L5:
            if (r3 != null) goto L7;
            return;
        L7:
            if (r3.length == 0) goto L12;
            String.format(r2, r3);
            return;
        }

        @Override // com.duowan.sword.plugin.g
        public void i(String r2, String r3, Object... r4) {
            if (r4 != null) goto L4;
        L7:
            Log.i(r2, r3);
            return;
        L4:
            if (r4.length == 0) goto L7;
            r3 = String.format(r3, r4);
            goto L7
        }

        @Override // com.duowan.sword.plugin.g
        public void v(String r1, String r2, Object... r3) {
            if (t.f() == true) goto L5;
            return;
        L5:
            if (r3 != null) goto L7;
            return;
        L7:
            if (r3.length == 0) goto L12;
            String.format(r2, r3);
            return;
        }

        @Override // com.duowan.sword.plugin.g
        public void w(String r2, String r3, Object... r4) {
            if (r4 != null) goto L4;
        L7:
            Log.w(r2, r3);
            return;
        L4:
            if (r4.length == 0) goto L7;
            r3 = String.format(r3, r4);
            goto L7
        }
    }

    static {
        b = new a();
    }

    public static void a(String r3, String r4, Object... r5) {
        d().d("SWORD:" + r3, r4, r5);
    }

    public static void b(String r3, String r4, Object... r5) {
        d().a("SWORD:" + r3, r4, r5);
    }

    public static void c(String r3, Throwable r4, String r5, Object... r6) {
        d().b("SWORD:" + r3, r4, r5, r6);
        e(r4);
    }

    private static g d() {
        g r0 = a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return b;
    }

    private static void e(Throwable r1) {
        if (t.f() == true) goto L5;
        return;
    L5:
        if ((r1 instanceof RuntimeException) == false) goto L9;
        throw ((RuntimeException) r1);
    L9:
        throw new RuntimeException(r1);
    }

    public static void f(String r3, String r4, Object... r5) {
        d().i("SWORD:" + r3, r4, r5);
    }

    public static void g(g r0) {
        a = r0;
    }

    public static void h(String r3, String r4, Object... r5) {
        d().v("SWORD:" + r3, r4, r5);
        if (t.g() == true) goto L6;
        b.v("SWORD:" + r3, r4, r5);
        return;
    }

    public static void i(String r3, String r4, Object... r5) {
        d().w("SWORD:" + r3, r4, r5);
    }
}
