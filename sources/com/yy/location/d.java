package com.yy.location;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.location.inner.LocationHandler;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private static volatile c a;
    private static long b;
    private static LocationHandler c;
    private static com.yy.location.b d;

    class a implements b {

        /* JADX INFO: renamed from: com.yy.location.d$a$a, reason: collision with other inner class name */
        class RunnableC2640a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2640a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            @SuppressLint({"MissingPermission"})
            public void run() {
                if (d.e() == null) goto L6;
                d.e().C();
                return;
            }
        }

        a() {
        }

        @Override // com.yy.location.d.b
        public void a() {
            long r0 = System.currentTimeMillis();
            m.l("LocationHelper", "location permission is valid mLastLocationTime: %s, curTiem: %s", new Object[]{Long.valueOf(d.a()), Long.valueOf(r0)});
            if (d.a() > 0) goto L5;
        L10:
            d.b(r0);
            u.q(new RunnableC2640a(this));
            return;
        L5:
            if ((r0 - d.a()) >= 1800000) goto L10;
            if (d.e() == null) goto L12;
            d.e().F();
            return;
        }

        @Override // com.yy.location.d.b
        public void b() {
            m.l("LocationHelper", "location permission is not valid", new Object[0]);
            if (d.e() == null) goto L6;
            d.e().r();
            return;
        }
    }

    public interface b {
        void a();

        void b();
    }

    public interface c {
        void a(b r1);

        boolean b();
    }

    static /* synthetic */ long a() {
        return b;
    }

    static /* synthetic */ long b(long r0) {
        b = r0;
        return r0;
    }

    public static void c(com.yy.location.a r1) {
        if (e() == null) goto L6;
        e().m(r1);
        return;
    }

    public static boolean d() {
        if (a == null) goto L11;
        boolean r0 = a.b();
        if (Build.VERSION.SDK_INT < 23) goto L10;
        if (r0 == true) goto L10;
        if (e() == null) goto L10;
        e().r();
    L10:
        return r0;
    L11:
        boolean r1 = f.a(com.yy.base.g.b);
        if (e() == null) goto L14;
        boolean r2 = e().D();
    L15:
        if (r1 == false) goto L18;
        if (r2 == true) goto L18;
        return true;
    L18:
        return false;
    L14:
        r2 = true;
        goto L15
    }

    @Nullable
    public static LocationHandler e() {
        if (c != null) goto L8;
        if (d == null) goto L8;
        c = new LocationHandler(com.yy.base.g.b, d);
    L8:
        return c;
    }

    @Nullable
    public static e f(boolean r1) {
        if (e() != null) goto L5;
        return null;
    L5:
        return e().t(r1);
    }

    @Nullable
    public static e g() {
        if (e() != null) goto L5;
        return null;
    L5:
        return e().u();
    }

    public static void h() {
        if (a == null) goto L6;
        a.a(new a());
        return;
    }

    public static void i(com.yy.location.a r1) {
        if (e() == null) goto L6;
        e().N(r1);
        return;
    }

    public static void j(com.yy.location.c r1) {
        if (e() == null) goto L6;
        e().O(r1);
        return;
    }

    public static void k(com.yy.location.b r0) {
        d = r0;
    }

    public static void l(c r0) {
        a = r0;
    }
}
