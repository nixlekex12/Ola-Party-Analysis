package com.yy.appbase.unifyconfig.config.opt.ani;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.opt.OptStrategy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    private static AniOptConfigData a;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.opt.ani.a$a, reason: collision with other inner class name */
    class RunnableC0783a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0783a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.b, this.a);
        }
    }

    public interface b {
        boolean a();

        int b();

        String c();

        String d();

        String getId();

        String getTag();

        int getType();

        String getWindowName();
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.parseConfigInner(r1);
    }

    public static AniOptConfigItem b(String r1) {
        if (p1.E(r1) == true) goto L11;
        AniOptConfigData r0 = a;
        if (r0 == null) goto L13;
        HashMap<String, AniOptConfigItem> r2 = r0.datas;
        if (r2 != null) goto L10;
        return null;
    L10:
        return r2.get(r1);
    L13:
        return null;
    L11:
        return null;
    }

    public static OptStrategy c(String r13, b r14) {
        int r0 = r14.getType();
        AniOptConfigItem r1 = b(r13);
        OptStrategy r2 = null;
        if (r1 == null) goto L49;
        ArrayList<OneAniOptConfigData> r7 = r1.items;
        if (r7 == null) goto L49;
        if (r7.size() <= 0) goto L49;
        AniOptConfigItemMatchData r8 = new AniOptConfigItemMatchData();
        r8.tag = r14.getTag();
        r8.idValue = r14.b();
        String r9 = r14.getWindowName();
        r8.windowName = r9;
        OneAniOptConfigData r10 = r1.isBaseContextMatched(r9, r8.tag, r8.idValue);
        if (r0 != 1) goto L16;
        if (r10 == null) goto L16;
        OptStrategy r11 = r10.start;
        if (r11 != null) goto L14;
    L15:
        r10 = null;
    L30:
        if (r10 == null) goto L49;
        if (p1.G(r10.matchData.idName) == true) goto L34;
    L36:
        boolean r12 = true;
    L38:
        if (p1.G(r10.matchData.listener) == true) goto L40;
    L42:
        if (r12 == false) goto L49;
        if (r0 != 1) goto L45;
        OptStrategy r15 = r10.start;
    L51:
        if (g.e() == false) goto L56;
        if (d1.g("key_force_log_perf_stack", false) == false) goto L56;
        m.l("AniOptConfig_getOptStrategy", "aniKey:%s, from:%d, params  tag:%s, windowName:%s, idName:%s, listener:%s, isNoTerminationAni:%b", new Object[]{r13, Integer.valueOf(r0), r14.getTag(), r14.getWindowName(), r14.getId(), r14.d(), Boolean.valueOf(r14.a())});
    L56:
        if (r15 != null) goto L68;
        if (r1 == null) goto L68;
        if (r0 != 1) goto L60;
        r15 = r1.defaultStartOpt;
    L64:
        if (r15 != null) goto L66;
    L72:
        if (r15 == null) goto L79;
        int r16 = r15.target;
        if (r16 <= 0) goto L80;
        if (r16 != 2) goto L79;
        if (r14.a() == true) goto L79;
    L80:
        if (r2 == null) goto L82;
    L84:
        return r2;
    L82:
        if (g.e() == false) goto L84;
        m.l("AniOptConfig_getOptStrategy", "type return null!", new Object[0]);
    L79:
        r2 = r15;
        goto L80
    L66:
        if (g.e() == false) goto L72;
        m.l("AniOptConfig_getOptStrategy_default", "aniKey:%s, type:%d, target:%d, threshold:%d", new Object[]{r13, Integer.valueOf(r15.type), Integer.valueOf(r15.target), Integer.valueOf(r15.threshold)});
        goto L72
    L60:
        if (r0 != 2) goto L62;
        r15 = r1.defaultActiveOpt;
        goto L64
    L62:
        if (r0 != 3) goto L64;
        r15 = r1.defaultAutoResume;
    L68:
        if (r15 == null) goto L72;
        if (g.e() == false) goto L72;
        m.l("AniOptConfig_getOptStrategy_item", "aniKey:%s, type:%d, target:%d, threshold:%d", new Object[]{r13, Integer.valueOf(r15.type), Integer.valueOf(r15.target), Integer.valueOf(r15.threshold)});
        goto L72
    L45:
        if (r0 != 2) goto L47;
        r15 = r10.active;
        goto L51
    L47:
        if (r0 != 3) goto L49;
        r15 = r10.autoResume;
        goto L51
    L40:
        if (r10.matchData.matchListener(r14.d()) == true) goto L42;
        r12 = false;
        goto L42
    L34:
        if (r10.matchData.matchId(r14.getId()) == true) goto L36;
        r12 = false;
        goto L38
    L14:
        if (r11.type < 0) goto L15;
    L16:
        if (r0 != 2) goto L23;
        if (r10 == null) goto L23;
        OptStrategy r17 = r10.active;
        if (r17 == null) goto L15;
        if (r17.type < 0) goto L15;
    L23:
        if (r0 != 3) goto L30;
        if (r10 == null) goto L30;
        OptStrategy r18 = r10.autoResume;
        if (r18 == null) goto L15;
        if (r18.type >= 0) goto L30;
    L49:
        r15 = null;
        goto L51
    }

    private void parseConfigInner(String r5) {
        a = (AniOptConfigData) com.yy.base.utils.json.a.j(r5, AniOptConfigData.class);     // Catch: Exception -> L8
        if (g.e() == false) goto L6;
        m.l("AniOptConfig", "parse config: %s", new Object[]{r5});     // Catch: Exception -> L8
    L15:
        return;
    L6:
        m.l("AniOptConfig", "parse config: %d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L8
    L8:
        e = move-exception;
        if (g.e() == true) goto L14;
        m.c("AniOptConfig", "parse config error: %s", e, new Object[0]);
        return;
    L14:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.ANI_OPT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (p1.E(r4) == false) goto L7;
        m.d("AniOptConfig", "config is empty!", new Object[0]);
        return;
    L7:
        if (u.O() == false) goto L9;
        u.r(new RunnableC0783a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }
}
