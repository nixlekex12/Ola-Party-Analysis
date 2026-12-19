package com.yy.hiyo.component.publicscreen.transform;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public u() {
    }

    private final void g(GameLobbyMatchMsg r15) {
        List<MsgSection> r2 = r15.getSections();
        if (r2 != null) goto L5;
    L21:
        com.yy.base.logger.m.d("GameLobbyMatchMsgTransform", "section empty!!!", new Object[0]);
    L22:
        r15.setValid(false);
        return;
    L5:
        if ((!r2.isEmpty()) == false) goto L21;
        String r3 = r2.get(0).getContent();
        if (p1.G(r3) == true) goto L24;
        com.yy.base.logger.m.d("GameLobbyMatchMsgTransform", "content empty!!!", new Object[0]);
        goto L22
    L24:
        com.yy.base.logger.m.l("GameLobbyMatchMsgTransform", "invite msgId:" + r15.getMsgId() + ",msg:" + r15, new Object[0]);     // Catch: Exception -> L19
        JSONObject r5 = com.yy.base.utils.json.a.f(r3);     // Catch: Exception -> L19
        String r7 = r5.optString("team_id");     // Catch: Exception -> L19
        long r8 = r5.optLong("owner_uid");     // Catch: Exception -> L19
        String r10 = r5.optString("gid");     // Catch: Exception -> L19
        String r11 = r5.optString("desc");     // Catch: Exception -> L19
        int r6 = r5.optInt("win_count");     // Catch: Exception -> L19
        com.yy.appbase.service.c0 r12 = ServiceManagerProxy.d();     // Catch: Exception -> L19
        if (r12 == null) goto L13;
        com.yy.hiyo.game.service.i r13 = (com.yy.hiyo.game.service.i) r12.U(com.yy.hiyo.game.service.i.class);     // Catch: Exception -> L19
        if (r13 == null) goto L13;
        GameInfo r14 = r13.getGameInfoByGid(r10);     // Catch: Exception -> L19
    L14:
        if (r14 != null) goto L16;
        com.yy.base.logger.m.d("GameLobbyMatchMsgTransform", "game info:%s null, pkId:%s , pass the msg!!!", new Object[]{r10, r7});     // Catch: Exception -> L19
        r15.setValid(false);     // Catch: Exception -> L19
    L17:
        r15.setOwnerUid(r8);     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r7, "teamId");     // Catch: Exception -> L19
        r15.setTeamId(r7);     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r10, "gid");     // Catch: Exception -> L19
        r15.setGid(r10);     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r11, "desc");     // Catch: Exception -> L19
        r15.setDesc(r11);     // Catch: Exception -> L19
        r15.setWinCount(r6);     // Catch: Exception -> L19
        return;
    L16:
        r15.setGameMode(Integer.valueOf(r14.getGameMode()));     // Catch: Exception -> L19
    L13:
        r14 = null;
    L19:
        com.yy.base.logger.m.d("GameLobbyMatchMsgTransform", "parse error!!!, msgId:" + r15.getMsgId() + ",content:" + r3, new Object[0]);
        goto L22
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        GameLobbyMatchMsg r3 = new GameLobbyMatchMsg(r2);
        g(r3);
        return r3;
    }
}
