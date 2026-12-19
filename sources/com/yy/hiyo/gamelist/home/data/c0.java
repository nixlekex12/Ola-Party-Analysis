package com.yy.hiyo.gamelist.home.data;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.rec.srv.home.GetIMGameListReq;
import net.ihago.rec.srv.home.GetIMGameListRes;

/* JADX INFO: loaded from: classes8.dex */
public class c0 {
    private final List<GameInfo> a;
    private List<String> b;

    public c0() {
        this.a = new ArrayList();
    }

    public static /* synthetic */ Unit a(GetIMGameListRes r0, Long r1, String r2) {
        return e(r0, r1, r2);
    }

    public static /* synthetic */ Unit b(c0 r0, u r1, GetIMGameListRes r2) {
        return r0.d(r1, r2);
    }

    private /* synthetic */ Unit d(u r4, GetIMGameListRes r5) {
        com.yy.base.logger.m.l("ImGameRequest", "onResponse success, sideList: %d, topList: %d", new Object[]{Integer.valueOf(com.yy.base.utils.r.t(r5.Sides)), Integer.valueOf(com.yy.base.utils.r.t(r5.Tops))});
        List<String> r6 = r5.Sides;
        this.b = r6;
        f(r4, r6);
        return null;
    }

    private static /* synthetic */ Unit e(GetIMGameListRes r1, Long r2, String r3) {
        com.yy.base.logger.m.d("ImGameRequest", "onError code: %d, reason: %s", new Object[]{r2, r3});
        return null;
    }

    private void f(u r3, List<String> r4) {
        if (ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class) != null) goto L5;
        return;
    L5:
        this.a.clear();
        Iterator<String> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L13;
        String r0 = r5.next();
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r0);
        if (r1 == null) goto L7;
        if (r1.isHide() == true) goto L7;
        this.a.add(r1);
        goto L7
    L13:
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class)).updateImGameInfo(this.a);
    }

    public void c(u r3) {
        if (r3 != null) goto L6;
        com.yy.base.logger.m.l("ImGameRequest", "checkServiceFinish homeData is null", new Object[0]);
        return;
    L6:
        if (com.yy.base.utils.r.f(this.a) == true) goto L8;
        return;
    L8:
        if (com.yy.base.utils.r.f(this.b) == true) goto L10;
        f(r3, this.b);
        return;
    L10:
        g(r3);
    }

    public void g(final u r3) {
        if (r3 != null) goto L5;
        com.yy.base.logger.m.l("ImGameRequest", "requestImGameList homeData is null", new Object[0]);
        return;
    L5:
        GetIMGameListReq r0 = new GetIMGameListReq.Builder().build();
        ((net.ihago.rec.srv.home.a) p0.a(net.ihago.rec.srv.home.a.class)).f(r0).a().a(new a0(this, r3)).a(new b0());
    }
}
