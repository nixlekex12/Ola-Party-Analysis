package com.yy.game.gameinvite;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.im.GameMessageModel;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.GameProDef;
import com.yy.hiyo.game.base.IMGameCancelReqBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.service.callback.j;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.w;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class f extends k implements w {
    public f(m r1) {
        super(r1);
    }

    public static /* synthetic */ void tO(f r0, GameMessageModel r1) {
        r0.uO(r1);
    }

    private /* synthetic */ void uO(GameMessageModel r3) {
        com.yy.hiyo.im.base.m r4 = n.a.A(r3);
        if (r4 == null) goto L6;
        ((r) getServiceManager().U(r.class)).wx().a(r4, null);
        return;
    }

    @Override // com.yy.hiyo.game.service.w
    public void EL(@NonNull j r2) {
        GameDataModel.instance.removePKGameListener(r2);
    }

    @Override // com.yy.hiyo.game.service.w
    public void Ic(@NonNull IMGameCancelReqBean r2, @NonNull String r3, @Nullable j r4) {
        YN(r2, r3, true, r4);
    }

    @Override // com.yy.hiyo.game.service.w
    public void XA(@NonNull j r2) {
        GameDataModel.instance.addPKGameListener(r2);
    }

    @Override // com.yy.hiyo.game.service.w
    public void YN(@NonNull IMGameCancelReqBean r5, @NonNull String r6, boolean r7, @Nullable j r8) {
        com.yy.base.logger.m.l("PkGameInviteController", "pkGameCancelReq gameId=%s", new Object[]{r6});
        GameInfo r9 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r6);
        if (r9 != null) goto L5;
        return;
    L5:
        g.b(r5, r8);
        if (r7 == true) goto L8;
        return;
    L8:
        if (r5.getFromType() == GameProDef.GROUP_PK_REQ) goto L13;
        final GameMessageModel r10 = new GameMessageModel();
        r10.setGameId(r9.getGid());
        r10.setGameName(r9.getGname());
        r10.setToUserId(r5.getTargetUid());
        r10.setPkId(r5.getPkId());
        r10.setType(1);
        r10.setGameVersion(Integer.valueOf(r9.getModulerVer()).intValue());
        u.q(new e(this, r10));
        return;
    }

    @Override // com.yy.hiyo.game.service.w
    public void Yk(@NonNull IMGameReqBean r4, @Nullable j r5, boolean r6, Map<String, Object> r7) {
        com.yy.base.logger.m.l("PkGameInviteController", "pkGameReq gameId=%s", new Object[]{r4.getGameId()});
        g.d(r4, GameDataModel.getGame_lose_count(), r5, r6, r7);
    }

    @Override // com.yy.hiyo.game.service.w
    public void mO(@NonNull IMPKAcceptReqBean r4, @Nullable j r5) {
        com.yy.base.logger.m.l("PkGameInviteController", "pkGameImPkAcceptReq gameId=%s", new Object[]{r4.getPkId()});
        g.a(r4, r5);
    }

    @Override // com.yy.hiyo.game.service.w
    public void rj(@NonNull IMGameReqBean r4, @Nullable j r5) {
        com.yy.base.logger.m.l("PkGameInviteController", "pkGameReq gameId=%s", new Object[]{r4.getGameId()});
        g.c(r4, GameDataModel.getGame_lose_count(), r5);
    }
}
