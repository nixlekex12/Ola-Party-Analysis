package com.yy.hiyo.gamelist.home.adapter.item.discovery;

import android.view.View;
import com.yy.base.env.l;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;

/* JADX INFO: loaded from: classes8.dex */
public class e extends com.yy.hiyo.gamelist.home.adapter.item.discovery.a<DiscoveryItemData> {
    private com.yy.hiyo.mixmodule.base.discover.a x;
    private Runnable y;

    class a implements Runnable {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.o();
            e.U(this.a);
        }
    }

    static {
    }

    public e(View r1, com.yy.hiyo.mixmodule.base.discover.a r2) {
        super(r1);
        this.y = new a(this);
        this.x = r2;
    }

    static /* synthetic */ void U(e r0) {
        r0.V();
    }

    private void V() {
        if (l.Q() != 0) goto L5;
    L6:
        int r0 = d1.l("key_count_home_discover", 0);
        long r2 = d1.n("key_time_home_discover", 0);
        if (r0 < 3) goto L9;
        return;
    L9:
        if ((System.currentTimeMillis() - r2) <= 172800000) goto L14;
        O();
        d1.x("key_time_home_discover", System.currentTimeMillis());
        d1.w("key_count_home_discover", r0 + 1);
        return;
    L14:
        return;
    L5:
        if ((System.currentTimeMillis() - l.Q()) > 86400000) goto L6;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        W((DiscoveryItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void D(AItemData r1) {
        X((DiscoveryItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.a, com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        if (com.yy.appbase.ui.utils.a.b() == false) goto L6;
        u.Z(this.y);
        u.W(this.y);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.a, com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        if (com.yy.appbase.ui.utils.a.b() == false) goto L6;
        u.Z(this.y);
        return;
    }

    public void W(DiscoveryItemData r4) {
        super.A(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r.e(r4.bgColor) == false) goto L7;
    L9:
        g.P(this.f, r4.bgRes);
    L10:
        this.g.setText(r4.title);
        return;
    L7:
        if (r.e(r4.bgImgUrl) == true) goto L9;
        this.f.setLoadingColor(i.c(r4.bgColor));
        g.Q(this.f, r4.bgImgUrl + com.yy.hiyo.gamelist.home.adapter.item.discovery.a.w);
        goto L10
    }

    protected void X(DiscoveryItemData r2) {
        super.D(r2);
        if (r2 == null) goto L6;
        S(r2.rotateIconInfos, true);
        return;
    }
}
