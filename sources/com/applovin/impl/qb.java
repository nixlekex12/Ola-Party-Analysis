package com.applovin.impl;

import java.lang.ref.WeakReference;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public interface qb {

    public interface a {
        Object a();
    }

    public interface b {
        void a(Object r1);
    }

    public static class c implements qb {
        private final int a;
        private final Stack b;

        public c() {
            this(3);
        }

        public c(int r2) {
            this.b = new Stack();
            this.a = r2;
        }

        @Override // com.applovin.impl.qb
        public synchronized Object a(a r2) {
            monitor-enter(this);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (this.b.isEmpty() == false) goto L6;
            Object r3 = r2.a();     // Catch: Throwable -> L9
        L7:
            monitor-exit(this);
            return r3;
        L6:
            r3 = this.b.pop();     // Catch: Throwable -> L9
            goto L7
        }

        @Override // com.applovin.impl.qb
        public synchronized void a(Object r3, b r4) {
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L4:
            if (this.b.size() >= this.a) goto L16;
            this.b.push(r3);     // Catch: Throwable -> L13
        L11:
            monitor-exit(this);
            return;
        L16:
            r4.a(r3);     // Catch: RuntimeException -> L9 Throwable -> L13
        L9:
            e = move-exception;
            o6.a(e);     // Catch: Throwable -> L13
            goto L11
        }
    }

    public static class d implements qb {
        private final c a;

        public d() {
            this.a = new c();
        }

        private static /* synthetic */ void a(b r0, Object r1, WeakReference r2) {
            r0.a(r1);
        }

        private static /* synthetic */ WeakReference b(a r1) {
            return new WeakReference(r1.a());
        }

        public static /* synthetic */ WeakReference c(a r0) {
            return b(r0);
        }

        public static /* synthetic */ void d(b r0, Object r1, WeakReference r2) {
            a(r0, r1, r2);
        }

        @Override // com.applovin.impl.qb
        public Object a(final a r3) {
        L2:
            Object r0 = ((WeakReference) this.a.a(new v30(r3))).get();
            if (r0 == null) goto L2;
            return r0;
        }

        @Override // com.applovin.impl.qb
        public void a(final Object r4, final b r5) {
            o6.a(r4);
            this.a.a(new WeakReference(r4), new u30(r5, r4));
        }
    }

    Object a(a r1);

    void a(Object r1, b r2);
}
