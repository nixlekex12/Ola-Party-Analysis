package com.yy.hiyo.module.hagoactivity;

import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.service.h0;
import com.yy.appbase.web.h;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.game.service.protocol.d;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class b extends k {
    com.yy.hiyo.game.service.protocol.a a;
    d b;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r1, int r2) {
            super.onGameExited(r1, r2);
            GameModel r3 = r1.buildGameModel();
            b.vO(this.a, r3);
            b.wO(this.a, r3);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(j r2) {
            super.onPreloadGame(r2);
            GameModel r3 = r2.buildGameModel();
            b.tO(this.a, r3);
            b.uO(this.a, r3);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.hagoactivity.b$b, reason: collision with other inner class name */
    class C2114b implements d {
        final /* synthetic */ b a;

        C2114b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r2, i r3, int r4) {
            if (r4 != 2) goto L6;
            b.xO(this.a, r3.n(r2));
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r1, i r2) {
        }
    }

    public b(m r3) {
        super(r3);
        this.a = new a(this);
        this.b = new C2114b(this);
        ((f) getServiceManager().U(f.class)).registerGameLifecycle(this.a);
        ((f) getServiceManager().U(f.class)).sx(this.b);
    }

    private void AO(GameModel r2) {
        if (com.yy.hiyo.module.hagoactivity.a.b(r2) == false) goto L6;
        ((h0) getServiceManager().U(h0.class)).loadPureJs("callWebviewMethod('onStartGame')");
        return;
    }

    private void BO(GameModel r6) {
        if (com.yy.hiyo.module.hagoactivity.a.b(r6) == false) goto L10;
        String r0 = r6.getRoomid();
        String r1 = r6.getGameResult();
        if (r6.getGameInfo() == null) goto L7;
        String r7 = r6.getGameInfo().getGid();
    L8:
        BaseJsParam r8 = BaseJsParam.builder().put("gameId", r7).put("roomId", r0).put("result", r1).build();
        ((h0) getServiceManager().U(h0.class)).Ih("", h.c, r8.toJson());
        return;
    L7:
        r7 = "";
        goto L8
    }

    private void CO(GameModel r4) {
        if (com.yy.hiyo.module.hagoactivity.a.b(r4) == false) goto L8;
        GameInfo r5 = r4.getGameInfo();
        if (r5 == null) goto L9;
        BaseJsParam r6 = BaseJsParam.builder().put("gameId", r5.getGid()).build();
        ((h0) getServiceManager().U(h0.class)).Ih("", h.b, r6.toJson());
        return;
    L9:
        return;
    }

    static /* synthetic */ void tO(b r0, GameModel r1) {
        r0.CO(r1);
    }

    static /* synthetic */ void uO(b r0, GameModel r1) {
        r0.AO(r1);
    }

    static /* synthetic */ void vO(b r0, GameModel r1) {
        r0.BO(r1);
    }

    static /* synthetic */ void wO(b r0, GameModel r1) {
        r0.zO(r1);
    }

    static /* synthetic */ void xO(b r0, GameModel r1) {
        r0.yO(r1);
    }

    private void yO(GameModel r4) {
        if (com.yy.hiyo.module.hagoactivity.a.b(r4) == false) goto L8;
        ((h0) getServiceManager().U(h0.class)).loadPureJs("callWebviewMethod('onCancelMatch')");
        GameInfo r5 = r4.getGameInfo();
        if (r5 == null) goto L9;
        BaseJsParam.DataBuilder r6 = BaseJsParam.builder().put("gameId", r5.getGid());
        ((h0) getServiceManager().U(h0.class)).Ih("", h.d, r6.jsonData());
        return;
    L9:
        return;
    }

    private void zO(GameModel r4) {
        if (com.yy.hiyo.module.hagoactivity.a.b(r4) == false) goto L6;
        ((h0) getServiceManager().U(h0.class)).loadPureJs(p1.p("callWebviewMethod('showOutcomePage', '%s', '%b')", new Object[]{r4.getRoomid(), Boolean.valueOf(TextUtils.isEmpty(r4.getGameResult()))}));
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r1 = r4.arg1;
        if (r1 != com.yy.hiyo.game.a.C1819a.a) goto L10;
        return Boolean.valueOf(com.yy.hiyo.module.hagoactivity.a.b((GameModel) r4.obj));
    L10:
        if (r1 == com.yy.hiyo.game.a.C1819a.b) goto L12;
        return null;
    L12:
        return com.yy.hiyo.module.hagoactivity.a.a((GameModel) r4.obj);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r1) {
        super.notify(r1);
    }
}
