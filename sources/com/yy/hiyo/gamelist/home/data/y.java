package com.yy.hiyo.gamelist.home.data;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import net.ihago.rec.srv.home.GetHomePageV2Res;

/* JADX INFO: loaded from: classes8.dex */
public class y {
    private static final Object a = null;
    private static boolean b;
    private static com.yy.base.taskexecutor.g c;

    class a implements Runnable {
        final /* synthetic */ byte[] a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.data.y$a$a, reason: collision with other inner class name */
        class RunnableC1907a implements Runnable {
            final /* synthetic */ a a;

            RunnableC1907a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r1 = y.d();     // Catch: Exception -> L11
                Object r2 = y.e();     // Catch: Exception -> L11
                monitor-enter(r2);     // Catch: Exception -> L11
                w1.R0(w1.z(r1, false), this.a.a, false);     // Catch: Throwable -> L8
                monitor-exit(r2);     // Catch: Throwable -> L8
            L17:
                return;
            L8:
                th = move-exception;
                throw th;     // Catch: Exception -> L11
            L11:
                e = move-exception;
                com.yy.base.logger.m.c("HomeDataStorage", "writeDataAsync", e, new Object[0]);
            }
        }

        a(byte[] r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.taskexecutor.u.A().execute(new RunnableC1907a(this));
        }
    }

    public interface b<T, E> {
        @WorkerThread
        c<T, E> a(byte[] r1);

        @WorkerThread
        void b(@Nullable c<T, E> r1);
    }

    public static class c<T, E> {
        public T a;
        public E b;

        public c(T r1, E r2) {
            this.a = r1;
            this.b = r2;
        }

        public static <T, E> c<T, E> a() {
            return new c(null, null);
        }
    }

    static {
        a = new Object();
    }

    public static /* synthetic */ void a(b r0) {
        l(r0);
    }

    public static /* synthetic */ void b() {
        k();
    }

    public static /* synthetic */ void c(GetHomePageV2Res r0) {
        m(r0);
    }

    static /* synthetic */ String d() {
        return i();
    }

    static /* synthetic */ Object e() {
        return a;
    }

    public static void f() {
        com.yy.base.logger.m.l("HomeDataStorage", "onLoginOut clear home cache", new Object[0]);
        com.yy.base.taskexecutor.u.q(new w());
    }

    public static void g() {
        w1.B(new File(i()));
    }

    private static String h() {
        return com.yy.base.utils.filestorage.b.l().h() + File.separator + "home_data.txt";
    }

    private static String i() {
        return com.yy.base.utils.filestorage.b.l().p() + File.separator + "home_data.txt";
    }

    public static boolean j() {
        return b;
    }

    private static /* synthetic */ void k() {
        Object r0 = a;
        monitor-enter(r0);
        com.yy.base.utils.s.e(i());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ void l(b r0) {
        p(r0);
    }

    private static /* synthetic */ void m(GetHomePageV2Res r0) {
        r(r0.encode());
    }

    private static <T, E> void n(@NonNull b<T, E> r0, @Nullable c<T, E> r1) {
        r0.b(r1);
    }

    @WorkerThread
    public static <T, E> void o(final b<T, E> r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (com.yy.base.taskexecutor.u.O() == false) goto L7;
        com.yy.base.taskexecutor.u.s(new v(r3), 0, com.yy.base.taskexecutor.u.a);
        return;
    L7:
        int r0 = Thread.currentThread().getPriority();
        int r1 = com.yy.base.taskexecutor.u.a;
        if (r0 <= r1) goto L10;
        Process.setThreadPriority(r1);
    L10:
        p(r3);
    }

    private static <T, E> void p(b<T, E> r9) {
        String r0 = i();
        if (d1.e("home_data_move") == true) goto L9;
        String r2 = h();
        if (w1.j0(r2) == false) goto L9;
        if (w1.j0(r0) == true) goto L9;
        com.yy.base.logger.m.l("HomeDataStorage", "readDataAsync move file", new Object[0]);
        w1.t(r2, r0);
        w1.B(new File(r2));
    L9:
        d1.u("home_data_move", true);
        String r5 = d1.p("current_game_type", "COCOS");
        byte[] r6 = null;
        if (r5.equals("LUA") == true) goto L13;
        d1.y("current_game_type", "LUA");
        com.yy.base.logger.m.d("HomeDataStorage", "readDataAsync flag : %s", new Object[]{r5});
        com.yy.base.utils.s.e(r0);
    L13:
        if (w1.l0(r0) == false) goto L16;
        r6 = w1.q0(r0);
    L16:
        if (r6 != null) goto L33;
    L29:
        com.yy.base.logger.m.d("HomeDataStorage", "readDataAsync", new Object[]{"read from file byte[] is empty"});     // Catch: Exception -> L27
        c<T, E> r1 = c.a();     // Catch: Exception -> L27
    L25:
        n(r9, r1);     // Catch: Exception -> L27
        return;
    L27:
        e = move-exception;
        com.yy.base.logger.m.c("HomeDataStorage", "readDataAsync", e, new Object[0]);
        n(r9, c.a());
        return;
    L33:
        if (r6.length == 0) goto L29;
        r1 = r9.a(r6);     // Catch: Exception -> L27
        if (r1 != null) goto L23;
    L26:
        com.yy.base.logger.m.d("HomeDataStorage", "readDataAsync", new Object[]{"parse byte[] failed! byte[]: %s", p1.a(r6)});     // Catch: Exception -> L27
        r1 = c.a();     // Catch: Exception -> L27
        goto L25
    L23:
        if (r1.a == null) goto L26;
        b = true;     // Catch: Exception -> L27
        goto L25
    }

    public static void q(final GetHomePageV2Res r3) {
        com.yy.base.logger.m.l("HomeDataStorage", "writeData", new Object[0]);
        if (r3 != null) goto L6;
        return;
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        com.yy.base.taskexecutor.u.q(new x(r3));
        return;
    L8:
        r(r3.encode());
    }

    private static void r(byte[] r3) {
        if (c != null) goto L5;
        c = com.yy.base.taskexecutor.u.h(3000, false);
    L5:
        c.execute(new a(r3));
    }
}
