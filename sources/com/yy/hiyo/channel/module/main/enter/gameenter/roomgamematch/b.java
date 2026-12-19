package com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch;

import android.os.Message;
import com.yy.base.logger.m;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp.d;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes7.dex */
public class b extends l {
    private RoomGameMatchWindow a;
    private d b;

    class a implements c.d {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.c.d
        public void a() {
            m.l("RoomGameMatchController", "onExitRoomGame", new Object[0]);
            b.tO(this.a);
        }
    }

    public b(com.yy.framework.core.m r1) {
        super(r1);
    }

    static /* synthetic */ void tO(b r0) {
        r0.vO();
    }

    private void uO(Message r4) {
        m.l("RoomGameMatchController", "enterMatchGamePage", new Object[0]);
        ((t) getServiceManager().U(t.class)).P();
        RoomGameMatchWindow r0 = (RoomGameMatchWindow) yO();
        this.a = r0;
        r0.getRoomGameMatchPage().setUICallBack(new a(this));
        Object r1 = r4.obj;
        if ((r1 instanceof GameInfo) == false) goto L5;
        GameInfo r2 = (GameInfo) r1;
        d r3 = xO();
        this.b = r3;
        r3.g(this.a.getRoomGameMatchPage());
        this.b.f(r2);
        this.b.e();
        this.b.h(r2, r4.getData());
    L5:
        this.mWindowMgr.r(this.a, true);
    }

    private void vO() {
        RoomGameMatchWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    private void wO() {
        RoomGameMatchWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        return;
    }

    private d xO() {
        d r0 = this.b;
        if (r0 != null) goto L6;
        d r1 = new d(getServiceManager());
        this.b = r1;
        return r1;
    L6:
        return r0;
    }

    private DefaultWindow yO() {
        RoomGameMatchWindow r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new RoomGameMatchWindow(this.mContext, this, "RoomGameMatchWindow");
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        int r0 = r4.what;
        if (r0 != com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.a) goto L6;
        uO(r4);
        return;
    L6:
        if (r0 != com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.b) goto L10;
        m.l("RoomGameMatchController", "exitRoomGameMatch", new Object[0]);
    L8:
        vO();
        return;
    L10:
        if (r0 != com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.c) goto L13;
        m.l("RoomGameMatchController", "exitRoomGameMatchNOAnim", new Object[0]);
        wO();
        return;
    L13:
        if (r0 != com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.d) goto L20;
        m.l("RoomGameMatchController", "cancelMatch", new Object[0]);
        d r5 = this.b;
        if (r5 == null) goto L8;
        r5.b();
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r1) {
        super.notify(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r4) {
        super.onWindowDetach(r4);
        m.l("RoomGameMatchController", "onWindowDetach", new Object[0]);
        this.a = null;
        if (this.b == null) goto L6;
        m.l("RoomGameMatchController", "presenter cancel", new Object[0]);
        this.b.b();
        this.b.c();
        this.b = null;
        return;
    }
}
