package com.yy.hiyo.game.base;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class GameMsgRegister {

    @NotNull
    public static final GameMsgRegister INSTANCE = null;

    @NotNull
    private static final List<String> createObjectByPass = null;

    @NotNull
    private static final List<String> functionByPass = null;

    @NotNull
    private static final Set<String> functionByPassSet = null;

    static {
        INSTANCE = new GameMsgRegister();
        ArrayList r0 = new ArrayList();
        createObjectByPass = r0;
        ArrayList r1 = new ArrayList();
        functionByPass = r1;
        functionByPassSet = new LinkedHashSet();
        r0.add("hg.createVideo");
        r1.add("hg.hiddoGroupReport");
        r1.add("hg.hiddoGroupReportSession");
        r1.add("hg.getGameInfo");
        r1.add("hg.getCurVoiceRoomData");
        r1.add("hg.vibrator");
        r1.add("hg.hideBannerAd");
        r1.add("hg.showWebPage");
        r1.add("hg.jumpUri");
        r1.add("hg.gameInvite");
        r1.add("hg.recharge");
    }

    private GameMsgRegister() {
    }

    @NotNull
    public final List<String> getCreateObjectByPass() {
        return createObjectByPass;
    }

    @NotNull
    public final List<String> getFunctionByPass() {
        return functionByPass;
    }

    @NotNull
    public final Set<String> getFunctionByPassSet() {
        return functionByPassSet;
    }

    @NotNull
    public final GameMsgRegister obtain() {
        return this;
    }
}
