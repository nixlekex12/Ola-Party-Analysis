package com.yy.game.gamemodule.simplegame.single.list;

import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameExcitInfo;
import com.yy.game.gamemodule.simplegame.single.list.widget.SingleGameFloatingView;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends k {
    private SingleGameFloatingView a;
    private SingleGameExcitInfo b;
    private boolean c;
    private int d;
    private int f;
    private boolean g;
    private String h;
    private u.i i;
    private com.yy.hiyo.game.service.protocol.a j;

    class a extends u.i {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.tO(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.list.b$b, reason: collision with other inner class name */
    class C0920b implements t {
        final /* synthetic */ List a;
        final /* synthetic */ b b;

        C0920b(b r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            m.l("SingleGameController", "get user info onError: " + r3 + ", code " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r4) {
            m.l("SingleGameController", "get user info onUISuccess userInfo: " + r4, new Object[0]);
            if (r4 == null) goto L19;
            Iterator<UserInfoKS> r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L10;
            String r0 = r5.next().avatar;
            if (p1.G(r0) == false) goto L6;
            this.a.add(r0);
            goto L6
        L10:
            b.uO(this.b);
            if (b.vO(this.b) == null) goto L20;
            b.vO(this.b).setSurpassedFriendAvatar(this.a);
            return;
        L20:
            return;
        }
    }

    class c implements INetRespCallback<SingleGameExcitInfo> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r1, Exception r2, int r3) {
            m.d("SingleGameController", "[requestSingleGameExcitationInfo] onError exception: %s", new Object[]{r2.getMessage()});
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<SingleGameExcitInfo> r2, int r3) {
            m.o();
            if (r2 != null) goto L5;
        L12:
            m.d("SingleGameController", "sorry,have not got anything from server.", new Object[0]);
            return;
        L5:
            if (r2.isSuccess() == false) goto L12;
            if (r2.data == null) goto L12;
            if (m.o() == true) goto L11;
            m.o();
        L11:
            b.xO(this.a, new SingleGameExcitInfo());
            SingleGameExcitInfo r4 = b.wO(this.a);
            r4.overFriends = r2.data.overFriends;
            SingleGameExcitInfo r5 = b.wO(this.a);
            r5.ranks = r2.data.ranks;
            SingleGameExcitInfo r6 = b.wO(this.a);
            r6.toRank = r2.data.toRank;
            SingleGameExcitInfo r7 = b.wO(this.a);
            r7.overPeoples = r2.data.overPeoples;
            SingleGameExcitInfo r8 = b.wO(this.a);
            r8.actReward = r2.data.actReward;
            b r9 = this.a;
            b.yO(r9, b.wO(r9));
        }
    }

    class d extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r3, int r4) {
            super.onGameExited(r3, r4);
            m.l("SingleGameController", "[SingleGameFloatingController] game pk finish or game room destroyed,remove floatingView", new Object[0]);
            b.zO(this.a, true);
            b.AO(this.a, 0);
            b.BO(this.a, 0);
            b.tO(this.a);
            u.Y(b.CO(this.a));
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameFinish(j r4, int r5) {
            super.onPlayGameFinish(r4, r5);
            if (r5 != 1) goto L5;
        L6:
            m.l("SingleGameController", "[SingleGameFloatingController] game pk finish or game room destroyed,remove floatingView", new Object[0]);
            b.zO(this.a, true);
            b.AO(this.a, 0);
            b.BO(this.a, 0);
            b.tO(this.a);
            u.Y(b.CO(this.a));
            return;
        L5:
            if (r5 == 2) goto L6;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(j r4) {
            super.onPlayGameStart(r4);
            m.l("SingleGameController", "[SingleGameFloatingController] game start", new Object[0]);
            b.zO(this.a, false);
        }
    }

    public b(com.yy.framework.core.m r2) {
        super(r2);
        this.i = new a(this);
        this.j = new d(this);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.j);
    }

    static /* synthetic */ int AO(b r0, int r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ int BO(b r0, int r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ u.i CO(b r0) {
        return r0.i;
    }

    private void DO() {
        SingleGameFloatingView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.g == true) goto L10;
        this.mWindowMgr.a(r0);
        this.a.hc();
        this.g = true;
        ((com.yy.hiyo.game.service.e) getServiceManager().U(com.yy.hiyo.game.service.e.class)).play("singleGameExcitationShow");
        u.X(this.i, 5000);
        GO();
        return;
    }

    private void EO(List<Long> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        g0 r0 = (g0) getServiceManager().U(g0.class);
        if (r0 != null) goto L7;
        return;
    L7:
        r0.O6(r4, new C0920b(this, new ArrayList(4)));
    }

    private void FO() {
        SingleGameFloatingView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mWindowMgr == null) goto L9;
        r0.jc();
        this.mWindowMgr.t(this.a);
        ((com.yy.hiyo.game.service.e) getServiceManager().U(com.yy.hiyo.game.service.e.class)).ra("singleGameExcitationShow");
        this.g = false;
        this.a = null;
        return;
    }

    private void GO() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("gid", this.h).p("function_id", "show_float_layer").p("page_id", "3").p("token", ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode()));
    }

    private void IO(SingleGameExcitInfo r7) {
        if (getCurrentWindow() != null) goto L5;
        return;
    L5:
        if (this.g == true) goto L45;
        int r0 = getCurrentWindow().getWindowType();
        int r2 = 0;
        m.l("SingleGameController", "current window type is: " + r0, new Object[0]);
        if (r0 != 102) goto L11;
        return;
    L11:
        if (r0 != 103) goto L42;
        if (r7 != null) goto L14;
        return;
    L14:
        List<Long> r1 = r7.overFriends;
        if (r1 == null) goto L21;
        int r3 = r1.size();
        if (r3 <= 0) goto L21;
        if (this.d == r3) goto L21;
        this.d = r3;
    L22:
        int r4 = r7.ranks;
        if (r4 > 0) goto L25;
    L28:
        int r8 = r7.overPeoples;
        if (r8 <= 0) goto L32;
        if (r2 != (-1)) goto L32;
        r2 = 2;
        r3 = r8;
    L32:
        if (r2 == (-1)) goto L43;
        if (r3 == 0) goto L46;
        SingleGameFloatingView r9 = new SingleGameFloatingView(this.mContext);
        this.a = r9;
        r9.lc(r2, r3);
        if (r2 != 0) goto L39;
        if (r1 == null) goto L39;
        EO(r1);
        return;
    L39:
        DO();
        return;
    L46:
        return;
    L43:
        return;
    L25:
        if (this.f == r4) goto L28;
        if (r2 != (-1)) goto L28;
        r2 = 1;
        this.f = r4;
        r3 = r4;
    L21:
        r2 = -1;
        r3 = 0;
        goto L22
    L42:
        return;
    }

    static /* synthetic */ void tO(b r0) {
        r0.FO();
    }

    static /* synthetic */ void uO(b r0) {
        r0.DO();
    }

    static /* synthetic */ SingleGameFloatingView vO(b r0) {
        return r0.a;
    }

    static /* synthetic */ SingleGameExcitInfo wO(b r0) {
        return r0.b;
    }

    static /* synthetic */ SingleGameExcitInfo xO(b r0, SingleGameExcitInfo r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void yO(b r0, SingleGameExcitInfo r1) {
        r0.IO(r1);
    }

    static /* synthetic */ boolean zO(b r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    public void HO(String r4, String r5) {
        m.o();
        if (p1.E(r4) == false) goto L5;
        return;
    L5:
        if (p1.E(r5) == true) goto L10;
        HashMap r0 = new HashMap(2);
        r0.put("gameId", r4);
        r0.put("result", r5);
        this.h = r4;
        HttpUtil.httpReq(UriProvider.a1(), r0, 2, new c(this));
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r4) {
        if (r4.a != GameNotificationDef.SINGLE_GAME_SHOW_TOAST_VIEW) goto L13;
        m.l("SingleGameController", "[SingleGameFloatingController] single game show toast view, notify id: " + r4.a, new Object[0]);
        if (this.c == false) goto L7;
        return;
    L7:
        GameInfo r0 = ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).qw();
        if (r0 == null) goto L10;
        String r1 = r0.getGid();
    L11:
        HO(r1, (String) r4.b);
        return;
    L10:
        r1 = "";
        goto L11
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
