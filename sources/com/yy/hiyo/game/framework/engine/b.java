package com.yy.hiyo.game.framework.engine;

import android.content.Context;
import android.text.TextUtils;
import com.yy.appbase.unifyconfig.config.MediaRoomConfig;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.config.GameCommonConfig;
import com.yy.hiyo.game.base.config.GameWebSockectConfig;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.game.service.bean.j;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    private static final String a = null;

    static {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().j());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("game");
        r0.append(r1);
        a = r0.toString();
    }

    private static final String a(GameInfo r17) {
        String r0 = SystemUtils.f();
        if (r0 != null) goto L5;
    L7:
        String r1 = SystemUtils.o();
        m.l("MakeEngineConfig", "phoneLang %s phoneCountry %s", new Object[]{r0, r1});
        String r3 = "en";
        if (r17 == null) goto L10;
        List<String> r8 = r17.getLangList();
        Object[] r9 = new Object[2];
        String r10 = "";
        if (r8 == null) goto L18;
        String r11 = r8.toString();
        if (r11 == null) goto L18;
    L19:
        r9[0] = r11;
        r9[1] = r17.getDefLang();
        m.l("MakeEngineConfig", "supportlist %s deflang %s", r9);
        if (p1.E(r0) == false) goto L22;
    L21:
        String r2 = r17.getDefLang();
        Intrinsics.checkNotNullExpressionValue(r2, "gameInfo.defLang");
    L74:
        if (TextUtils.isEmpty(r2) == false) goto L80;
        if (r8 == null) goto L80;
        if (r8.size() <= 0) goto L80;
        m.l("MakeEngineConfig", "lang set index 0 inlist", new Object[0]);
        String r4 = r8.get(0);
        Intrinsics.checkNotNullExpressionValue(r4, "langList[0]");
        r2 = r4;
    L80:
        if (TextUtils.isEmpty(r2) == false) goto L82;
        m.l("MakeEngineConfig", "lang empty,set default to en", new Object[0]);
    L83:
        m.l("MakeEngineConfig", "result lang %s", new Object[]{r3});
        return r3;
    L82:
        r3 = r2;
        goto L83
    L22:
        if (r8 == null) goto L21;
        if (r8.size() <= 0) goto L21;
        Iterator<String> r12 = r8.iterator();
    L27:
        if (r12.hasNext() == false) goto L31;
        String r13 = r12.next();
        if (p1.n(r0, r13) == false) goto L27;
        Intrinsics.checkNotNullExpressionValue(r13, "tempLcid");
    L33:
        if (p1.E(r13) == false) goto L44;
        if (p1.G(r1) == false) goto L44;
        String r14 = r0 + '-' + r1;
        Iterator<String> r15 = r8.iterator();
    L38:
        if (r15.hasNext() == false) goto L44;
        String r5 = r15.next();
        if (p1.n(r14, r5) == false) goto L38;
        Intrinsics.checkNotNullExpressionValue(r5, "tempLcid");
        r13 = r5;
    L44:
        if (p1.E(r13) == false) goto L52;
        String r6 = r0 + '-';
        Iterator<String> r7 = r8.iterator();
    L47:
        if (r7.hasNext() == false) goto L52;
        String r16 = r7.next();
        if (p1.a0(r16, r6) == false) goto L47;
        Intrinsics.checkNotNullExpressionValue(r16, "tempLcid");
        r13 = r16;
    L52:
        if (p1.E(r13) == true) goto L54;
    L69:
        r2 = r13;
    L71:
        if (p1.E(r2) == false) goto L74;
    L54:
        if (p1.G(r1) == false) goto L69;
        Intrinsics.checkNotNullExpressionValue(r1, "curPhoneCountry");
        boolean r18 = !kotlin.text.h.U(r1, "-", false, 2, null);
        if (r18 == false) goto L58;
        r10 = '-' + r1;
    L58:
        Iterator<String> r19 = r8.iterator();
    L60:
        if (r19.hasNext() == false) goto L69;
        String r20 = r19.next();
        if (r18 == true) goto L64;
        if (p1.n(r20, r1) == false) goto L60;
    L68:
        Intrinsics.checkNotNullExpressionValue(r20, "tempLcid");
        r2 = r20;
        goto L71
    L64:
        if (p1.g(r20, r10) == false) goto L60;
    L31:
        r13 = "";
    L18:
        r11 = "";
        goto L19
    L10:
        if (TextUtils.isEmpty(r0) == false) goto L12;
        m.l("MakeEngineConfig", "lang empty,set default to en", new Object[0]);
        return "en";
    L12:
        m.l("MakeEngineConfig", "lang empty, set default to curPhoneLang %s", new Object[]{r0});
        Intrinsics.checkNotNullExpressionValue(r0, "{\n            MLog.info(…   curPhoneLang\n        }");
        return r0;
    L5:
        if (p1.n(r0, "in") == false) goto L7;
        r0 = "id";
        goto L7
    }

    private static final String b(GameInfo r0) {
        return a(r0);
    }

    private static final String c(GameInfo r7) {
        String r1 = d1.o("lcid");
        m.l("MakeEngineConfig", "lcid:%s", new Object[]{r1});
        if (p1.E(r1) == false) goto L5;
        r1 = a(r7);
    L5:
        m.l("MakeEngineConfig", "last lcid:%s", new Object[]{r1});
        Intrinsics.checkNotNullExpressionValue(r1, "lcid");
        return r1;
    }

    @NotNull
    public static final String d(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        if (d1.g("useoldgamelangselect", false) == false) goto L6;
        return c(r2);
    L6:
        return b(r2);
    }

    @NotNull
    public static final String e(@NotNull BasicGameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        StringBuilder r0 = new StringBuilder();
        r0.append(a);
        r0.append("cache");
        String r1 = File.separator;
        r0.append(r1);
        r0.append(r2.gid);
        r0.append(r1);
        return r0.toString();
    }

    @NotNull
    public static final String f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        StringBuilder r0 = new StringBuilder();
        r0.append(a);
        r0.append("cache");
        String r1 = File.separator;
        r0.append(r1);
        r0.append(r2);
        r0.append(r1);
        return r0.toString();
    }

    @NotNull
    public static final String g(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "path");
        StringBuilder r0 = new StringBuilder();
        r0.append(a);
        r0.append("cache");
        String r1 = File.separator;
        r0.append(r1);
        r0.append(r2);
        r0.append(r1);
        r0.append(r3);
        return r0.toString();
    }

    private static final String h() {
        return a + "sharedWritableDir" + File.separator;
    }

    @NotNull
    public static final String i(@NotNull BasicGameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        StringBuilder r0 = new StringBuilder();
        r0.append(a);
        r0.append("writeable");
        String r1 = File.separator;
        r0.append(r1);
        r0.append(r2.gid);
        r0.append(r1);
        return r0.toString();
    }

    private static final boolean j(GameInfo r3) {
        if (com.yy.base.g.f == true) goto L5;
    L7:
        boolean r4 = GameCommonConfig.getSeparatethreadOpen(r3.gid);
        m.l("MakeEngineConfig", "use boss config isSeparateThread: %s", new Object[]{Boolean.valueOf(r4)});
        return r4;
    L5:
        if (d1.g("key_game_speart_thread_debug", false) == false) goto L7;
        return true;
    }

    private static final boolean k(GameInfo r5) {
        int r0 = r5.getSocketType();
        if (r0 <= 0) goto L5;
        m.l("MakeEngineConfig", "use game info socketType:%d", new Object[]{Integer.valueOf(r0)});
    L7:
        if (r0 != 2) goto L10;
        return true;
    L10:
        return false;
    L5:
        r0 = GameWebSockectConfig.getWebSockectType(r5.gid);
        m.l("MakeEngineConfig", "use boss config socketType:%d", new Object[]{Integer.valueOf(r0)});
        goto L7
    }

    @NotNull
    public static final a l(@NotNull j r2, @Nullable com.yy.hiyo.game.framework.core.base.b r3, @NotNull Context r4, @NotNull a r5) {
        Intrinsics.checkNotNullParameter(r2, "gamePlayContext");
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "config");
        String r6 = r2.getGameInfo().gid;
        Intrinsics.checkNotNullExpressionValue(r6, "gamePlayContext.gameInfo.gid");
        r5.n(r6);
        if (r2.getGameInfo().isNeedResourceUrl() == false) goto L13;
        if (GameInfo.isSupportRoomGame(r2.getGameInfo()) == false) goto L13;
        if (r2.getGameInfo().isPopupGame() == true) goto L13;
        if (r3 == null) goto L16;
        String r7 = r3.b();
        if (r7 == null) goto L16;
    L15:
        r5.q(r7);
    L16:
        r5.w(r2.isSurfaceViewMediaOverlay());
        r5.x(r2.isSurfaceViewOnTop());
        if (r2.getGameInfo() != null) goto L19;
    L21:
        r5.B(r2.isTrans());
        r5.E(r2.isUseTextureView());
        String r8 = h();
        w1.E(r8);
        r5.A(r8);
        GameInfo r9 = r2.getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r9, "gamePlayContext.gameInfo");
        String r10 = i(r9);
        w1.E(r10);
        r5.r(r10);
        GameInfo r11 = r2.getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r11, "gamePlayContext.gameInfo");
        String r12 = e(r11);
        w1.E(r12);
        r5.l(r12);
        GameInfo r13 = r2.getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r13, "gamePlayContext.gameInfo");
        String r14 = d(r13);
        m(r14);
        r5.u(r14);
        r5.p(r2.getGameInfo().getGameType());
        GameInfo r15 = r2.getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r15, "gamePlayContext.gameInfo");
        boolean r16 = k(r15);
        o(r16);
        r5.D(r16);
        GameInfo r17 = r2.getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r17, "gamePlayContext.gameInfo");
        boolean r18 = j(r17);
        n(r18);
        boolean r0 = true;
        if (r2.getGameInfo().isWebGame() == false) goto L24;
        r5.j(9);
    L25:
        r5.i(r2.getGameInfo().isARGame());
        r5.m(r2.getGameInfo().getGameMode());
        r5.z(r18);
        r5.t(r2.getGameInfo().isHorizontalScreen());
        if (com.yy.base.utils.g.d() == false) goto L28;
        int r19 = m.j();
    L29:
        r5.v(r19);
        r5.F(d1.g("key_game_web_audio_debug", false));
        if (r2.getGameInfo().getGameMode() != 8) goto L33;
        r0 = false;
    L33:
        r5.s(r0);
        if (r2.getGameInfo().isJSGame() == false) goto L40;
        if (r2.getGameInfo().isARGame() == false) goto L38;
        String r20 = "js_ar";
    L43:
        r5.k(r20);
        if (r2.getGameInfo().is3DParty() == false) goto L46;
        r5.C(MediaRoomConfig.b.b());
    L46:
        return r5;
    L38:
        r20 = "jsEngine";
        goto L43
    L40:
        if (r2.getGameInfo().getGameType() != 4) goto L42;
        r20 = "unityEngine";
        goto L43
    L42:
        r20 = "luaEngine";
        goto L43
    L28:
        r19 = m.h();
        goto L29
    L24:
        r5.j(1);
        goto L25
    L19:
        if (r2.getGameInfo().getGameMode() == 10) goto L21;
        com.yy.hiyo.game.framework.msg.gamemsgproxy.a.f = r2.getGameInfo().getGid();
        com.yy.hiyo.game.framework.msg.gamemsgproxy.a.d = r2.getPlayerSessionId();
    L13:
        if (r2.getGameUrl() == null) goto L16;
        r7 = r2.getGameUrl();
        Intrinsics.checkNotNullExpressionValue(r7, "gamePlayContext.gameUrl");
        goto L15
    }

    private static final void m(String r2) {
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getModuleData(GameInfoModule::class.java)");
        if ((r0 instanceof GameInfoModuleData) == false) goto L6;
        ((GameInfoModuleData) r0).getRunningGameData().setCurGameLang(r2);
        return;
    }

    private static final void n(boolean r2) {
        if (com.yy.base.g.f == false) goto L7;
        if (r2 == false) goto L8;
        ToastUtils.q(com.yy.base.g.b, "该游戏使用了引擎线程分离！", 1);
        return;
    L8:
        return;
    }

    private static final void o(boolean r1) {
        if (com.yy.base.g.f == false) goto L7;
        if (r1 == false) goto L8;
        com.yy.appbase.ui.toast.h.g("该游戏使用了引擎直连！", 1);
        return;
    L8:
        return;
    }
}
