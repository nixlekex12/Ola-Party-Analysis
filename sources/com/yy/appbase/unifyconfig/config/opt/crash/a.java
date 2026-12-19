package com.yy.appbase.unifyconfig.config.opt.crash;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.c;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    private static MemRecycleConfigData a;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.opt.crash.a$a, reason: collision with other inner class name */
    class RunnableC0784a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0784a(a r1, String r2) {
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
        MemRecycleConfigData r0 = a;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.anrBackgroundCheckTime;
    }

    public static boolean c() {
        MemRecycleConfigData r0 = a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.appsFlyerSensorTaskOpt != 1) goto L7;
        return true;
    }

    public static boolean d() {
        MemRecycleConfigData r0 = a;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.backgroundImUnreadOpt == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean e() {
        MemRecycleConfigData r0 = a;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.backgroundMarkWindowHide == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean f() {
        MemRecycleConfigData r0 = a;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.backgroundPauseAni == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean g() {
        if (d1.q() == true) goto L5;
        return true;
    L5:
        return d1.g("boxUseAggregateWrite", true);
    }

    public static boolean h() {
        MemRecycleConfigData r0 = a;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.mainTabVisibilityOpt == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean i() {
        MemRecycleConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.screenSizeUseCache != 1) goto L13;
        return true;
    L13:
        return false;
    L9:
        if (d1.q() == true) goto L11;
        return false;
    L11:
        return d1.g("screenSizeUseCache", true);
    }

    public static boolean j() {
        MemRecycleConfigData r0 = a;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.viewOnVisibilityChangedOpt == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean k(String r1) {
        MemRecycleConfigData r0 = a;
        if (r0 == null) goto L8;
        List<String> r2 = r0.windowNotRecycle;
        if (r2 != null) goto L7;
        return false;
    L7:
        return r2.contains(r1);
    L8:
        return false;
    }

    private void parseConfigInner(String r6) {
        a = (MemRecycleConfigData) com.yy.base.utils.json.a.j(r6, MemRecycleConfigData.class);     // Catch: Exception -> L36
        if (g.e() == false) goto L6;
        m.l("MemRecycleConfig", "parse config: %s", new Object[]{r6});     // Catch: Exception -> L36
    L7:
        MemRecycleConfigData r7 = a;     // Catch: Exception -> L36
        if (r7 == null) goto L44;
        Object[] r4 = new Object[1];     // Catch: Exception -> L36
        Object r8 = r7.windowNotRecycle;     // Catch: Exception -> L36
        if (r8 != null) goto L13;
        r8 = "";
    L13:
        r4[0] = r8;     // Catch: Exception -> L36
        m.l("MemRecycleConfig", "windowNotRecycle:%s", r4);     // Catch: Exception -> L36
        if (a.removeViewLog != 1) goto L16;
        boolean r9 = true;
    L17:
        com.yy.base.g.f(r9);     // Catch: Exception -> L36
        if (a.removeViewCrashCatch != 1) goto L20;
        boolean r10 = true;
    L21:
        c.setRemoveViewCrashCatch(r10);     // Catch: Exception -> L36
        int r11 = a.boxUseAggregateWrite;     // Catch: Exception -> L36
        if (r11 == (-1)) goto L30;
        if (r11 != 1) goto L26;
        boolean r12 = true;
    L27:
        d1.u("boxUseAggregateWrite", r12);     // Catch: Exception -> L36
        goto L30
    L26:
        r12 = false;
    L30:
        if (a.screenSizeUseCache == 1) goto L33;
        d1.u("screenSizeUseCache", false);     // Catch: Exception -> L36
        return;
    L33:
        if (d1.g("screenSizeUseCache", true) == true) goto L46;
        d1.u("screenSizeUseCache", true);     // Catch: Exception -> L36
        return;
    L46:
        return;
    L20:
        r10 = false;
        goto L21
    L16:
        r9 = false;
        goto L17
    L44:
        return;
    L6:
        m.l("MemRecycleConfig", "parse config: %d", new Object[]{Integer.valueOf(r6.length())});     // Catch: Exception -> L36
    L36:
        e = move-exception;
        if (g.e() == true) goto L42;
        m.c("MemRecycleConfig", "parse config error: %s", e, new Object[0]);
        return;
    L42:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.MEM_RECYCLE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (p1.E(r4) == false) goto L7;
        m.d("MemRecycleConfig", "config is empty!", new Object[0]);
        return;
    L7:
        if (u.O() == false) goto L9;
        u.r(new RunnableC0784a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }
}
