package com.yy.hiyo.game.framework.report;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.c1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.config.GameCommonConfig;
import com.yy.hiyo.game.base.config.GameCommonConfigData;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.yylite.commonbase.hiido.i;
import com.yy.yylite.crash.CrashSdkHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public class h {
    public static /* synthetic */ void a(String r0, String r1, String r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ Unit b(String r0, String r1, String r2, Map r3, List r4) {
        return e(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit c(String r0, String r1, HashMap r2, List r3) {
        return g(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(String r0, String r1, String r2) {
        h(r0, r1, r2);
    }

    private static /* synthetic */ Unit e(String r6, String r7, String r8, Map r9, List r10) {
        CrashSdkHelper.INSTANCE.reportGameExceptionLog(r6, r7, r8, r9, r10);
        return Unit.a;
    }

    private static /* synthetic */ void f(String r4, final String r5, final String r6) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_COMMON_CONFIG);
        final String r2 = "";
        if ((r0 instanceof GameCommonConfig) == false) goto L10;
        GameCommonConfigData r1 = ((GameCommonConfig) r0).mGameCommonConfigData;
        if (r1 == null) goto L10;
        if (r.g(r1.getCrashAppIds()) == true) goto L10;
        r2 = r1.getCrashAppIds().get(r4);
    L10:
        if (p1.E(r2) == false) goto L12;
        return;
    L12:
        String r3 = GameVersion.a.H(r4);
        final HashMap r7 = new HashMap(3);
        r7.put("gid", r4);
        r7.put("gameVer", r3);
        com.yy.yylite.crash.h.f(new g(r5, r6, r2, r7));
    }

    private static /* synthetic */ Unit g(String r6, String r7, HashMap r8, List r9) {
        CrashSdkHelper.INSTANCE.reportGameExceptionLog(r6, r7, "yym-hago-unity-3dspace", r8, r9);
        return Unit.a;
    }

    private static /* synthetic */ void h(String r4, final String r5, final String r6) {
        GameVersion r0 = GameVersion.a;
        String r1 = r0.H(r4);
        final LinkedHashMap r2 = new LinkedHashMap(4);
        r2.put("gid", r4);
        r2.put("com_unity_3d_1", r0.H("com_unity_3d_1"));
        r2.put("unity_engine_ver", r0.H("com_unity_engine"));
        r2.put("gameVer", r1);
        com.yy.yylite.crash.h.f(new f(r5, r6, r2));
    }

    public static void i(int r1, String r2, String r3, String r4, String r5, String r6) {
        StatisContent r7 = new StatisContent();
        if (p1.G(r6) == false) goto L5;
        r7.h("sfield", r6);
    L5:
        r7.f("ifield", r1);
        if (p1.G(r3) == false) goto L9;
        r7.h("sfieldtwo", r3);
    L9:
        if (p1.G(r4) == false) goto L12;
        r7.h("sfieldthree", r4);
    L12:
        if (p1.G(r5) == false) goto L14;
        r7.h("sfieldfour", r5);
    L14:
        r7.h("act", "hagoperf");
        r7.h("perftype", "cocos_exception");
        i.M(r7);
        j(r3, r4, r6);
    }

    private static void j(final String r1, final String r2, final String r3) {
        u.q(new e(r3, r1, r2));
    }

    public static void k(StatisContent r2) {
        r2.h("act", "hagogamedownandstart");
        i.M(r2);
    }

    public static synchronized void l(GameModel r6, int r7, int r8, int r9, int r10, String r11, boolean r12) {
        monitor-enter(h.class);
        GameInfo r1 = r6.getGameInfo();     // Catch: Throwable -> L57
        StatisContent r2 = new StatisContent();     // Catch: Throwable -> L57
        if (r6.getMyUserInfo() == null) goto L16;
        r2.h("muid", String.valueOf(r6.getMyUserInfo().uid));     // Catch: Throwable -> L57
        if (p1.E(r6.getMyUserInfo().avatar) == false) goto L9;
        String r4 = "";
    L10:
        r2.h("avator", r4);     // Catch: Throwable -> L57
        if (p1.E(r6.getMyUserInfo().nick) == false) goto L13;
        String r5 = "";
    L14:
        r2.h("nick", r5);     // Catch: Throwable -> L57
        r2.f("sex", r6.getMyUserInfo().sex);     // Catch: Throwable -> L57
        goto L16
    L13:
        r5 = r6.getMyUserInfo().nick;     // Catch: Throwable -> L57
        goto L14
    L9:
        r4 = r6.getMyUserInfo().avatar;     // Catch: Throwable -> L57
    L16:
        if (r6.getOtherInfo() == null) goto L18;
        r2.h("tuid", String.valueOf(r6.getOtherInfo().uid));     // Catch: Throwable -> L57
    L18:
        if (r1 == null) goto L24;
        r2.h("gid", r1.getGid());     // Catch: Throwable -> L57
        if (p1.E(r6.getRoomid()) == false) goto L22;
        String r13 = "";
    L23:
        r2.h("roomid", r13);     // Catch: Throwable -> L57
        goto L24
    L22:
        r13 = r6.getRoomid();     // Catch: Throwable -> L57
    L24:
        if (r1 == null) goto L27;
        r2.f("game_type", r1.getGameMode());     // Catch: Throwable -> L57
    L27:
        if (p1.E(r11) == true) goto L29;
        r2.h("game_result", r11);     // Catch: Throwable -> L57
    L29:
        if (r7 < 0) goto L31;
        r2.f("consume", r7);     // Catch: Throwable -> L57
    L31:
        r2.f("gfrom", r8);     // Catch: Throwable -> L57
        r2.f("reason", r9);     // Catch: Throwable -> L57
        r2.f(UserInfoKS.kvo_scene, r10);     // Catch: Throwable -> L57
        if (r12 == false) goto L34;
        int r14 = 1;
    L35:
        r2.f("if_coin", r14);     // Catch: Throwable -> L57
        r2.h("act", "hagogame");     // Catch: Throwable -> L57
        i.M(r2);     // Catch: Throwable -> L57
        if (c1.d() == false) goto L55;
        if (r10 == 0) goto L39;
        if (r10 != 1) goto L55;
        String r15 = String.valueOf(r9);     // Catch: Throwable -> L57
        if (r9 != GameStateDef$GAME_FINISH_REASON.FINISH.value()) goto L54;
        r15 = "0";
    L54:
        i.I("hygamematch/", r7, r15);     // Catch: Throwable -> L57
        goto L55
    L39:
        if (r9 != GameStateDef$GAME_FINISH_REASON.LOAD_FAIL.value()) goto L41;
    L48:
        String r16 = String.valueOf(r9);     // Catch: Throwable -> L57
    L49:
        i.I("hygameload/", r7, String.valueOf(r16));     // Catch: Throwable -> L57
        goto L55
    L41:
        if (r9 == GameStateDef$GAME_FINISH_REASON.EXECPTION_FINISH.value()) goto L48;
        if (r9 == GameStateDef$GAME_FINISH_REASON.NOT_START.value()) goto L48;
        if (r9 == GameStateDef$GAME_FINISH_REASON.OVER_TIME.value()) goto L48;
        r16 = "0";
    L55:
        monitor-exit(h.class);
        return;
    L34:
        r14 = 2;
    L57:
        th = move-exception;
        throw th;
    }

    public static synchronized void m(GameModel r8, int r9, int r10, int r11, int r12, boolean r13) {
        monitor-enter(h.class);
        l(r8, r9, r10, r11, r12, "", r13);     // Catch: Throwable -> L7
        monitor-exit(h.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void n(StatisContent r2) {
        r2.h("act", "hagogameloaddata");
        i.M(r2);
    }

    public static void o(int r0, String r1, final String r2, final String r3, String r4, final String r5) {
        u.q(new d(r5, r2, r3));
    }
}
