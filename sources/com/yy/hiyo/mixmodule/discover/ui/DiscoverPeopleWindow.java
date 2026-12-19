package com.yy.hiyo.mixmodule.discover.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.j;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class DiscoverPeopleWindow extends DefaultWindow {
    private com.yy.hiyo.mixmodule.discover.d a;
    private View b;
    private SimpleTitleBar c;
    private RecyclerView d;
    private CommonStatusLayout f;
    private SmartRefreshLayout g;
    private com.yy.hiyo.mixmodule.discover.ui.d h;
    private com.yy.appbase.animation.c i;
    private com.yy.hiyo.mixmodule.discover.ui.e j;
    private int k;
    private com.yy.hiyo.mixmodule.discover.ui.c l;
    private boolean m;
    private boolean n;
    private View.OnClickListener o;
    private Runnable p;
    private Runnable q;

    class a implements com.yy.appbase.ui.widget.h.f {
        final /* synthetic */ DiscoverPeopleWindow a;

        a(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public /* synthetic */ void a() {
            j.b(this);
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public void b() {
            DiscoverPeopleWindow.Ac(this.a).GH();
            this.a.getBaseLayer().removeView(DiscoverPeopleWindow.Jc(this.a));
            DiscoverPeopleWindow.Kc(this.a, null);
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public void c(View r2) {
            RecyclerView.a0 r3 = DiscoverPeopleWindow.Ic(this.a).findContainingViewHolder(r2);
            if ((r3 instanceof com.yy.hiyo.mixmodule.discover.ui.viewholder.b) == false) goto L6;
            ((com.yy.hiyo.mixmodule.discover.ui.viewholder.b) r3).u();
            return;
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public /* synthetic */ void d() {
            j.c(this);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ DiscoverPeopleWindow a;

        b(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            DiscoverPeopleWindow.uc(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ DiscoverPeopleWindow a;

        c(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DiscoverPeopleWindow.wc(this.a) == null) goto L6;
            DiscoverPeopleWindow.wc(this.a).showError();
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ DiscoverPeopleWindow a;

        d(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DiscoverPeopleWindow.xc(this.a) == null) goto L6;
            DiscoverPeopleWindow.xc(this.a).w();
            return;
        }
    }

    class e implements com.yy.appbase.ui.widget.status.b {
        final /* synthetic */ DiscoverPeopleWindow a;

        e(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.status.b
        public void a(int r2) {
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
            return;
        L5:
            this.a.showLoading();
            if (DiscoverPeopleWindow.Ac(this.a) == null) goto L10;
            DiscoverPeopleWindow.Ac(this.a).Xy();
            return;
        }
    }

    class f implements com.scwang.smartrefresh.layout.listener.d {
        final /* synthetic */ DiscoverPeopleWindow a;

        f(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull com.scwang.smartrefresh.layout.api.i r3) {
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
            DiscoverPeopleWindow.xc(this.a).w();
            return;
        L6:
            if (DiscoverPeopleWindow.Ac(this.a) == null) goto L8;
            DiscoverPeopleWindow.Ac(this.a).i();
        L8:
            u.X(DiscoverPeopleWindow.Bc(this.a), 5000);
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ DiscoverPeopleWindow a;

        g(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            DiscoverPeopleWindow.Ac(this.a).f();
        }
    }

    class h implements com.yy.hiyo.mixmodule.discover.f {
        final /* synthetic */ DiscoverPeopleWindow a;

        h(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.discover.f
        public void a(com.yy.hiyo.mixmodule.discover.bean.a r2) {
            if (DiscoverPeopleWindow.Ac(this.a) == null) goto L6;
            DiscoverPeopleWindow.Ac(this.a).Pv(r2);
            return;
        }
    }

    class i implements com.yy.hiyo.mixmodule.discover.ui.f {
        final /* synthetic */ DiscoverPeopleWindow a;

        i(DiscoverPeopleWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.discover.ui.f
        public void a(int r2) {
            if (r2 != DiscoverPeopleWindow.Cc(this.a)) goto L5;
            return;
        L5:
            DiscoverPeopleWindow.Ec(this.a, r2);
            if (DiscoverPeopleWindow.Ac(this.a) == null) goto L8;
            DiscoverPeopleWindow.Ac(this.a).gJ(r2);
        L8:
            DiscoverPeopleWindow.Fc(this.a, r2);
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L11;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
            return;
        L11:
            this.a.showLoading();
        }
    }

    public DiscoverPeopleWindow(Context r2, g0 r3, com.yy.hiyo.mixmodule.discover.d r4) {
        super(r2, r3, "DiscoverPeople");
        this.k = 2;
        this.m = true;
        this.n = true;
        this.o = new b(this);
        this.p = new c(this);
        this.q = new d(this);
        this.a = r4;
        createView(getContext(), getBaseLayer());
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.discover.d Ac(DiscoverPeopleWindow r0) {
        return r0.a;
    }

    static /* synthetic */ Runnable Bc(DiscoverPeopleWindow r0) {
        return r0.q;
    }

    static /* synthetic */ int Cc(DiscoverPeopleWindow r0) {
        return r0.k;
    }

    static /* synthetic */ int Ec(DiscoverPeopleWindow r0, int r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ void Fc(DiscoverPeopleWindow r0, int r1) {
        r0.Nc(r1);
    }

    static /* synthetic */ RecyclerView Ic(DiscoverPeopleWindow r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.discover.ui.c Jc(DiscoverPeopleWindow r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.discover.ui.c Kc(DiscoverPeopleWindow r0, com.yy.hiyo.mixmodule.discover.ui.c r1) {
        r0.l = r1;
        return r1;
    }

    private void Mc() {
        m.l("DiscoverPeopleWindow", "checkGuide mGuideView: %s", new Object[]{this.l});
        if (this.l == null) goto L5;
        return;
    L5:
        if (this.a.UK() == false) goto L9;
        this.a.LM(true);
        this.l = new com.yy.hiyo.mixmodule.discover.ui.c(getContext());
        getBaseLayer().addView(this.l, getBaseLayerLP());
        this.l.pc(this.d, new a(this));
        return;
    }

    private void Nc(int r3) {
        SimpleTitleBar r0 = this.c;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3 != 1) goto L9;
        int r4 = R.drawable.sex_man;
    L8:
        r0.D3(r4, this.o);
        return;
    L9:
        if (r3 != 0) goto L11;
        r4 = R.drawable.sex_woman;
        goto L8
    L11:
        r4 = R.drawable.sex_all;
        goto L8
    }

    private void Oc() {
        if (this.c != null) goto L6;
        return;
    L6:
        if (this.j != null) goto L9;
        com.yy.hiyo.mixmodule.discover.ui.e r0 = new com.yy.hiyo.mixmodule.discover.ui.e(getContext());
        this.j = r0;
        r0.g(new i(this));
    L9:
        if (this.j.isShowing() == true) goto L12;
        this.j.h(this.c, this.a.pq());
        return;
    }

    private void createView(Context r4, ViewGroup r5) {
        LayoutInflater.from(r4).inflate(R.layout.layout_discovery, r5, true);
        this.b = findViewById(R.id.root_view);
        this.c = (SimpleTitleBar) findViewById(R.id.discover_title_bar);
        this.d = (RecyclerView) findViewById(R.id.discover_recycler_view);
        this.f = (CommonStatusLayout) findViewById(R.id.status_layout);
        this.g = (SmartRefreshLayout) findViewById(R.id.refresh_layout);
        this.f.setRequestCallback(new e(this));
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        this.f.showNetworkError();
    L6:
        this.g.T(new f(this));
        this.c.setLeftTitle(x0.k(R.string.discover_title));
        this.c.C3(R.drawable.icon_nav_back, new g(this));
        this.k = this.a.pq();
        this.g.L(true);
        this.g.K(false);
        com.yy.hiyo.mixmodule.discover.ui.d r6 = new com.yy.hiyo.mixmodule.discover.ui.d();
        this.h = r6;
        if (com.yy.base.g.e != 1) goto L9;
        this.n = false;
    L9:
        com.yy.appbase.animation.c r2 = new com.yy.appbase.animation.c(r6);
        this.i = r2;
        r2.y(w0.d(300.0f));
        this.i.A(0.6f);
        this.i.t(false);
        this.i.v(-1);
        this.i.setDuration(400);
        this.i.x(this.n);
        this.i.u(new AccelerateDecelerateInterpolator());
        this.d.setAdapter(this.i);
        this.d.addItemDecoration(new com.yy.hiyo.mixmodule.discover.g(this.h));
        Nc(this.k);
        StaggeredGridLayoutManager r7 = new StaggeredGridLayoutManager(3, 1);
        this.d.setLayoutManager(r7);
        w0.j(com.yy.base.g.b);
        this.h.x(new h(this));
        return;
    L5:
        showLoading();
        goto L6
    }

    static /* synthetic */ void uc(DiscoverPeopleWindow r0) {
        r0.Oc();
    }

    static /* synthetic */ CommonStatusLayout wc(DiscoverPeopleWindow r0) {
        return r0.f;
    }

    static /* synthetic */ SmartRefreshLayout xc(DiscoverPeopleWindow r0) {
        return r0.g;
    }

    public void Sc(List<com.yy.hiyo.mixmodule.discover.bean.a> r2, boolean r3) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        return;
    L6:
        if (r.f(r2) == true) goto L14;
        CommonStatusLayout r0 = this.f;
        if (r0 == null) goto L10;
        r0.hideAllStatus();
    L10:
        SmartRefreshLayout r1 = this.g;
        if (r1 == null) goto L13;
        r1.w();
    L13:
        u.Z(this.p);
        u.Z(this.q);
    L14:
        com.yy.hiyo.mixmodule.discover.ui.d r4 = this.h;
        if (r4 == null) goto L22;
        r4.w(r2, r3);
        if (r3 == false) goto L21;
        RecyclerView r5 = this.d;
        if (r5 == null) goto L21;
        r5.scrollToPosition(0);
    L21:
        Mc();
    L22:
        if (r3 == false) goto L27;
        com.yy.appbase.animation.c r6 = this.i;
        if (r6 == null) goto L28;
        r6.s();
        return;
    L28:
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.a.LM(false);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        return;
    L5:
        m.l("DiscoverPeopleWindow", "hadLocationPermission: %s, isFirst: %s", new Object[]{Boolean.valueOf(this.a.k8()), Boolean.valueOf(this.m)});
        if (this.m == false) goto L17;
        List<com.yy.hiyo.mixmodule.discover.bean.a> r0 = this.a.z2();
        if (r.f(r0) == true) goto L16;
        CommonStatusLayout r1 = this.f;
        if (r1 == null) goto L12;
        r1.hideAllStatus();
    L12:
        u.Z(this.p);
        this.h.w(r0, true);
        RecyclerView r2 = this.d;
        if (r2 == null) goto L15;
        r2.scrollToPosition(0);
    L15:
        Mc();
        goto L17
    L16:
        this.a.Xy();
    L17:
        this.m = false;
    }

    public void showLoading() {
        CommonStatusLayout r0 = this.f;
        if (r0 == null) goto L6;
        r0.showLoading();
        u.Z(this.p);
        u.X(this.p, 10000);
        return;
    }
}
