package com.yy.hiyo.mixmodule.auto;

import android.os.Debug;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.env.l;
import com.yy.base.imageloader.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class b {
    private static b e;
    private Map<Integer, com.yy.hiyo.mixmodule.auto.c> a;
    private c b;
    private m c;
    private d d;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = SystemClock.elapsedRealtime();
            l.t0 = true;
            y r2 = y.a(com.yy.framework.core.e.o);
            r2.b = 15;
            long r1 = r0 % 3;
            if (r1 != 0) goto L6;
        L4:
            z.i().l(r2);
        L9:
            this.a.i();
            return;
        L6:
            if (r1 != 1) goto L8;
            g.g();
            goto L9
        L8:
            g.r0(15);
            goto L4
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.auto.b$b, reason: collision with other inner class name */
    class RunnableC2086b implements Runnable {
        final /* synthetic */ b a;

        RunnableC2086b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Debug.isDebuggerConnected() == false) goto L6;
            return;
        L6:
            if (com.yy.appbase.account.b.n() > 0) goto L10;
        L7:
            this.a.h();
            return;
        L10:
            if (com.yy.hiyo.mixmodule.auto.a.tO() == true) goto L13;
            return;
        L13:
            if (b.a(this.a) != null) goto L15;
            return;
        L15:
            if (b.a(this.a).k2() != null) goto L18;
            return;
        L18:
            if (b.a(this.a) != null) goto L20;
            return;
        L20:
            AbstractWindow r0 = b.a(this.a).k2().f();
            if (r0 == null) goto L23;
            String r1 = r0.getName();
        L25:
            if (p1.k(r1, "LoginTypeSelect") == true) goto L7;
            if (p1.k(r1, "BasicProfile") == true) goto L7;
            if (p1.k(r1, "PhoneLogin") == true) goto L7;
            if (p1.k(r1, "PrePhoneLogin") == true) goto L7;
            if (p1.k(r1, "Splash") == true) goto L7;
            if (p1.k(r1, "Camera") == true) goto L7;
            if (p1.k(r1, "ChooseInterestLabelWindow") == true) goto L7;
            if ((r0 instanceof com.yy.hiyo.login.security.route.b) == true) goto L7;
            if (com.yy.base.g.o == false) goto L44;
            return;
        L44:
            if (d1.g("hasstorageper", false) == true) goto L47;
            return;
        L47:
            throw new RuntimeException("启动完成标志没有设置，请检查！sIsAppStartFinished=" + com.yy.base.g.o + ", KEY_HAS_STORAGE_PERMISSION = " + d1.g("hasstorageper", false));
        L23:
            r1 = "";
            goto L25
        }
    }

    private static class c extends com.yy.framework.core.l {
        private WeakReference<b> a;

        c(m r2) {
            super(r2);
            z.i().p(com.yy.framework.core.e.b, this);
            z.i().p(com.yy.framework.core.e.c, this);
        }

        @Override // com.yy.framework.core.b, com.yy.framework.core.t
        public void notify(y r2) {
            super.notify(r2);
            WeakReference<b> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.get() != null) goto L7;
            return;
        L7:
            if (r2.a != com.yy.framework.core.e.b) goto L12;
            this.a.get().g();
            b.b(this.a.get());
            this.a.clear();
            this.a = null;
            return;
        }
    }

    private b() {
        this.a = new HashMap();
    }

    static /* synthetic */ m a(b r0) {
        return r0.c;
    }

    static /* synthetic */ void b(b r0) {
        r0.f();
    }

    public static b d() {
        if (e != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        e = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    private void f() {
        this.b = null;
    }

    public void c() {
        if (com.yy.hiyo.mixmodule.auto.a.tO() == false) goto L6;
        this.b = null;
        g();
        this.c = null;
        return;
    }

    public void e(m r2) {
        if (d.mP() == true) goto L5;
        return;
    L5:
        this.c = r2;
        h();
        i();
        if (r2 == null) goto L9;
        d r3 = new d(this.c);
        this.d = r3;
        r3.oP();
        return;
    }

    public void g() {
        Map<Integer, com.yy.hiyo.mixmodule.auto.c> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L21;
        Iterator<com.yy.hiyo.mixmodule.auto.c> r1 = this.a.values().iterator();
    L9:
        if (r1.hasNext() == false) goto L13;
        com.yy.hiyo.mixmodule.auto.c r2 = r1.next();
        if (r2 == null) goto L9;
        r2.stop();
        goto L9
    L13:
        this.a.clear();
        return;
    }

    public void h() {
        if (Debug.isDebuggerConnected() == false) goto L5;
        return;
    L5:
        u.X(new RunnableC2086b(this), 35000);
    }

    public void i() {
        u.X(new a(this), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }
}
