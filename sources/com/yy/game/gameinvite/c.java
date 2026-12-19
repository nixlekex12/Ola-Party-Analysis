package com.yy.game.gameinvite;

import android.os.Message;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;

/* JADX INFO: loaded from: classes5.dex */
public class c extends k implements com.yy.hiyo.game.service.k {
    private String a;
    private String b;

    public c(m r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.game.service.k
    public void OJ(String r4, String r5) {
        com.yy.base.logger.m.l("GameInviteToChannelController", "updateEntryTeamGameData teamId: %s  channelId: %s", new Object[]{r4, r5});
        this.a = r4;
        this.b = r5;
    }

    @Override // com.yy.hiyo.game.service.k
    public void fi(String r4) {
        com.yy.base.logger.m.l("GameInviteToChannelController", "checkNeedRecoveryChannel teamId: %s mJoinChannelId: %s joinTeamId: %s", new Object[]{r4, this.b, this.a});
        if (r.e(r4) == false) goto L5;
        return;
    L5:
        if (r.e(this.b) == false) goto L7;
        return;
    L7:
        if (r.e(this.a) == false) goto L10;
        return;
    L10:
        if (p1.k(r4, this.a) == false) goto L15;
        EnterParam r5 = EnterParam.obtain(this.b, 29);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r5;
        sendMessage(r0);
        this.a = null;
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.game.service.k
    public void rl(String r7, String r8, String r9, String r10) {
        boolean r2 = false;
        if (r.e(r7) == false) goto L6;
        com.yy.base.logger.m.l("GameInviteToChannelController", "sendGameInviteToChannel mRoomId is empty!!", new Object[0]);
        return;
    L6:
        GameInfo r0 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r8);
        if (r0 == null) goto L17;
        if (r9 == null) goto L17;
        com.yy.base.logger.m.l("GameInviteToChannelController", "sendGameInviteToChannel gid: %s cid: %s mRoomId: %s", new Object[]{r8, r9, r7});
        GameMessageModel r1 = new GameMessageModel();
        r1.setGameId(r8);
        r1.setGameName(r0.getGname());
        r1.setType(0);
        r1.setRoomId(r9);
        r1.setTeamId(r7);
        r1.setGameTemplate(r0.getTeamTemplate());
        r1.setGameVersion(Integer.valueOf(r0.getModulerVer()).intValue());
        r1.setInviteType(2);
        UserInfoKS r11 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r11 != null) goto L13;
    L15:
        ((l) getServiceManager().U(l.class)).tm(r9).u3().yd(r1, r9, r10);
        return;
    L13:
        if (r11.ver <= 0) goto L15;
        r1.setFromUserName(r11.nick);
        r1.setFromUserAvatar(r11.avatar);
        r1.setFromUserSex(r11.sex);
    L17:
        Object[] r12 = new Object[2];
        if (r0 != null) goto L20;
        boolean r13 = true;
    L21:
        r12[0] = Boolean.valueOf(r13);
        if (r9 != null) goto L24;
        r2 = true;
    L24:
        r12[1] = Boolean.valueOf(r2);
        com.yy.base.logger.m.l("GameInviteToChannelController", "sendGameInviteToChannel gameInfo is null: %s  cid is null: %s", r12);
        return;
    L20:
        r13 = false;
        goto L21
    }
}
