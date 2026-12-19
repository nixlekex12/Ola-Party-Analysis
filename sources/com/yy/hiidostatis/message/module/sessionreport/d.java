package com.yy.hiidostatis.message.module.sessionreport;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final com.yy.hiidostatis.message.module.sessionreport.a a = null;
    public static final com.yy.hiidostatis.message.module.sessionreport.a b = null;
    public static final com.yy.hiidostatis.message.module.sessionreport.a c = null;
    public static final com.yy.hiidostatis.message.module.sessionreport.a d = null;
    public static final com.yy.hiidostatis.message.module.sessionreport.a e = null;
    public static final com.yy.hiidostatis.message.module.sessionreport.a f = null;
    public static final com.yy.hiidostatis.message.module.sessionreport.a g = null;

    static class a implements com.yy.hiidostatis.message.module.sessionreport.a {
        a() {
        }

        @Override // com.yy.hiidostatis.message.module.sessionreport.a
        public com.yy.hiidostatis.message.module.sessionreport.b a(Number r5, com.yy.hiidostatis.message.module.sessionreport.b r6) {
            if (d.a(r5) == true) goto L5;
        L9:
            Number r7 = Double.valueOf(d.c(r5) + d.c(r6.b));
        L8:
            return r6.b(r7);
        L5:
            if (d.a(r6.b) == false) goto L9;
            r7 = Long.valueOf(d.b(r5) + d.b(r6.b));
            goto L8
        }
    }

    static class b implements com.yy.hiidostatis.message.module.sessionreport.a {
        b() {
        }

        @Override // com.yy.hiidostatis.message.module.sessionreport.a
        public com.yy.hiidostatis.message.module.sessionreport.b a(Number r5, com.yy.hiidostatis.message.module.sessionreport.b r6) {
            return r6.b(Double.valueOf((d.c(r5) + d.c(r6.b)) / ((double) (r6.c.get() + 1))));
        }
    }

    static class c implements com.yy.hiidostatis.message.module.sessionreport.a {
        c() {
        }

        @Override // com.yy.hiidostatis.message.module.sessionreport.a
        public com.yy.hiidostatis.message.module.sessionreport.b a(Number r5, com.yy.hiidostatis.message.module.sessionreport.b r6) {
            if (r6.b != null) goto L7;
            return r6.b(r5);
        L7:
            if (d.a(r5) == true) goto L9;
        L13:
            Number r7 = Double.valueOf(Math.max(d.c(r5), d.c(r6.b)));
        L12:
            return r6.b(r7);
        L9:
            if (d.a(r6.b) == false) goto L13;
            r7 = Long.valueOf(Math.max(d.b(r5), d.b(r6.b)));
            goto L12
        }
    }

    /* JADX INFO: renamed from: com.yy.hiidostatis.message.module.sessionreport.d$d, reason: collision with other inner class name */
    static class C1024d implements com.yy.hiidostatis.message.module.sessionreport.a {
        C1024d() {
        }

        @Override // com.yy.hiidostatis.message.module.sessionreport.a
        public com.yy.hiidostatis.message.module.sessionreport.b a(Number r5, com.yy.hiidostatis.message.module.sessionreport.b r6) {
            if (r6.b != null) goto L7;
            return r6.b(r5);
        L7:
            if (d.a(r5) == true) goto L9;
        L13:
            Number r7 = Double.valueOf(Math.min(d.c(r5), d.c(r6.b)));
        L12:
            return r6.b(r7);
        L9:
            if (d.a(r6.b) == false) goto L13;
            r7 = Long.valueOf(Math.min(d.b(r5), d.b(r6.b)));
            goto L12
        }
    }

    static class e implements com.yy.hiidostatis.message.module.sessionreport.a {
        e() {
        }

        @Override // com.yy.hiidostatis.message.module.sessionreport.a
        public com.yy.hiidostatis.message.module.sessionreport.b a(Number r1, com.yy.hiidostatis.message.module.sessionreport.b r2) {
            return r2.a(r1);
        }
    }

    static class f implements com.yy.hiidostatis.message.module.sessionreport.a {
        f() {
        }

        @Override // com.yy.hiidostatis.message.module.sessionreport.a
        public com.yy.hiidostatis.message.module.sessionreport.b a(Number r5, com.yy.hiidostatis.message.module.sessionreport.b r6) {
            if (d.a(r5) == true) goto L5;
        L9:
            Number r7 = Double.valueOf((d.b(r6.b) + d.c(r5)) - d.c((Number) r6.a));
        L8:
            return r6.b(r7);
        L5:
            if (d.a((Number) r6.a) == false) goto L9;
            r7 = Long.valueOf((d.b(r6.b) + d.b(r5)) - d.b((Number) r6.a));
            goto L8
        }
    }

    static class g implements com.yy.hiidostatis.message.module.sessionreport.a {
        g() {
        }

        @Override // com.yy.hiidostatis.message.module.sessionreport.a
        public com.yy.hiidostatis.message.module.sessionreport.b a(Number r5, com.yy.hiidostatis.message.module.sessionreport.b r6) {
            if (d.a(r5) == true) goto L5;
        L9:
            Number r0 = Double.valueOf((d.b(r6.b) + d.c(r5)) - d.c((Number) r6.a));
        L8:
            return r6.b(r0).a(r5);
        L5:
            if (d.a((Number) r6.a) == false) goto L9;
            r0 = Long.valueOf((d.b(r6.b) + d.b(r5)) - d.b((Number) r6.a));
            goto L8
        }
    }

    static {
        a = new a();
        b = new b();
        c = new c();
        d = new C1024d();
        e = new e();
        f = new f();
        g = new g();
    }

    static /* synthetic */ boolean a(Number r0) {
        return d(r0);
    }

    static /* synthetic */ long b(Number r2) {
        return f(r2);
    }

    static /* synthetic */ double c(Number r2) {
        return e(r2);
    }

    private static boolean d(Number r1) {
        if (r1 != null) goto L4;
        return true;
    L4:
        if ((r1 instanceof Long) == false) goto L6;
        return true;
    L6:
        if ((r1 instanceof Integer) == true) goto L13;
        return false;
    L13:
        return true;
    }

    private static double e(Number r2) {
        if (r2 != null) goto L5;
        return 0.0d;
    L5:
        return r2.doubleValue();
    }

    private static long f(Number r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        return r2.longValue();
    }
}
