package com.yy.appbase.unifyconfig.config.opt.general.monitor;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    private static GeneralMonitorConfigData a = null;
    private static int b = -1;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.opt.general.monitor.a$a, reason: collision with other inner class name */
    class RunnableC0786a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0786a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.b, this.a);
        }
    }

    static {
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.parseConfigInner(r1);
    }

    private void parseConfigInner(String r7) {
        a = (GeneralMonitorConfigData) com.yy.base.utils.json.a.j(r7, GeneralMonitorConfigData.class);     // Catch: Exception -> L29
        if (g.e() == false) goto L6;
        m.l("GeneralMonitorConfig", "parse config: %s", new Object[]{r7});     // Catch: Exception -> L29
    L7:
        GeneralMonitorConfigData r8 = a;     // Catch: Exception -> L29
        if (r8 == null) goto L26;
        GeneralMonitorBaseSwitchData r9 = r8.totalSwitch;     // Catch: Exception -> L29
        if (r9 == null) goto L26;
        if (r9.isSwitchOn() == false) goto L15;
        int r4 = 1;
    L16:
        b = r4;     // Catch: Exception -> L29
        if (r4 != 1) goto L19;
        boolean r5 = true;
    L20:
        d1.u("general_monitor_total_switch", r5);     // Catch: Exception -> L29
        Object[] r6 = new Object[3];     // Catch: Exception -> L29
        if (b != 1) goto L23;
        boolean r10 = true;
    L24:
        r6[0] = Boolean.valueOf(r10);     // Catch: Exception -> L29
        r6[1] = r9.version;     // Catch: Exception -> L29
        r6[2] = Integer.valueOf(r9.percent);     // Catch: Exception -> L29
        m.l("GeneralMonitorConfig", "switchOn:%b, version:%s, percent:%d", r6);     // Catch: Exception -> L29
        return;
    L23:
        r10 = false;
        goto L24
    L19:
        r5 = false;
        goto L20
    L15:
        r4 = 0;
    L26:
        if (d1.e("general_monitor_total_switch") == false) goto L38;
        d1.u("general_monitor_total_switch", false);     // Catch: Exception -> L29
        b = 0;     // Catch: Exception -> L29
        return;
    L38:
        return;
    L6:
        m.l("GeneralMonitorConfig", "parse config: %d", new Object[]{Integer.valueOf(r7.length())});     // Catch: Exception -> L29
    L29:
        e = move-exception;
        b = 0;
        if (g.e() == true) goto L35;
        m.c("GeneralMonitorConfig", "parse config error: %s", e, new Object[0]);
        return;
    L35:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GENERAL_MONITOR_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (p1.E(r4) == false) goto L7;
        b = 0;
        m.d("GeneralMonitorConfig", "config is empty!", new Object[0]);
        return;
    L7:
        if (u.O() == false) goto L9;
        u.r(new RunnableC0786a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        b = 0;
        return super.parseDefault();
    }
}
