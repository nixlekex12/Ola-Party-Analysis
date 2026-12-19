package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GameLobbyResultMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends d {

    @NotNull
    private final String a;

    public static final class a implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ GameLobbyResultMsg a;

        a(GameLobbyResultMsg r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.size() <= 0) goto L8;
            GameLobbyResultMsg r4 = this.a;
            String r5 = r3.get(0).avatar;
            Intrinsics.checkNotNullExpressionValue(r5, "userInfoKSList[0].avatar");
            r4.setOtherHeader(r5);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return com.yy.appbase.service.callback.z.a(this);
        }
    }

    public static final class b implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ GameLobbyResultMsg a;

        b(GameLobbyResultMsg r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.size() <= 0) goto L8;
            GameLobbyResultMsg r4 = this.a;
            String r5 = r3.get(0).avatar;
            Intrinsics.checkNotNullExpressionValue(r5, "userInfoKSList[0].avatar");
            r4.setSelfHeader(r5);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return com.yy.appbase.service.callback.z.a(this);
        }
    }

    public w() {
        this.a = "GameLobbyResultTransform";
    }

    private final void g(GameLobbyResultMsg r18) {
        List<MsgSection> r0 = r18.getSections();
        if (r0 != null) goto L5;
        return;
    L5:
        if ((!r0.isEmpty()) == false) goto L74;
        Iterator<MsgSection> r4 = r0.iterator();
    L8:
        if (r4.hasNext() == false) goto L75;
        MsgSection r1 = r4.next();
        if (r1.getType() != IMSecType.IST_TEAM_GAME_FINISH.getValue()) goto L11;
        String r6 = r1.getContent();
        com.yy.base.logger.m.l(this.a, "gamelobbyresult content:%s", new Object[]{r6});
        if (p1.G(r6) == false) goto L8;
        JSONObject r2 = com.yy.base.utils.json.a.f(r6);     // Catch: JSONException -> L59
        r18.setTeamId(r2.optString("team_id"));     // Catch: JSONException -> L59
        r18.setGid(r2.optString("gid"));     // Catch: JSONException -> L59
        GameInfo r7 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r18.getGid());     // Catch: JSONException -> L59
        r18.setMatchState(r2.optInt("c_statev2", 5));     // Catch: JSONException -> L59
        JSONArray r9 = r2.optJSONArray("uids");     // Catch: JSONException -> L59
        if (r9 == null) goto L25;
        int r10 = r9.length() - 1;     // Catch: JSONException -> L59
        if (r10 < 0) goto L25;
        int r11 = 0;
    L20:
        long r12 = r9.getLong(r11);     // Catch: JSONException -> L59
        ArrayList<Long> r14 = r18.getMatchUidList();     // Catch: JSONException -> L59
        if (r14 == null) goto L23;
        r14.add(Long.valueOf(r12));     // Catch: JSONException -> L59
    L23:
        if (r11 == r10) goto L25;
        r11 = r11 + 1;     // Catch: JSONException -> L59
    L25:
        if (r7 != null) goto L27;
    L56:
        long r13 = 0;
        long r15 = 0;
    L57:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r13, new a(r18));     // Catch: JSONException -> L59
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r15, new b(r18));     // Catch: JSONException -> L59
        goto L8
    L27:
        if (r7.getGameMode() != 1) goto L56;
        JSONArray r8 = r2.optJSONArray("wuids");     // Catch: JSONException -> L59
        if (r8 == null) goto L41;
        int r16 = r8.length() - 1;     // Catch: JSONException -> L59
        if (r16 < 0) goto L41;
        int r17 = 0;
        r15 = 0;
    L33:
        long r19 = r8.getLong(r17);     // Catch: JSONException -> L59
        if (r17 != 0) goto L36;
        r15 = r19;
    L36:
        ArrayList<Long> r20 = r18.getWindUidList();     // Catch: JSONException -> L59
        if (r20 == null) goto L39;
        r20.add(Long.valueOf(r19));     // Catch: JSONException -> L59
    L39:
        if (r17 == r16) goto L42;
        r17 = r17 + 1;     // Catch: JSONException -> L59
    L42:
        JSONArray r3 = r2.optJSONArray("luids");     // Catch: JSONException -> L59
        if (r3 == null) goto L55;
        int r21 = r3.length() - 1;     // Catch: JSONException -> L59
        if (r21 < 0) goto L55;
        r13 = 0;
        int r110 = 0;
    L47:
        long r111 = r3.getLong(r110);     // Catch: JSONException -> L59
        if (r110 != 0) goto L50;
        r13 = r111;
    L50:
        ArrayList<Long> r112 = r18.getLoserUidList();     // Catch: JSONException -> L59
        if (r112 == null) goto L53;
        r112.add(Long.valueOf(r111));     // Catch: JSONException -> L59
    L53:
        if (r110 == r21) goto L57;
        r110 = r110 + 1;     // Catch: JSONException -> L59
    L55:
        r13 = 0;
    L41:
        r15 = 0;
    L59:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d(this.a, "gamelobbyresult parse error!!!content:%s", new Object[]{r6});
        goto L8
    L11:
        com.yy.base.logger.m.l(this.a, "type is not gamelobbyresult", new Object[0]);
        return;
    L75:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        GameLobbyResultMsg r3 = new GameLobbyResultMsg(r2);
        g(r3);
        return r3;
    }
}
