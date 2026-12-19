package com.yy.hiyo.gamelist.home.adapter.item.discovery;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleSource;
import com.yy.hiyo.bbs.base.service.f;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.m;
import com.yy.hiyo.x2c.X2CUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class d extends com.yy.hiyo.gamelist.home.adapter.item.a<e> implements com.yy.hiyo.mixmodule.base.discover.a, t {
    private e a;

    @Nullable
    private com.yy.base.callback.a<DiscoveryItemData> b;
    private final com.yy.base.event.kvo.helper.a c;

    class a extends e {
        final /* synthetic */ d z;

        a(d r1, View r2, com.yy.hiyo.mixmodule.base.discover.a r3) {
            this.z = r1;
            super(r2, r3);
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.b
        protected /* bridge */ /* synthetic */ void C(AItemData r1) {
            Y((DiscoveryItemData) r1);
        }

        protected void Y(DiscoveryItemData r2) {
            if (d.j(this.z) == null) goto L5;
            d.j(this.z).onResponse(r2);
            return;
        L5:
            super.C(r2);
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.k(this.a);
        }
    }

    public d() {
        this.c = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void h(d r0, f r1) {
        r0.m(r1);
    }

    public static /* synthetic */ void i(f r0) {
        n(r0);
    }

    static /* synthetic */ com.yy.base.callback.a j(d r0) {
        return r0.b;
    }

    static /* synthetic */ void k(d r0) {
        r0.p();
    }

    private List<com.yy.hiyo.mixmodule.base.discover.b> l(List<com.yy.hiyo.bbs.base.bean.c> r6) {
        if (r.f(r6) == false) goto L6;
        ArrayList r7 = new ArrayList(4);
        com.yy.hiyo.mixmodule.base.discover.b r0 = new com.yy.hiyo.mixmodule.base.discover.b();
        r0.b = "http://o-id.ihago.net/user_avatar/icon_1010836492";
        r0.a = 101083649;
        r7.add(r0);
        com.yy.hiyo.mixmodule.base.discover.b r1 = new com.yy.hiyo.mixmodule.base.discover.b();
        r1.b = "http://o-id.ihago.net/user_avatar/101094552_1526222569262.jpg";
        r1.a = 101094552;
        r7.add(r1);
        com.yy.hiyo.mixmodule.base.discover.b r2 = new com.yy.hiyo.mixmodule.base.discover.b();
        r2.b = "https://o-id.ihago.net/user_avatar/icon_1011453002";
        r2.a = 101145300;
        r7.add(r2);
        com.yy.hiyo.mixmodule.base.discover.b r3 = new com.yy.hiyo.mixmodule.base.discover.b();
        r3.b = "https://o-id.ihago.net/user_avatar/101176920_1526817474237.jpg";
        r3.a = 101176920;
        r7.add(r3);
        return r7;
    L6:
        ArrayList r4 = new ArrayList(r6.size());
        Iterator<com.yy.hiyo.bbs.base.bean.c> r8 = r6.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        com.yy.hiyo.bbs.base.bean.c r5 = r8.next();
        com.yy.hiyo.mixmodule.base.discover.b r9 = new com.yy.hiyo.mixmodule.base.discover.b();
        r9.b = r5.h().avatar;
        r9.a = r5.h().uid;
        r4.add(r9);
        goto L8
    L10:
        return r4;
    }

    private /* synthetic */ void m(f r2) {
        if (r2 == null) goto L5;
        this.c.d(r2.M());
        return;
    }

    private static /* synthetic */ void n(f r2) {
        if (r2 == null) goto L5;
        r2.ya(DiscoverPeopleSource.HOME_DISCOVER, null, null);
        return;
    }

    private void p() {
        ServiceManagerProxy.c().d(f.class, new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.mixmodule.base.discover.a
    public void e(List<com.yy.hiyo.mixmodule.base.discover.b> r1, boolean r2) {
        if (r1 == null) goto L9;
        e r3 = this.a;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.w() == 0) goto L11;
        ((DiscoveryItemData) this.a.w()).rotateIconInfos = r1;
        ((DiscoveryItemData) this.a.w()).notifyItemDataChange();
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return o(r1, r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r5) {
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.q) goto L8;
        if (g.q == false) goto L14;
        u.W(new b(this));
        return;
    L14:
        return;
    L8:
        if (r6 == com.yy.framework.core.e.j) goto L10;
        return;
    L10:
        if (com.yy.appbase.account.b.n() > 0) goto L12;
        return;
    L12:
        p();
    }

    public e o(@NonNull ViewGroup r5, int r6) {
        this.a = new a(this, X2CUtils.inflate(r5.getContext(), R.layout.layout_rotate_view_new, r5, false), this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.j, this);
        ServiceManagerProxy.c().d(f.class, new com.yy.hiyo.gamelist.home.adapter.item.discovery.b(this));
        AccountInfo r7 = m.q().n();
        if (com.yy.appbase.account.b.n() <= 0) goto L10;
        if (p1.E(r7.token) == true) goto L10;
        if (g.q == false) goto L10;
        p();
    L10:
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "homeDiscoverPeopleList", sourceClass = DiscoverPeopleModuleData.class)
    public void onDiscoverPeopleUpdate(com.yy.base.event.kvo.b r6) {
        if (r6.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r7 == null) goto L9;
        com.yy.base.logger.m.l("DiscoveryItemPresenter", "getData %s", new Object[]{Integer.valueOf(r7.size())});
    L9:
        if (r.f(r7) == false) goto L17;
        e r8 = this.a;
        if (r8 != null) goto L13;
        return;
    L13:
        if (r8.w() != 0) goto L15;
        return;
    L15:
        if (r.f(((DiscoveryItemData) this.a.w()).rotateIconInfos) == false) goto L21;
        e(l(Collections.emptyList()), false);
        return;
    L21:
        return;
    L17:
        e(l(r7), true);
    }
}
