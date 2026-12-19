package com.yy.hiyo.im;

import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.im.GameMessageModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class p {
    public static GameMessageModel a(JSONObject r2, int r3) {
        return b(r2, r3, 0);
    }

    public static GameMessageModel b(JSONObject r28, int r29, long r30) {
        String r1 = r28.optString("gameUrl");
        String r2 = r28.optString("gameId");
        String r3 = r28.optString("gameName");
        long r4 = r28.optLong("toUserId");
        String r6 = r28.optString("toUserName");
        String r7 = r28.optString("pkId");
        long r8 = r28.optLong("fromUserId");
        long r10 = r28.optLong("shadowUserId", 0);
        int r12 = r28.optInt("inviteType", 1);
        String r14 = r28.optString("teamId");
        int r15 = r28.optInt("gameTemplate");
        String r13 = r28.optString("fromUserAvatar");
        String r16 = r28.optString("fromUserName");
        int r17 = r28.optInt("fromUserSex");
        int r18 = r28.optInt("gameVersion");
        int r19 = r28.optInt("gameTimeLimitType", 1);
        String r110 = r28.optString("infoPayload");
        String r111 = r28.optString("roomId");
        boolean r112 = r28.optBoolean("isGoldGame", false);
        int r113 = r28.optInt("mInviteGameSource", 99);
        int r114 = r28.optInt("mPrecipitation", 0);
        int r115 = r28.optInt("coinGradeType", 0);
        int r116 = r28.optInt(RemoteMessageConst.FROM, 0);
        int r0 = r28.optInt("winCount");
        GameMessageModel r117 = new GameMessageModel();
        r117.setGameId(r2);
        r117.setGameName(r3);
        r117.setToUserId(r4);
        r117.setToUserName(r6);
        r117.setType(r29);
        r117.setPkId(r7);
        r117.setFromUserId(r8);
        r117.setShadowUid(r10);
        r117.setIconUrl(r1);
        r117.setInviteType(r12);
        r117.setTeamId(r14);
        r117.setGameTemplate(r15);
        r117.setServerTime(r30);
        r117.setFromUserAvatar(r13);
        r117.setFromUserName(r16);
        r117.setFromUserSex(r17);
        r117.setGameVersion(r18);
        r117.setGameTimeLimitType(r19);
        r117.setInfoPayload(r110);
        r117.setRoomId(r111);
        r117.setGoldGame(r112);
        r117.setFrom(r116);
        r117.setCoinGradeType(r115);
        r117.setImGameInviteSource(r113);
        r117.setPrecipitationSource(r114);
        r117.setWinCount(r0);
        return r117;
    }

    public static Pair<JSONObject, JSONObject> c(com.yy.hiyo.im.base.o r7) {
        JSONObject r0 = r7.t();
        JSONObject r4 = null;
        if (r0 != null) goto L5;
    L12:
        com.yy.base.logger.m.l("IImMsgParse", "没有 payload 字段，msg :%s", new Object[]{r7});
    L14:
        return new Pair(r0, r4);
    L5:
        if (r0.has("payload") == false) goto L12;
        String r5 = r0.optString("payload");     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r5) == true) goto L14;
        r4 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.c("IImMsgParse", "解析payload出现问题 msg：%s", e, new Object[]{r7});
        goto L14
    }

    public static Pair<JSONObject, JSONObject> d(String r7) {
        JSONObject r1 = null;
        if (TextUtils.isEmpty(r7) == false) goto L22;
        com.yy.base.logger.m.d("IImMsgParse", "msg 是空字符串", new Object[0]);
    L9:
        JSONObject r0 = null;
    L10:
        if (r0 != null) goto L12;
    L19:
        com.yy.base.logger.m.l("IImMsgParse", "没有 payload 字段，msg :%s", new Object[]{r7});
    L21:
        return new Pair(r0, r1);
    L12:
        if (r0.has("payload") == false) goto L19;
        String r5 = r0.optString("payload");     // Catch: Exception -> L17
        if (TextUtils.isEmpty(r5) == true) goto L21;
        r1 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("IImMsgParse", "解析payload出现问题 msg：%s", e, new Object[]{r7});
        goto L21
    L22:
        r0 = com.yy.base.utils.json.a.f(r7);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.base.logger.m.c("IImMsgParse", "解析msg出现问题 msg:%s", e, new Object[]{r7});
        goto L9
    }
}
