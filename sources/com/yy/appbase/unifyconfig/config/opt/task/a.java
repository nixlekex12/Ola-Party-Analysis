package com.yy.appbase.unifyconfig.config.opt.task;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    private static TaskOptConfigData a;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.opt.task.a$a, reason: collision with other inner class name */
    class RunnableC0789a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0789a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.b, this.a);
        }
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.parseConfigInner(r1);
    }

    public static int b() {
        c();
        return a.sharedPrefWriteTime;
    }

    private static void c() {
        if (a != null) goto L8;
        a = new TaskOptConfigData();
        if (d1.q() == false) goto L9;
        TaskOptConfigData r0 = a;
        r0.fileSwtich = d1.g("TaskOptConfigFile", true);
        TaskOptConfigData r1 = a;
        r1.idleExecuteSwitch = d1.g("TaskOptConfigIdleExe", true);
        TaskOptConfigData r2 = a;
        r2.sharedPrefSwitch = d1.g("TaskOptConfigSharef", true);
        TaskOptConfigData r3 = a;
        r3.sharedPrefWriteTime = d1.l("TaskOptConfigSharefTime", 1000);
        return;
    L9:
        return;
    }

    public static boolean d() {
        c();
        return a.fileSwtich;
    }

    public static boolean e() {
        c();
        return a.idleExecuteSwitch;
    }

    public static boolean f() {
        c();
        return a.sharedPrefSwitch;
    }

    private void parseConfigInner(String r5) {
        TaskOptConfigData r2 = (TaskOptConfigData) com.yy.base.utils.json.a.j(r5, TaskOptConfigData.class);     // Catch: Exception -> L8
        a = r2;     // Catch: Exception -> L8
        d1.u("TaskOptConfigFile", r2.fileSwtich);     // Catch: Exception -> L8
        d1.u("TaskOptConfigIdleExe", a.idleExecuteSwitch);     // Catch: Exception -> L8
        d1.g("TaskOptConfigSharef", a.sharedPrefSwitch);     // Catch: Exception -> L8
        d1.w("TaskOptConfigSharefTime", a.sharedPrefWriteTime);     // Catch: Exception -> L8
        if (g.e() == false) goto L6;
        m.l("TaskOptConfig", "parse config: %s", new Object[]{r5});     // Catch: Exception -> L8
    L14:
        return;
    L6:
        m.l("TaskOptConfig", "parse config: %d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.c("TaskOptConfig", "parse config error: %s", e, new Object[0]);
        if (g.e() == true) goto L13;
        return;
    L13:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.TASK_OPT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (p1.E(r4) == false) goto L7;
        m.d("TaskOptConfig", "config is empty!", new Object[0]);
        return;
    L7:
        if (u.O() == false) goto L9;
        u.r(new RunnableC0789a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }
}
