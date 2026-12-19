package com.yy.game.gameinvite;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.x;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.GameMsgBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.callback.l;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.u;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.msg.MsgInnerType;
import ikxd.msg.MsgType;
import ikxd.msg.PushPayloadType;
import ikxd.pkgame.IKXDPKGameUri;
import ikxd.pkgame.IKXDPkGameProto;
import ikxd.pkgame.IndepGameAcceptReq;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d extends k implements u {

    class a extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ l d;
        final /* synthetic */ String f;
        final /* synthetic */ d g;

        a(d r1, l r2, String r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r6) {
            if (r6 == null) goto L15;
            Header r0 = r6.header;
            if (r0 != null) goto L7;
            return;
        L7:
            if (r0.code.longValue() != 0) goto L11;
            l r7 = this.d;
            if (r7 == null) goto L16;
            r7.a(this.f);
            return;
        L16:
            return;
        L11:
            l r1 = this.d;
            if (r1 == null) goto L18;
            r1.b(r6.header.code.longValue(), this.f);
            return;
        L18:
            return;
        }
    }

    public d(m r1) {
        super(r1);
    }

    private String tO(String r4, String r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put("gameid", r4);     // Catch: JSONException -> L5
        r0.put("pk", r1);     // Catch: JSONException -> L5
        r0.put("payload", r5);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    @Override // com.yy.hiyo.game.service.u
    public void lz(String r4, l r5) {
        IndepGameAcceptReq.Builder r0 = new IndepGameAcceptReq.Builder();
        if (r4 != null) goto L5;
        String r1 = "";
    L6:
        IndepGameAcceptReq r2 = r0.room_id(r1).build();
        Header r3 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r6 = new IKXDPkGameProto.Builder().header(r3).uri(IKXDPKGameUri.kUriIKXDPkGameIndepGameAcceptReq).indep_game_accept_req(r2).build();
        r.o().G(r6, new a(this, r5, r4));
        return;
    L5:
        r1 = r4;
        goto L6
    }

    @Override // com.yy.hiyo.game.service.u
    public void pG(GameMsgBean r13) {
        if (r13 != null) goto L5;
        return;
    L5:
        String r3 = com.yy.hiyo.game.framework.utils.d.c(com.yy.appbase.account.b.n(), r13.getToUserId());
        if (getServiceManager() != null) goto L9;
        return;
    L9:
        if (getServiceManager().U(i.class) != null) goto L12;
        return;
    L12:
        if (getServiceManager().U(g0.class) != null) goto L14;
        return;
    L14:
        GameInfo r1 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r13.getGameId());
        if (r1 != null) goto L18;
        com.yy.base.logger.m.l("MsgInviteController", "游戏中发起邀请的时候游戏为空", new Object[0]);
        return;
    L18:
        UserInfoKS r5 = ((g0) getServiceManager().U(g0.class)).u3(r13.getToUserId());
        UserInfoKS r2 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r5 == null) goto L39;
        long r6 = r5.ver;
        long r8 = 0;
        if (r6 <= 0) goto L41;
        if (r2 != null) goto L25;
        return;
    L25:
        if (r6 <= 0) goto L42;
        JSONObject r7 = com.yy.base.utils.json.a.e();
        r8 = r13.getToUserId();     // Catch: JSONException -> L30
        r7.put("gameTimeLimitType", 2);     // Catch: JSONException -> L30
        r7.put("gameUrl", r1.getIconUrl());     // Catch: JSONException -> L30
        r7.put("gameId", r1.getGid());     // Catch: JSONException -> L30
        r7.put("gameName", r1.getGname());     // Catch: JSONException -> L30
        r7.put("toUserId", r13.getToUserId());     // Catch: JSONException -> L30
        r7.put("toUserName", r5.nick);     // Catch: JSONException -> L30
        r7.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: JSONException -> L30
        r7.put("fromUserName", r2.nick);     // Catch: JSONException -> L30
        r7.put("fromUserAvatar", r2.avatar);     // Catch: JSONException -> L30
        r7.put("fromUserSex", r2.sex);     // Catch: JSONException -> L30
        r7.put("version", VersionUtils.g());     // Catch: JSONException -> L30
        r7.put("gameVersion", r1.getModulerVer());     // Catch: JSONException -> L30
        r7.put("infoPayload", r13.getInfoPayload());     // Catch: JSONException -> L30
        r7.put("type", PushPayloadType.kPushPayloadIm.getValue());     // Catch: JSONException -> L30
        r7.put("msgType", 0);     // Catch: JSONException -> L30
        r7.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: JSONException -> L30
        r7.put("roomId", r13.getRoomId());     // Catch: JSONException -> L30
    L32:
        String r14 = r13.getContent();
        if (TextUtils.isEmpty(r14) == false) goto L35;
        r14 = x0.l(R.string.invite_game, new Object[]{r1.getGname()});
    L35:
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().a(com.yy.hiyo.im.base.m.o().r(tO(r1.getGid(), r7.toString())).z(r3).A(r8).w(x0.k(R.string.hago_app_name)).u(x.a(r2.nick, 7) + r14).q(MsgInnerType.kMsgInnerPK.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r7.toString()).o(), null);
        return;
    L30:
        e = move-exception;
        e.printStackTrace();
        goto L32
    L42:
        return;
    L41:
        return;
    }
}
