package com.yy.hiyo.module.performancemonitor.perfcollect.yytask;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.h;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.HiidoGroupReporter;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static long a;
    private static long b;
    private static ArrayList<com.yy.base.taskexecutor.b> c;

    class a implements u.g {
        a() {
        }

        @Override // com.yy.base.taskexecutor.u.g
        public h a(String r2) {
            return new com.yy.hiyo.module.performancemonitor.perfcollect.yytask.a(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.yytask.b$b, reason: collision with other inner class name */
    class C2147b implements u.h {
        C2147b() {
        }

        @Override // com.yy.base.taskexecutor.u.h
        public void a(Throwable r5, com.yy.base.taskexecutor.b r6) {
            monitor-enter(b.class);
        L28:
            th = move-exception;
            throw th;
        L5:
            if (b.a() == null) goto L7;
            b.a().remove(r6);     // Catch: Throwable -> L28
        L7:
            monitor-exit(b.class);     // Catch: Throwable -> L28
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.f("ifield", 1);
            r0.h("sfield", String.valueOf(com.yy.appbase.account.b.n()));
            if (r5 == null) goto L11;
            String r7 = r5.toString();
        L13:
            if (p1.G(r7) == true) goto L15;
        L17:
            r0.h("sfieldtwo", r7);
            if (r6.d() == null) goto L20;
            String r8 = r6.d().toString();
        L22:
            if (p1.G(r8) == true) goto L24;
        L26:
            r0.h("sfieldthree", r8);
            r0.h("perftype", "yytaskmonitor_exc");
            i.M(r0);
            return;
        L24:
            if (r8.length() <= 300) goto L26;
            r8 = r8.substring(0, 300);
            goto L26
        L20:
            r8 = "";
            goto L22
        L15:
            if (r7.length() <= 300) goto L17;
            r7 = r7.substring(0, 300);
            goto L17
        L11:
            r7 = "";
            goto L13
        }

        @Override // com.yy.base.taskexecutor.u.h
        public void b(@Nullable Runnable r4, int r5, int r6) {
            if (g.e() == true) goto L5;
            m.d("YYTaskExecutor.ITaskMonitor", "task:" + b.g(r4) + ", maybe happen EndlessLoop, excute num:" + r5 + ",type" + r6, new Object[0]);
            return;
        L5:
            if (r6 == 1) goto L16;
            if (r6 == 2) goto L14;
            if (r6 == 3) goto L12;
            return;
        L12:
            throw new RuntimeException("queuetask:" + b.g(r4) + ", last task execute too long , consume time:" + r5 + "!");
        L14:
            throw new RuntimeException("task:" + b.g(r4) + ", maybe happen EndlessLoop, excute num:" + r5 + ",in five second!");
        L16:
            throw new RuntimeException("task:" + b.g(r4) + ", maybe happen EndlessLoop, excute num:" + r5 + ",in one minute!");
        }

        @Override // com.yy.base.taskexecutor.u.h
        public void c(com.yy.base.taskexecutor.b r4) {
            b.c(r4.c(), r4, true);
        }

        @Override // com.yy.base.taskexecutor.u.h
        public void d(com.yy.base.taskexecutor.b r14, @Nullable ThreadPoolExecutor r15) {
            if (r14 != null) goto L4;
            return;
        L4:
            b.d(r14.b(), r14.d(), false);
            long r0 = -1;
            monitor-enter(b.class);
            long r5 = 5000;
            int r7 = 1;
            if (b.a() == null) goto L19;
            b.a().remove(r14);     // Catch: Throwable -> L62
            if (g.e() == false) goto L19;
            if ((SystemClock.uptimeMillis() - b.h()) <= 5000) goto L19;
            if (r15 != null) goto L67;
        L18:
            b.i(SystemClock.uptimeMillis());     // Catch: Throwable -> L62
            m.w("YYTaskExecutor_Monitor", "running task size:%d, queue task size:%d", new Object[]{Integer.valueOf(b.a().size()), Long.valueOf(r0)});     // Catch: Throwable -> L62
            goto L19
        L67:
            r0 = r15.getQueue().size();     // Catch: Throwable -> L16
            goto L18
        L16:
            th = move-exception;
            m.e("YYTaskExecutor_Monitor", th);     // Catch: Throwable -> L62
        L19:
            monitor-exit(b.class);     // Catch: Throwable -> L62
            if (r14.d() != null) goto L23;
            return;
        L23:
            if (r14.c() > 0) goto L25;
            return;
        L25:
            if (r14.b() <= 0) goto L74;
            long r9 = SystemClock.uptimeMillis() - r14.b();
            if (g.e() == true) goto L32;
            r5 = d1.l("yytaskexetimeout", JosStatusCodes.RTN_CODE_COMMON_ERROR);
        L32:
            if (r9 <= r5) goto L73;
            if (r15 != null) goto L65;
        L38:
            m.w("YYTaskExecutor_Monitor", "Task %s had token too Long Time %d ", new Object[]{r14.d(), Long.valueOf(r9)});
            if (com.yy.base.g.f == false) goto L41;
            return;
        L41:
            StatisContent r2 = new StatisContent();
            r2.h("act", "hagoperf");
            r2.g("ifield", r9);
            r2.g("ifieldtwo", r0);
            if (com.yy.base.g.t == false) goto L48;
            if (l.t0 == false) goto L46;
            r7 = 2;
        L46:
            r2.f("ifieldthree", r7);
        L52:
            r2.g("ifieldfour", l.s());
            r2.g("ifieldfive", (r9 + r14.b()) - r14.c());
            r2.h("sfield", String.valueOf(com.yy.appbase.account.b.n()));
            r2.h("sfieldtwo", b.g(r14.d()));
            String r1 = com.yy.base.g.u;
            if (r1 != null) goto L56;
            r1 = "";
        L56:
            r2.h("sfieldthree", r1);
            r2.h("sfieldfour", b.j());
            if (g.e() == false) goto L60;
            if (r15 == null) goto L60;
            r2.h("sfieldfive", String.valueOf(r15.getActiveCount()));
        L60:
            r2.h("perftype", "yytaskmonitor_exe");
            i.M(r2);
            return;
        L48:
            if (l.t0 == false) goto L50;
            int r3 = 4;
        L51:
            r2.f("ifieldthree", r3);
            goto L52
        L50:
            r3 = 3;
            goto L51
        L65:
            r0 = r15.getQueue().size();     // Catch: Throwable -> L36
        L36:
            th = move-exception;
            m.e("YYTaskExecutor_Monitor", th);
            goto L38
        L73:
            return;
        L74:
            return;
        L62:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.base.taskexecutor.u.h
        public void e(com.yy.base.taskexecutor.b r14, @Nullable ThreadPoolExecutor r15) {
            b.c(r14.c(), r14.d(), false);
            monitor-enter(b.class);
        L51:
            th = move-exception;
            throw th;
        L5:
            if (b.a() != null) goto L7;
            b.b(new ArrayList(60));     // Catch: Throwable -> L51
        L7:
            r14.o(Thread.currentThread().getName());     // Catch: Throwable -> L51
            b.a().add(r14);     // Catch: Throwable -> L51
            monitor-exit(b.class);     // Catch: Throwable -> L51
            if (g.e() == false) goto L12;
            long r0 = 3000;
        L14:
            if (r14.d() != null) goto L16;
            return;
        L16:
            if ((r14.b() - b.e()) < r0) goto L61;
            b.f(r14.b());
            if (r14.c() <= 0) goto L59;
            long r4 = r14.b() - r14.c();
            if (r4 <= r0) goto L60;
            long r1 = -1;
            if (r15 != null) goto L54;
        L28:
            int r7 = 3;
            int r9 = 1;
            m.w("YYTaskExecutor_Monitor", "Task %s waiting too Long Time %d QueueSize: %d", new Object[]{r14.d(), Long.valueOf(r14.b() - r14.c()), Long.valueOf(r1)});
            if (com.yy.base.g.f == false) goto L31;
            return;
        L31:
            StatisContent r2 = new StatisContent();
            r2.h("act", "hagoperf");
            r2.g("ifield", r4);
            r2.g("ifieldtwo", r1);
            if (com.yy.base.g.t == false) goto L38;
            if (l.t0 == false) goto L36;
            r9 = 2;
        L36:
            r2.f("ifieldthree", r9);
        L41:
            r2.g("ifieldfour", l.s());
            r2.h("sfield", String.valueOf(com.yy.appbase.account.b.n()));
            r2.h("sfieldtwo", b.g(r14.d()));
            String r3 = com.yy.base.g.u;
            if (r3 != null) goto L45;
            r3 = "";
        L45:
            r2.h("sfieldthree", r3);
            if (g.e() == false) goto L49;
            if (r15 == null) goto L49;
            r2.h("sfieldfour", String.valueOf(r15.getActiveCount()));
        L49:
            r2.h("perftype", "yytaskmonitor_wait");
            i.M(r2);
            return;
        L38:
            if (l.t0 == false) goto L40;
            r7 = 4;
        L40:
            r2.f("ifieldthree", r7);
            goto L41
        L54:
            r1 = r15.getQueue().size();     // Catch: Throwable -> L26
        L26:
            th = move-exception;
            m.e("YYTaskExecutor_Monitor", th);
            goto L28
        L60:
            return;
        L59:
            return;
        L61:
            return;
        L12:
            r0 = d1.l("yytaskwaittimeout", AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
            goto L14
        }

        @Override // com.yy.base.taskexecutor.u.h
        public void f() {
            b.k();
        }

        @Override // com.yy.base.taskexecutor.u.h
        public void g(com.yy.base.taskexecutor.b r4) {
            b.d(r4.c(), r4, true);
        }
    }

    class c extends Thread {
        final /* synthetic */ String a;
        final /* synthetic */ StringBuilder b;

        c(String r1, StringBuilder r2) {
            this.a = r1;
            this.b = r2;
            super("\u200bcom.yy.hiyo.module.performancemonitor.perfcollect.yytask.TaskExecutorMonitor$3");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            kotlin.io.g.d(w1.z(this.a, true), this.b.toString(), kotlin.text.b.b);
        }
    }

    static {
    }

    public b() {
    }

    static /* synthetic */ ArrayList a() {
        return c;
    }

    static /* synthetic */ ArrayList b(ArrayList r0) {
        c = r0;
        return r0;
    }

    static /* synthetic */ void c(long r0, Runnable r2, boolean r3) {
        r(r0, r2, r3);
    }

    static /* synthetic */ void d(long r0, Runnable r2, boolean r3) {
        q(r0, r2, r3);
    }

    static /* synthetic */ long e() {
        return a;
    }

    static /* synthetic */ long f(long r0) {
        a = r0;
        return r0;
    }

    static /* synthetic */ String g(Runnable r0) {
        return o(r0);
    }

    static /* synthetic */ long h() {
        return b;
    }

    static /* synthetic */ long i(long r0) {
        b = r0;
        return r0;
    }

    static /* synthetic */ String j() {
        return n();
    }

    static /* synthetic */ void k() {
        l();
    }

    private static void l() {
        int r2 = 0;
        m.l("TaskExecutorMonitor", "dumpRunningTaskInfo", new Object[0]);
        monitor-enter(b.class);
        ArrayList<com.yy.base.taskexecutor.b> r1 = c;     // Catch: Throwable -> L27
        if (r1 != null) goto L7;
    L25:
        monitor-exit(b.class);     // Catch: Throwable -> L27
        return;
    L7:
        if (r1.isEmpty() == true) goto L25;
        StringBuilder r3 = new StringBuilder("RunningTasks size:" + c.size() + " info:");     // Catch: Throwable -> L27
        int r4 = 0;
    L10:
        if (r2 >= c.size()) goto L24;
        com.yy.base.taskexecutor.b r5 = c.get(r2);     // Catch: Throwable -> L27
        if (r5 == null) goto L23;
        r3.append("\n");     // Catch: Throwable -> L27
        r3.append(r5.d().toString());     // Catch: Throwable -> L27
        if (r5.d() == null) goto L20;
        String r6 = r5.e();     // Catch: Throwable -> L27
        if (r6 == null) goto L19;
        r3.append(", thread:");     // Catch: Throwable -> L27
        r3.append(r6);     // Catch: Throwable -> L27
    L19:
        r3.append(", submitDuration:");     // Catch: Throwable -> L27
        r3.append(SystemClock.uptimeMillis() - r5.c());     // Catch: Throwable -> L27
        r3.append(", executeDuration:");     // Catch: Throwable -> L27
        r3.append(SystemClock.uptimeMillis() - r5.b());     // Catch: Throwable -> L27
    L20:
        r4 = r4 + 1;     // Catch: Throwable -> L27
        if (r4 == 100) goto L24;
    L23:
        r2 = r2 + 1;     // Catch: Throwable -> L27
    L24:
        String r7 = m();     // Catch: Throwable -> L27
        f.h(new c(r7, r3), "\u200bcom.yy.hiyo.module.performancemonitor.perfcollect.yytask.TaskExecutorMonitor").start();     // Catch: Throwable -> L27
        ToastUtils.q(com.yy.base.g.b, "出现任务堆积，请联系开发排查，日志已存储至" + r7, 1);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    private static String m() {
        String r2 = "task_info_" + com.yy.base.utils.m.b(System.currentTimeMillis(), "yyyy-MM-dd_HH-mm-ss") + ".txt";
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L5
        r3.append(com.yy.base.utils.filestorage.b.l().i("logs").getAbsolutePath());     // Catch: Exception -> L5
        String r4 = File.separator;     // Catch: Exception -> L5
        r3.append(r4);     // Catch: Exception -> L5
        r3.append("thread");     // Catch: Exception -> L5
        r3.append(r4);     // Catch: Exception -> L5
        r3.append(r2);     // Catch: Exception -> L5
        return r3.toString();
    L5:
        StringBuilder r5 = new StringBuilder();
        r5.append(com.yy.base.utils.filestorage.b.l().a("logs").getAbsolutePath());
        String r1 = File.separator;
        r5.append(r1);
        r5.append("thread");
        r5.append(r1);
        r5.append(r2);
        return r5.toString();
    }

    private static String n() {
        monitor-enter(b.class);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (c == null) goto L17;
        StringBuilder r1 = new StringBuilder("RunningTasks size:" + c.size() + " info:");     // Catch: Throwable -> L20
        Iterator<com.yy.base.taskexecutor.b> r2 = c.iterator();     // Catch: Throwable -> L20
        int r3 = 0;
    L8:
        if (r2.hasNext() == false) goto L14;
        com.yy.base.taskexecutor.b r4 = r2.next();     // Catch: Throwable -> L20
        if (r4.d() == null) goto L8;
        r3 = r3 + 1;     // Catch: Throwable -> L20
        r1.append(r4.d().toString());     // Catch: Throwable -> L20
        r1.append("\n");     // Catch: Throwable -> L20
        if (r3 != 80) goto L8;
    L14:
        String r5 = r1.toString();     // Catch: Throwable -> L20
        monitor-exit(b.class);     // Catch: Throwable -> L20
        return r5;
    L17:
        monitor-exit(b.class);     // Catch: Throwable -> L20
        return "";
    }

    private static String o(@Nullable Runnable r2) {
        if (r2 != null) goto L5;
        return "";
    L5:
        String r3 = r2.toString();
        if (r3 != null) goto L8;
        return "";
    L8:
        return r3.split("@", 2)[0];
    }

    public static void p() {
        if (g.e() == false) goto L5;
    L6:
        u.a0(new a());
    L8:
        if (g.e() == false) goto L10;
    L23:
        u.b0(new C2147b());
        return;
    L10:
        if (d1.g("yytaskcrashreport2", false) == true) goto L12;
    L13:
        u.b0(null);
        monitor-enter(b.class);
        ArrayList<com.yy.base.taskexecutor.b> r1 = c;     // Catch: Throwable -> L20
        if (r1 == null) goto L18;
        r1.clear();     // Catch: Throwable -> L20
    L18:
        monitor-exit(b.class);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    L12:
        if (c1.d() == true) goto L23;
    L5:
        if (com.yy.appbase.unifyconfig.config.opt.task.a.e() == false) goto L8;
        goto L6
    }

    private static void q(long r3, Runnable r5, boolean r6) {
        if (g.e() == true) goto L5;
        return;
    L5:
        String r7 = o(r5);
        if (r7.contains("GSLBDnsExecuto") == false) goto L8;
        return;
    L8:
        if (r7.contains("HeartBeatTask") == false) goto L10;
        return;
    L10:
        if (r7.contains("ProtoPreventDuplicateSender") == false) goto L12;
        return;
    L12:
        if (r7.contains("HttpRequestPreventDuplicateUtil") == false) goto L14;
        return;
    L14:
        if (r7.contains("HiidoExecutor$HiidoRunnable") == false) goto L16;
        return;
    L16:
        if (r7.contains("hiidostatis") == false) goto L18;
        return;
    L18:
        if (r7.contains("ProtoInnerImp$") == true) goto L28;
        com.yy.base.logger.perf.a.a("Task_" + r7 + " consume:" + (SystemClock.uptimeMillis() - r3) + " inMain:" + (r6 ? 1 : 0), new Object[0]);
        return;
    }

    private static void r(long r2, Runnable r4, boolean r5) {
        if (g.e() == true) goto L5;
        return;
    L5:
        String r3 = r4.getClass().getName();
        String r6 = com.yy.hiidostatis.defs.controller.m.class.getName();
        String r7 = com.yy.hiidostatis.message.hiidoapi.a.class.getName();
        String r0 = HiidoGroupReporter.class.getName();
        if (r3.contains(r6) == false) goto L8;
        return;
    L8:
        if (r3.contains(r7) == false) goto L10;
        return;
    L10:
        if (r3.contains(r0) == true) goto L64;
        String r8 = o(r4);
        if (r8.contains("GSLBDnsExecuto") == false) goto L15;
        return;
    L15:
        if (r8.contains("HeartBeatTask") == false) goto L17;
        return;
    L17:
        if (r8.contains("ProtoPreventDuplicateSender") == false) goto L19;
        return;
    L19:
        if (r8.contains("HttpRequestPreventDuplicateUtil") == false) goto L21;
        return;
    L21:
        if (r8.contains("hiidostatis") == false) goto L23;
        return;
    L23:
        if (r8.contains("ProtoInnerImp$") == false) goto L25;
        return;
    L25:
        if (r8.contains("com.bumptech.glide.load.engine.DecodeJob") == false) goto L27;
        return;
    L27:
        if (r8.contains("com.yy.appbase.data.MyBox") == false) goto L29;
        return;
    L29:
        if (r8.contains("HiidoRunnable") == false) goto L31;
        return;
    L31:
        if (r8.contains("HiidoInnerTask") == false) goto L33;
        return;
    L33:
        if (r8.contains("com.yy.yylite.commonbase.hiido") == false) goto L35;
        return;
    L35:
        if (r8.contains("com.yy.hiyo.proto.") == false) goto L37;
        return;
    L37:
        if (r8.contains("gamemsgproxy") == false) goto L39;
        return;
    L39:
        if (r8.contains(r6) == false) goto L41;
        return;
    L41:
        if (r8.contains(r7) == false) goto L43;
        return;
    L43:
        if (r8.contains(r0) == true) goto L65;
        com.yy.base.monitor.c.a.c(6, 0, r8, null).f();
        return;
    L65:
        return;
    }
}
