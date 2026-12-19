package com.yy.hiyo.gamelist.home.presenter;

import androidx.annotation.Nullable;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.gamelist.home.data.HomeMainModelCenter;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b extends k {
    public boolean a;
    private long b;
    private com.yy.hiyo.game.service.protocol.a c;
    private long d;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r3, int r4) {
            super.onGameExited(r3, r4);
            this.a.zO(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.b$b, reason: collision with other inner class name */
    class C1910b implements com.yy.hiyo.gamelist.base.listener.a<com.yy.hiyo.gamelist.base.bean.d> {
        final /* synthetic */ b a;

        C1910b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.base.listener.a
        public void onHomeDataChanged(@Nullable List<? extends com.yy.hiyo.gamelist.base.bean.d> r3, boolean r4) {
            b.uO(this.a, System.currentTimeMillis());
        }
    }

    public b(m r3) {
        super(r3);
        this.c = new a(this);
        this.d = 0;
        HomeMainModelCenter.INSTANCE.addHomeDataListener(new C1910b(this), true);
    }

    public static /* synthetic */ void tO(b r0, f r1) {
        r0.wO(r1);
    }

    static /* synthetic */ long uO(b r0, long r1) {
        r0.b = r1;
        return r1;
    }

    private /* synthetic */ void wO(f r2) {
        r2.registerGameLifecycle(this.c);
    }

    public void vO() {
        getServiceManager().d(f.class, new com.yy.hiyo.gamelist.home.presenter.a(this));
    }

    public void xO() {
        long r0 = System.currentTimeMillis();
        this.d = r0;
        com.yy.base.logger.m.l("GameExtController", "mHomePageHideTime=%s", new Object[]{Long.valueOf(r0)});
    }

    public void yO() {
        long r0 = System.currentTimeMillis();
        com.yy.base.logger.m.l("GameExtController", "now=%s, mHomePageHideTime=%s, mLastRefreshTime=%s", new Object[]{Long.valueOf(r0), Long.valueOf(this.d), Long.valueOf(this.b)});
        long r2 = this.b;
        if (r2 > 0) goto L5;
        return;
    L5:
        if ((r0 - this.d) >= 180000) goto L7;
        return;
    L7:
        if ((r0 - r2) < 180000) goto L12;
        this.a = true;
        return;
    }

    public void zO(long r4) {
        if (this.a == false) goto L5;
        return;
    L5:
        if ((r4 - this.b) < 300000) goto L9;
        this.a = true;
        return;
    }
}
