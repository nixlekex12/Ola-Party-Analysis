package com.yy.hiidostatis.defs.controller;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    private com.yy.hiidostatis.defs.interf.d a;

    class a implements com.yy.hiidostatis.message.h.a {
        final /* synthetic */ Context a;
        final /* synthetic */ h b;

        a(h r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiidostatis.message.h.a
        public void a(boolean r5) {
            com.yy.hiidostatis.inner.util.log.c.m(h.class, "report Install %b", new Object[]{Boolean.valueOf(r5)});
            if (r5 == false) goto L6;
            b.c(this.a);
            return;
        }
    }

    private static class b {
        private static final Object a = null;
        private static a b;

        public static class a {
            public boolean a;
            public int b;

            public a() {
            }
        }

        static {
            a = b.class;
        }

        private b() {
        }

        public static a a(Context r2) {
            a r0 = b;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Object r1 = a;
            monitor-enter(r1);
            a r3 = b;     // Catch: Throwable -> L14
            if (r3 == null) goto L11;
            monitor-exit(r1);     // Catch: Throwable -> L14
            return r3;
        L11:
            a r4 = b(r2);     // Catch: Throwable -> L14
            b = r4;     // Catch: Throwable -> L14
            monitor-exit(r1);     // Catch: Throwable -> L14
            return r4;
        L14:
            th = move-exception;
            throw th;
        }

        private static a b(Context r9) {
            a r1 = new a();
            int r4 = com.yy.hiidostatis.inner.util.c.b().b(r9, "PREF_KEY_VERSION_NO", -1);     // Catch: Throwable -> L20
            String r5 = com.yy.hiidostatis.inner.util.c.b().d(r9, "PREF_KEY_VERSION_NAME", "");     // Catch: Throwable -> L20
            int r7 = com.yy.hiidostatis.inner.util.a.L(r9);     // Catch: Throwable -> L20
            String r10 = com.yy.hiidostatis.inner.util.a.K(r9);     // Catch: Throwable -> L20
            if (r4 != (-1)) goto L6;
        L11:
            boolean r11 = false;
        L12:
            r1.a = r11;     // Catch: Throwable -> L20
            if (r4 == (-1)) goto L15;
        L17:
            int r12 = 0;
        L18:
            r1.b = r12;     // Catch: Throwable -> L20
        L22:
            return r1;
        L15:
            if (r5.equals("") == false) goto L17;
            r12 = 1;
            goto L18
        L6:
            if (r5.equals("") == true) goto L11;
            if (r4 != r7) goto L11;
            if (r5.equals(r10) == false) goto L11;
            r11 = true;
        L20:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(b.class, "init exception = %s", new Object[]{th});
            goto L22
        }

        public static void c(Context r4) {
            a(r4).a = true;
            int r0 = com.yy.hiidostatis.inner.util.a.L(r4);
            String r1 = com.yy.hiidostatis.inner.util.a.K(r4);
            com.yy.hiidostatis.inner.util.c.b().f(r4, "PREF_KEY_VERSION_NO", r0);
            com.yy.hiidostatis.inner.util.c.b().h(r4, "PREF_KEY_VERSION_NAME", r1);
        }
    }

    public h(com.yy.hiidostatis.defs.interf.d r1) {
        this.a = r1;
    }

    public void a(Context r4) {
        b.a r0 = b.a(r4);
        if (r0.a == true) goto L6;
        this.a.g(r0.b, new a(this, r4));
        return;
    }
}
