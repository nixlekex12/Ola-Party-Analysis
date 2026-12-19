package com.yy.hiyo.relation.base.widget;

import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.data.n;
import com.yy.appbase.ui.CommonFooter;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.mvp.base.h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseListWindow extends LifecycleWindow {
    protected SimpleTitleBar c;
    protected RecyclerView d;
    protected SmartRefreshLayout f;
    protected RecyclerView g;
    private CommonStatusLayout h;
    private BaseListEmptyView i;
    protected com.yy.appbase.ui.adapter.d j;
    private com.yy.hiyo.relation.base.widget.a k;
    private n l;
    private boolean m;
    private boolean n;

    class a implements View.OnClickListener {
        final /* synthetic */ BaseListWindow a;

        a(BaseListWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            BaseListWindow.wc(this.a);
        }
    }

    class b implements com.scwang.smartrefresh.layout.listener.d {
        final /* synthetic */ BaseListWindow a;

        b(BaseListWindow r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull i r1) {
            this.a.Nc();
        }
    }

    class c implements com.scwang.smartrefresh.layout.listener.b {
        final /* synthetic */ BaseListWindow a;

        c(BaseListWindow r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull i r1) {
            this.a.Mc();
        }
    }

    class d implements Runnable {
        final /* synthetic */ BaseListWindow a;

        d(BaseListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout r0 = this.a.f;
            if (r0 != null) goto L5;
            return;
        L5:
            if ((r0.getRefreshFooter() instanceof CommonFooter) == false) goto L7;
            ((CommonFooter) this.a.f.getRefreshFooter()).setNoMoreText(R.string.short_tips_list_load_all);
        L7:
            BaseListWindow r1 = this.a;
            r1.f.Q(!BaseListWindow.xc(r1));
        }
    }

    public BaseListWindow(h r1, g0 r2, String r3) {
        super(r1, r2, r3);
        this.n = true;
        if ((r2 instanceof com.yy.hiyo.relation.base.widget.a) == false) goto L5;
        this.k = (com.yy.hiyo.relation.base.widget.a) r2;
    L5:
        Bc();
    }

    private void Bc() {
        LayoutInflater.from(getContext()).inflate(R.layout.base_list_page_channel, getBaseLayer(), true);
        this.c = (SimpleTitleBar) findViewById(R.id.titlebar);
        this.d = (RecyclerView) findViewById(R.id.rv_list);
        this.f = (SmartRefreshLayout) findViewById(R.id.refresh_layout);
        this.g = (RecyclerView) findViewById(R.id.rv_list);
        this.h = (CommonStatusLayout) findViewById(R.id.common_status);
        com.yy.hiyo.relation.base.widget.a r0 = this.k;
        if (r0 == null) goto L5;
        this.c.setLeftTitle(r0.Hg());
    L5:
        this.c.C3(R.drawable.icon_nav_back, new a(this));
        this.f.T(new b(this));
        this.f.R(new c(this));
        this.j = new com.yy.appbase.ui.adapter.d(new CopyOnWriteArrayList());
        Oc();
        this.g.setAdapter(this.j);
        this.g.setLayoutManager(new LinearLayoutManager(getContext()));
        if ((this.g.getItemAnimator() instanceof y) == false) goto L9;
        ((y) this.g.getItemAnimator()).setSupportsChangeAnimations(false);
        return;
    }

    private void Cc() {
        BaseListEmptyView r0 = this.i;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        this.f.setVisibility(0);
    }

    private void Ic() {
        com.yy.hiyo.relation.base.widget.a r0 = this.k;
        if (r0 == null) goto L6;
        r0.E4(this);
        return;
    }

    private void Sc() {
        if (this.i != null) goto L7;
        BaseListEmptyView r0 = (BaseListEmptyView) findViewById(R.id.empty_view);
        this.i = r0;
        if (r0 == null) goto L7;
        Kc(r0);
    L7:
        this.i.setVisibility(0);
        this.f.setVisibility(8);
    }

    private void Uc(n r4) {
        Ec();
        if (r4 != null) goto L5;
        return;
    L5:
        List<?> r0 = r4.a();
        if (r4.d() == false) goto L13;
        if (r0 != null) goto L9;
    L12:
        Sc();
    L14:
        boolean r5 = r4.e();
        this.n = r5;
        if (r5 == false) goto L17;
        this.f.Q(false);
        return;
    L17:
        u.X(new d(this), 300);
        return;
    L9:
        if (r0.size() == 0) goto L12;
        ArrayList r1 = new ArrayList();
        r1.add(new com.yy.hiyo.relation.base.follow.bean.a());
        r1.addAll(r0);
        this.j.A(r1);
        Cc();
        goto L14
    L13:
        this.j.z(r0);
        goto L14
    }

    static /* synthetic */ void wc(BaseListWindow r0) {
        r0.Ic();
    }

    static /* synthetic */ boolean xc(BaseListWindow r0) {
        return r0.n;
    }

    protected void Ac() {
        this.f.r();
        this.f.w();
    }

    protected void Ec() {
        this.h.hideLoading();
    }

    public void Fc() {
        Tc();
        Jc();
    }

    protected abstract void Jc();

    protected abstract void Kc(BaseListEmptyView r1);

    protected abstract void Mc();

    protected abstract void Nc();

    protected void Oc() {
        this.j.w(com.yy.hiyo.relation.base.follow.bean.a.class, com.yy.hiyo.relation.base.widget.b.s());
    }

    protected void Tc() {
        this.h.showLoading();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.m = true;
        n r0 = this.l;
        if (r0 == null) goto L6;
        Uc(r0);
        this.l = null;
        return;
    }

    protected void setListCount(int r4) {
        StringBuilder r0 = new StringBuilder();
        com.yy.hiyo.relation.base.widget.a r1 = this.k;
        if (r1 == null) goto L5;
        r0.append(r1.Hg());
    L5:
        if (r4 <= 0) goto L7;
        r0.append(String.format(" ( %d ) ", new Object[]{Integer.valueOf(r4)}));
    L7:
        this.c.setLeftTitle(r0.toString());
    }

    protected void setPageData(n r2) {
        if (this.m == false) goto L5;
        Uc(r2);
        return;
    L5:
        this.l = r2;
    }
}
