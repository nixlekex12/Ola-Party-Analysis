package com.yy.base.startup;

import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    public static abstract class a implements Runnable {
        private boolean a;

        public a() {
        }

        public abstract void a();

        public abstract String b();

        protected boolean c() {
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L5;
        L7:
            this.a = false;
            b();
            a();
            this.a = true;
            return;
        L5:
            if (c() == true) goto L7;
        }
    }

    public b() {
    }

    public void a(a r3) {
        u.X(r3, 0);
    }
}
