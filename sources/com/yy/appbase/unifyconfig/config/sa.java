package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class sa extends com.yy.appbase.unifyconfig.config.a {
    private static SceneOptConfigData a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ sa b;

        a(sa r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            sa.a(this.b, this.a);
        }
    }

    public sa() {
    }

    static /* synthetic */ void a(sa r0, String r1) {
        r0.parseConfigInner(r1);
    }

    @Nullable
    public static SceneOptConfigData b() {
        return a;
    }

    public static SceneOptConfigItem c(String r7) {
        SceneOptConfigData r0 = a;
        if (r0 != null) goto L5;
    L70:
        return null;
    L5:
        if (com.yy.base.utils.p1.E(r7) == true) goto L70;
        if (r0.swtichOn == true) goto L10;
        return null;
    L10:
        List<String> r2 = r0.channels;
        if (r2 != null) goto L13;
    L44:
        List<SceneOptConfigItem> r3 = r0.items;
        if (r3 == null) goto L59;
        if (r3.size() <= 0) goto L59;
        Iterator<SceneOptConfigItem> r1 = r0.items.iterator();
    L50:
        if (r1.hasNext() == false) goto L59;
        SceneOptConfigItem r4 = r1.next();
        if (r4 == null) goto L50;
        if (com.yy.base.utils.p1.k(r4.sceneName, r7) == false) goto L50;
        if (SceneOptConfigItem.isSwitchOnByPhoneType(r4.phoneType) == false) goto L50;
        return r4;
    L59:
        if (com.yy.base.g.A == false) goto L70;
        if (com.yy.base.utils.d1.g("force_scene_opt_on_mem_warn", true) == false) goto L70;
        if (com.yy.base.g.e >= 3) goto L70;
        SceneOptConfigItem r5 = new SceneOptConfigItem();
        r5.sceneName = r7;
        r5.phoneType = 2;
        r5.discardSwitch = false;
        r5.needDelay = false;
        if (com.yy.base.g.c() == false) goto L67;
        long r6 = 500;
    L68:
        r5.frequencyInterval = r6;
        return r5;
    L67:
        r6 = 200;
        goto L68
    L13:
        if (r2.size() <= 0) goto L44;
        List<SceneOptConfigItem> r8 = r0.itemsByChannel;
        if (r8 == null) goto L44;
        if (r8.size() <= 0) goto L44;
        com.yy.base.env.l.c r9 = com.yy.base.env.l.o();
        if (r9 != null) goto L21;
    L23:
        String r10 = com.yy.base.env.l.l();
    L25:
        if (com.yy.base.utils.p1.G(r10) == false) goto L32;
        Iterator<String> r11 = r0.channels.iterator();
    L28:
        if (r11.hasNext() == false) goto L32;
        if (com.yy.base.utils.p1.k(r11.next(), r10) == false) goto L28;
        boolean r12 = true;
    L33:
        if (r12 == false) goto L44;
        Iterator<SceneOptConfigItem> r13 = r0.itemsByChannel.iterator();
    L36:
        if (r13.hasNext() == false) goto L44;
        SceneOptConfigItem r14 = r13.next();
        if (r14 == null) goto L36;
        if (com.yy.base.utils.p1.k(r14.sceneName, r7) == false) goto L36;
        if (SceneOptConfigItem.isSwitchOnByPhoneType(r14.phoneType) == false) goto L36;
        return r14;
    L32:
        r12 = false;
        goto L33
    L21:
        if (com.yy.base.utils.p1.G(r9.u()) == false) goto L23;
        r10 = r9.u();
        goto L25
    }

    public static boolean d() {
        SceneOptConfigData r0 = a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.statSwitchOn;
    }

    public static boolean e() {
        SceneOptConfigData r0 = a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.swtichOn;
    }

    private void parseConfigInner(String r5) {
        a = (SceneOptConfigData) com.yy.base.utils.json.a.j(r5, SceneOptConfigData.class);     // Catch: Exception -> L8
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("ScenePerformanceOpt_Config", "parse config: %s", new Object[]{r5});     // Catch: Exception -> L8
    L14:
        return;
    L6:
        com.yy.base.logger.m.l("ScenePerformanceOpt_Config", "parse config: %d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("ScenePerformanceOpt_Config", "parse config error: %s", e, new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L13;
        return;
    L13:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.SCENE_PERFORMANCE_OPT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (com.yy.base.utils.p1.E(r4) == false) goto L7;
        com.yy.base.logger.m.d("ScenePerformanceOpt_Config", "config is empty!", new Object[0]);
        return;
    L7:
        if (com.yy.base.taskexecutor.u.O() == false) goto L9;
        com.yy.base.taskexecutor.u.r(new a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }
}
