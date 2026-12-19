package com.bykv.vk.openvk.preload.b;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    Class<? extends d> a;
    com.bykv.vk.openvk.preload.b.b.a b;
    Object[] c;

    public static final class a {
        Class<? extends d> a;
        public com.bykv.vk.openvk.preload.b.b.a b;
        public Object[] c;

        public a() {
        }

        public final a a(Class<? extends d> r2) {
            if (r2 == null) goto L6;
            this.a = r2;
            return this;
        L6:
            throw new IllegalArgumentException("interceptor class == null");
        }

        public final h a() {
            return new h(this, 0);
        }
    }

    private h(a r3) {
        Class<? extends d> r0 = r3.a;
        this.a = r0;
        this.b = r3.b;
        this.c = r3.c;
        if (r0 == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Interceptor class == null");
    }

    /* synthetic */ h(a r1, byte r2) {
        this(r1);
    }
}
