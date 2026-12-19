package com.applovin.impl;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface x1 {

    public interface a {

        /* JADX INFO: renamed from: com.applovin.impl.x1$a$a, reason: collision with other inner class name */
        public static final class C0147a {
            private final CopyOnWriteArrayList a;

            /* JADX INFO: renamed from: com.applovin.impl.x1$a$a$a, reason: collision with other inner class name */
            private static final class C0148a {
                private final Handler a;
                private final a b;
                private boolean c;

                public C0148a(Handler r1, a r2) {
                    this.a = r1;
                    this.b = r2;
                }

                static /* synthetic */ a a(C0148a r0) {
                    return r0.b;
                }

                static /* synthetic */ boolean b(C0148a r0) {
                    return r0.c;
                }

                static /* synthetic */ Handler c(C0148a r0) {
                    return r0.a;
                }

                public void a() {
                    this.c = true;
                }
            }

            public C0147a() {
                this.a = new CopyOnWriteArrayList();
            }

            private static /* synthetic */ void a(C0148a r6, int r7, long r8, long r10) {
                C0148a.a(r6).a(r7, r8, r10);
            }

            public static /* synthetic */ void b(C0148a r0, int r1, long r2, long r4) {
                a(r0, r1, r2, r4);
            }

            public void a(final int r11, final long r12, final long r14) {
                Iterator r0 = this.a.iterator();
            L4:
                if (r0.hasNext() == false) goto L8;
                final C0148a r3 = (C0148a) r0.next();
                if (C0148a.b(r3) == true) goto L4;
                C0148a.c(r3).post(new n90(r3, r11, r12, r14));
                goto L4
            }

            public void a(Handler r3, a r4) {
                a1.a(r3);
                a1.a(r4);
                a(r4);
                this.a.add(new C0148a(r3, r4));
            }

            public void a(a r4) {
                Iterator r0 = this.a.iterator();
            L4:
                if (r0.hasNext() == false) goto L8;
                C0148a r1 = (C0148a) r0.next();
                if (C0148a.a(r1) != r4) goto L4;
                r1.a();
                this.a.remove(r1);
                goto L4
            }
        }

        void a(int r1, long r2, long r4);
    }

    yo a();

    void a(Handler r1, a r2);

    void a(a r1);
}
