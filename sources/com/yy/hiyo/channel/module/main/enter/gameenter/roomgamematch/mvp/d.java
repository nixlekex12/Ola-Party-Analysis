package com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.j;
import com.yy.hiyo.proto.r;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class d implements j.a {
    private c a;
    private com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.c b;
    private com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.service.a c;
    private c0 d;

    class a implements com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp.b<String, Integer, Integer> {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp.b
        public /* bridge */ /* synthetic */ void a(String r1) {
            b(r1);
        }

        public void b(String r1) {
            this.a.d();
        }
    }

    class b implements t {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.size() <= 0) goto L12;
            UserInfoKS r3 = r2.get(0);
            if (r3 != null) goto L8;
            return;
        L8:
            if (d.a(this.a) == null) goto L14;
            d.a(this.a).setUserData(r3);
            return;
        L14:
            return;
        }
    }

    public d(c0 r3) {
        this.a = new com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp.a();
        com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.service.a r0 = new com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.service.a();
        this.c = r0;
        r0.a(this);
        r.o().B(this.c);
        this.d = r3;
    }

    static /* synthetic */ com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.c a(d r0) {
        return r0.b;
    }

    public void b() {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void c() {
        this.a = null;
        this.b = null;
        r.o().S(this.c);
        this.c = null;
    }

    public void d() {
        ToastUtils.l(g.b, R.string.tips_match_failure);
        Message r0 = new Message();
        r0.what = com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.b;
        v.r().v(r0);
    }

    public void e() {
        ((g0) this.d.U(g0.class)).EB(com.yy.appbase.account.b.n(), new b(this));
    }

    public void f(GameInfo r2) {
        com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.setGameData(r2);
        return;
    }

    public void g(View r1) {
        this.b = (com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.c) r1;
    }

    public void h(GameInfo r3, Bundle r4) {
        c r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.b(r3, r4, new a(this));
    }

    @Override // com.yy.hiyo.mvp.base.j.a
    public void h0(Object r3) {
        m.l("RoomGameMatchPresenter", "onHandleNotify", new Object[0]);
    }
}
