package com.yy.game.gameinvite;

import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.GameProDef;
import com.yy.hiyo.game.base.IMGameCancelReqBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInviteData;
import com.yy.hiyo.game.base.helper.GameModeHelper;
import com.yy.hiyo.game.service.callback.h;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.j;
import com.yy.hiyo.game.service.s;
import com.yy.hiyo.game.service.u;
import com.yy.hiyo.game.service.w;
import com.yy.hiyo.game.service.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k implements j, b.InterfaceC0867b {
    private w a;
    private s b;
    private u c;
    private com.yy.hiyo.game.service.k d;
    private m f;
    private ConcurrentLinkedQueue<h> g;
    private ConcurrentLinkedQueue<com.yy.hiyo.game.service.callback.d> h;
    private ConcurrentLinkedQueue<h.a> i;
    private b j;
    private String k;

    /* JADX INFO: renamed from: com.yy.game.gameinvite.a$a, reason: collision with other inner class name */
    class C0866a implements t {
        final /* synthetic */ int a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ GameInfo d;
        final /* synthetic */ a e;

        C0866a(a r1, int r2, boolean r3, boolean r4, GameInfo r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r8) {
            if (r8 != null) goto L4;
            return;
        L4:
            if (r8.size() <= 0) goto L29;
            UserInfoKS r9 = r8.get(0);
            if (r9 != null) goto L8;
            return;
        L8:
            String r1 = com.yy.hiyo.im.b.a(this.a, this.b, this.c, "", r9.nick, this.d.getGname());
            if (this.c == true) goto L18;
            boolean r2 = this.b;
            if (r2 == true) goto L13;
        L14:
            if (r2 == false) goto L18;
            if (this.a != 1) goto L18;
            return;
        L13:
            if (this.a != 0) goto L14;
            return;
        L18:
            com.yy.base.logger.m.l("GameInviteController", "showGameInviteTips operate=%d", new Object[]{Integer.valueOf(this.a)});
            GameMessageModel r0 = new GameMessageModel();
            r0.setToUserId(r9.uid);
            r0.setToUserName(r9.nick);
            r0.setGameId(this.d.gid);
            r0.setGameName(this.d.getGname());
            r0.setFrom(!this.b ? 1 : 0);
            r0.setType(this.a);
            r0.setContent(r1);
            Message r10 = Message.obtain();
            r10.what = com.yy.hiyo.im.m.r;
            if (this.c == false) goto L23;
            int r3 = 3;
        L21:
            r10.arg2 = r3;
        L25:
            r10.obj = r0;
            v.r().v(r10);
            return;
        L23:
            if (this.a != 0) goto L25;
            r3 = 2;
            goto L21
        }
    }

    public a(m r2) {
        super(r2);
        this.g = new ConcurrentLinkedQueue();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        this.f = r2;
        this.a = new f(r2);
        this.b = ((y) getServiceManager().U(y.class)).I0();
        b r3 = new b();
        this.j = r3;
        r3.k(this);
    }

    private void tO(GameInviteData r8) {
        if (getServiceManager().U(j.class) != null) goto L5;
        return;
    L5:
        if (GameModeHelper.isTeamMode(r8.mGameInfo) == false) goto L7;
        ((j) getServiceManager().U(j.class)).I0().Hp(r8.mGameInfo.getGid(), r8.mPkId, r8.mTargetUid, null);
        return;
    L7:
        IMGameCancelReqBean r1 = IMGameCancelReqBean.newBuilder().pkId(r8.mPkId).target_uid(r8.mTargetUid).build();
        ((j) getServiceManager().U(j.class)).yn().Ic(r1, r8.mGameInfo.getGid(), null);
    }

    @Override // com.yy.hiyo.game.service.j
    public void Ct(long r8) {
        com.yy.base.logger.m.l("GameInviteController", "cancelSendInvite targetUid=%d", new Object[]{Long.valueOf(r8)});
        ArrayList r9 = (ArrayList) ((j) getServiceManager().U(j.class)).yw(com.yy.appbase.account.b.n(), r8);
        if (r9.size() != 0) goto L5;
        return;
    L5:
        Iterator r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L14;
        GameInviteData r11 = (GameInviteData) r10.next();
        if (r11.mState != 1) goto L7;
        com.yy.base.logger.m.l("GameInviteController", "cancelSendGameInvite gameId=%s, pkId=%s", new Object[]{r11.mGameInfo.getGid(), r11.mPkId});
        if (((j) getServiceManager().U(j.class)).Ei(r11.mPkId) == false) goto L13;
        ((j) getServiceManager().U(j.class)).KD(r11.mPkId);
    L13:
        tO(r11);
        goto L7
    }

    @Override // com.yy.hiyo.game.service.j
    public void DI(String r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.game.service.j
    public void DL(h.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.i.contains(r2) == true) goto L8;
        this.i.add(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.j
    public boolean Ei(String r4) {
        boolean r0 = this.j.i(r4);
        com.yy.base.logger.m.l("GameInviteController", "isGameInviteExist pkId=%s, isExist=%s", new Object[]{r4, Boolean.valueOf(r0)});
        return r0;
    }

    @Override // com.yy.hiyo.game.service.j
    public void Hk(h.a r2) {
        if (r2 == null) goto L5;
        this.i.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.j
    public s I0() {
        if (this.b != null) goto L6;
        this.b = ((y) getServiceManager().U(y.class)).I0();
    L6:
        return this.b;
    }

    @Override // com.yy.hiyo.game.service.j
    public void IM(String r2, long r3, @NonNull String r5, @Nullable com.yy.hiyo.game.service.callback.j r6) {
        if (Ei(r2) == false) goto L6;
        IMGameCancelReqBean r4 = IMGameCancelReqBean.newBuilder().pkId(r2).target_uid(r3).build();
        yn().Ic(r4, r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.j
    public void KD(String r4) {
        com.yy.base.logger.m.l("GameInviteController", "removeGameInvite pkId=%s", new Object[]{r4});
        this.j.j(r4);
    }

    @Override // com.yy.hiyo.game.service.j
    public void KN(com.yy.hiyo.game.service.callback.d r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.h.contains(r2) == true) goto L8;
        this.h.add(r2);
        return;
    }

    @Override // com.yy.game.gameinvite.b.InterfaceC0867b
    public void UA(GameInviteData r10) {
        if (r10 == null) goto L14;
        Iterator<com.yy.hiyo.game.service.callback.d> r0 = this.h.iterator();
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().YE(r10);
        goto L5
    L8:
        if (r10.mState == 2) goto L10;
        return;
    L10:
        if (r10.fromType != GameProDef.IM_PK_REQ) goto L16;
        r10.mGameInfo.setPrecipitationSource(3);
        vO(1, true, true, r10.mTargetUid, r10.mGameInfo.getGid());
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.game.service.j
    public com.yy.hiyo.game.service.k Ya() {
        if (this.d != null) goto L6;
        this.d = new c(this.f);
    L6:
        return this.d;
    }

    @Override // com.yy.hiyo.game.service.j
    public void ZF(GameInfo r16, long r17, long r19, String r21, int r22, long r23, int r25, boolean r26) {
        com.yy.base.logger.m.l("GameInviteController", "addGameInvite selfUid=%d, targetUid=%d, pkId=%s", new Object[]{Long.valueOf(r17), Long.valueOf(r19), r21});
        this.j.c(r16, r17, r19, r21, r22, r23, r25, r26, 1);
    }

    @Override // com.yy.hiyo.game.service.j
    public void ck(h r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.g.contains(r2) == true) goto L8;
        this.g.add(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.j
    public u gl() {
        if (this.c != null) goto L6;
        this.c = new d(this.f);
    L6:
        return this.c;
    }

    @Override // com.yy.hiyo.game.service.j
    public String h3() {
        return this.k;
    }

    @Override // com.yy.hiyo.game.service.j
    public void ii(long r3, String r5, String r6) {
        ConcurrentLinkedQueue<h.a> r0 = this.i;
        if (r0 == null) goto L8;
        Iterator<h.a> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().a(r3, r5, r6);
        goto L6
    L10:
        return;
    }

    @Override // com.yy.hiyo.game.service.j
    public void qb(GameInfo r15, long r16, String r18, String r19, int r20, long r21) {
        com.yy.base.logger.m.l("GameInviteController", "addGameInvite selfUid=%d, targetUid=%d, pkId=%s", new Object[]{Long.valueOf(r16), r19});
        this.j.e(r15, r16, r19, r20, r21, 0, false, r18, 1);
    }

    @Override // com.yy.hiyo.game.service.j
    public void tz(h r2) {
        if (r2 == null) goto L5;
        this.g.remove(r2);
        return;
    }

    public ArrayList<GameInviteData> uO(long r4, long r6) {
        com.yy.base.logger.m.l("GameInviteController", "getInviteList selfUid=%d, targetUid=%d", new Object[]{Long.valueOf(r4), Long.valueOf(r6)});
        return this.j.g(r4, r6);
    }

    public void vO(int r9, boolean r10, boolean r11, long r12, String r14) {
        if (((i) getServiceManager().U(i.class)) != null) goto L5;
        return;
    L5:
        GameInfo r7 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r14);
        if (r7 != null) goto L9;
        return;
    L9:
        if (((g0) getServiceManager().U(g0.class)) != null) goto L11;
        return;
    L11:
        ((g0) getServiceManager().U(g0.class)).EB(r12, new C0866a(this, r9, r10, r11, r7));
    }

    @Override // com.yy.hiyo.game.service.j
    public void vx(com.yy.hiyo.game.service.callback.d r2) {
        if (r2 == null) goto L5;
        this.h.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.j
    public w yn() {
        if (this.a != null) goto L6;
        this.a = new f(this.f);
    L6:
        return this.a;
    }

    @Override // com.yy.hiyo.game.service.j
    public /* bridge */ /* synthetic */ List yw(long r1, long r3) {
        return uO(r1, r3);
    }
}
