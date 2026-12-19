package com.yy.appbase.ui.toast;

import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.appbase.ui.toast.a$a, reason: collision with other inner class name */
    class RunnableC0775a implements Runnable {
        final /* synthetic */ y a;

        RunnableC0775a(y r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().l(this.a);
        }
    }

    private static void a(g r1) {
        y r2 = y.b(com.yy.appbase.notify.a.o, r1);
        if (u.O() == false) goto L5;
        z.i().l(r2);
        return;
    L5:
        u.W(new RunnableC0775a(r2));
    }

    public static void b(CharSequence r1, long r2, float r4, boolean r5) {
        g r0 = new g();
        r0.a = r1;
        r0.b = r2;
        r0.d = 10;
        r0.e = r4;
        r0.f = r5;
        a(r0);
    }
}
