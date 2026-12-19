package com.applovin.impl;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public interface z6 {
    public static final z6 a = null;
    public static final z6 b = null;

    class a implements z6 {
        a() {
        }

        @Override // com.applovin.impl.z6
        public int a(d9 r1) {
            if (r1.p == null) goto L5;
            return 1;
        L5:
            return 0;
        }

        @Override // com.applovin.impl.z6
        public x6 a(Looper r2, y6.a r3, d9 r4) {
            if (r4.p != null) goto L7;
            return null;
        L7:
            return new s7(new x6.a(new tp(1), 6001));
        }

        @Override // com.applovin.impl.z6
        public /* synthetic */ void a() {
            jb0.a(this);
        }

        @Override // com.applovin.impl.z6
        public /* synthetic */ b b(Looper r1, y6.a r2, d9 r3) {
            return jb0.b(this, r1, r2, r3);
        }

        @Override // com.applovin.impl.z6
        public /* synthetic */ void b() {
            jb0.c(this);
        }
    }

    public interface b {
        public static final b a = null;

        static {
            a = new kb0();
        }

        void a();
    }

    static {
        a r0 = new a();
        a = r0;
        b = r0;
    }

    int a(d9 r1);

    x6 a(Looper r1, y6.a r2, d9 r3);

    void a();

    b b(Looper r1, y6.a r2, d9 r3);

    void b();
}
