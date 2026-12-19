package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchStateMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends d {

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

    public v() {
    }

    private final void g(GameLobbyMatchStateMsg r12) {
        List<MsgSection> r0 = r12.getSections();
        if (r0 != null) goto L5;
        return;
    L5:
        if ((!r0.isEmpty()) == false) goto L39;
        Iterator<MsgSection> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L40;
        MsgSection r2 = r1.next();
        if (r2.getType() != IMSecType.IST_TEAM_INVALID.getValue()) goto L11;
        String r3 = r2.getContent();
        com.yy.base.logger.m.l("GameLobbyMatchStateMsgTransform", "gamelobby match state msg content:%s", new Object[]{r3});
        if (p1.G(r3) == false) goto L8;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L25
        String r5 = r4.optString("team_id");     // Catch: JSONException -> L25
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.optString(\"team_id\")");     // Catch: JSONException -> L25
        r12.setTeamId(r5);     // Catch: JSONException -> L25
        r12.setMatchState(r4.optInt("c_statev2", 1));     // Catch: JSONException -> L25
        JSONArray r6 = r4.optJSONArray("uids");     // Catch: JSONException -> L25
        if (r6 == null) goto L8;
        int r7 = r6.length() - 1;     // Catch: JSONException -> L25
        if (r7 < 0) goto L8;
        int r8 = 0;
    L20:
        long r9 = r6.getLong(r8);     // Catch: JSONException -> L25
        ArrayList<Long> r10 = r12.getMatchUidList();     // Catch: JSONException -> L25
        if (r10 == null) goto L23;
        r10.add(Long.valueOf(r9));     // Catch: JSONException -> L25
    L23:
        if (r8 == r7) goto L8;
        r8 = r8 + 1;
    L25:
        com.yy.base.logger.m.d("GameLobbyMatchStateMsgTransform", "gamelobby match state msg parse error!!!content:%s", new Object[]{r3});
        goto L8
    L11:
        com.yy.base.logger.m.l("GameLobbyMatchStateMsgTransform", "type is not gamelobbyMatch state", new Object[0]);
        return;
    L40:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        GameLobbyMatchStateMsg r3 = new GameLobbyMatchStateMsg(r2);
        g(r3);
        return r3;
    }
}
