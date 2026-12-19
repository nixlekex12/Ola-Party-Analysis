package com.yy.hiyo.ktvtool.list.musiclibrary.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.util.v;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c extends YYConstraintLayout implements com.yy.hiyo.ktvtool.list.musiclibrary.d, View.OnClickListener, KTVMusicItemAdapter.e, KTVMusicItemAdapter.g {
    private ConstraintLayout d;
    private View f;
    private l g;
    private e0 h;
    private YYViewPager i;
    private YYTextView j;
    private YYTextView k;
    private YYImageView l;
    private YYImageView m;
    private RecyclerView n;
    private ConstraintLayout o;
    private CommonStatusLayout p;
    private SmartRefreshLayout q;
    private com.yy.hiyo.ktvtool.list.a r;
    private h s;
    private com.yy.hiyo.ktvtool.list.musiclibrary.view.d t;
    private KTVMusicItemAdapter u;
    private com.yy.hiyo.ktvtool.list.musiclibrary.c v;

    class a extends l.f {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(l r1) {
            super.o9(r1);
            if (c.r3(this.a) == null) goto L6;
            c.r3(this.a).onPanelHidden();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.s3(this.a).scrollToPosition(0);
            c.t3(this.a).setCurrentItem(0);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.musiclibrary.view.c$c, reason: collision with other inner class name */
    class ViewOnClickListenerC1992c implements View.OnClickListener {
        final /* synthetic */ c a;

        ViewOnClickListenerC1992c(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
        }
    }

    class d implements ViewPager.OnPageChangeListener {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r1) {
            if (r1 != 0) goto L5;
            com.yy.hiyo.ktvtool.report.a.q();
            return;
        }
    }

    class e implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull i r2) {
            if (c.r3(this.a).F() == false) goto L5;
            c.r3(this.a).na(false);
            return;
        L5:
            c.u3(this.a).r();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull i r2) {
            c.r3(this.a).na(true);
        }
    }

    class f extends RecyclerView.q {
        final /* synthetic */ c a;

        f(c r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView r1, int r2, int r3) {
            super.onScrolled(r1, r2, r3);
            if (r1.getChildCount() <= 0) goto L10;
            LinearLayoutManager r4 = (LinearLayoutManager) r1.getLayoutManager();
            int r5 = r4.findFirstVisibleItemPosition();
            if (r5 == 0) goto L7;
            return;
        L7:
            if (r4.findViewByPosition(r5).getY() < (-w0.d(50.0f))) goto L12;
            com.yy.hiyo.ktvtool.report.a.S();
            return;
        L12:
            return;
        }
    }

    private c(Context r2) {
        this(r2, null);
    }

    private c(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    private c(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public c(@NonNull e0 r2) {
        if (r2 == null) goto L4;
        Context r0 = r2.getContext();
    L5:
        this(r0);
        this.h = r2;
        this.s = new h(getContext());
        v3();
        return;
    L4:
        r0 = g.b;
        goto L5
    }

    private void B3(KTVMusicInfo r3) {
        this.v.ab(r3, "1");
    }

    private void C3() {
        com.yy.hiyo.ktvtool.list.musiclibrary.view.a r0 = new com.yy.hiyo.ktvtool.list.musiclibrary.view.a();
        this.s.x(r0);
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.musiclibrary.c r3(c r0) {
        return r0.v;
    }

    static /* synthetic */ RecyclerView s3(c r0) {
        return r0.n;
    }

    static /* synthetic */ YYViewPager t3(c r0) {
        return r0.i;
    }

    static /* synthetic */ SmartRefreshLayout u3(c r0) {
        return r0.q;
    }

    private void v3() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_song_library_panel_channel, this);
        this.d = (ConstraintLayout) r0.findViewById(R.id.view_content);
        this.l = (YYImageView) r0.findViewById(R.id.iv_help);
        this.m = (YYImageView) r0.findViewById(R.id.iv_upload);
        this.i = (YYViewPager) r0.findViewById(R.id.vp_pagers);
        this.j = (YYTextView) r0.findViewById(R.id.tv_outside);
        this.o = (ConstraintLayout) r0.findViewById(R.id.cl_btn_song_list);
        this.k = (YYTextView) r0.findViewById(R.id.tv_song_list_count);
        this.l.setOnClickListener(new com.yy.hiyo.ktvtool.list.musiclibrary.view.b(this));
        this.m.setOnClickListener(new com.yy.hiyo.ktvtool.list.musiclibrary.view.b(this));
        this.j.setOnClickListener(this);
        this.o.setOnClickListener(this);
        findViewById(R.id.ll_search).setOnClickListener(this);
        this.k.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        setOnClickListener(new ViewOnClickListenerC1992c(this));
        z3();
        w3();
    }

    private void w3() {
        this.r = new com.yy.hiyo.ktvtool.list.a(getContext());
    }

    private void y3() {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        View r1 = LayoutInflater.from(getContext()).inflate(R.layout.layout_song_library_page_channel, null);
        this.f = r1;
        this.q = (SmartRefreshLayout) r1.findViewById(R.id.srl_refresh);
        CommonStatusLayout r2 = (CommonStatusLayout) this.f.findViewById(R.id.csl_status);
        this.p = r2;
        r2.showLoading();
        this.n = (RecyclerView) this.f.findViewById(R.id.rv_song_list);
        KTVMusicItemAdapter r3 = new KTVMusicItemAdapter(getContext(), 1);
        this.u = r3;
        r3.t(this);
        this.u.u(this);
        this.n.setLayoutManager(r0);
        this.n.setAdapter(this.u);
        this.p.showNoData(R.drawable.icon_default_no_data, x0.k(R.string.short_tips_no_song), null);
        this.q.U(new e(this));
        this.n.addOnScrollListener(new f(this));
    }

    private void z3() {
        y3();
        ArrayList r0 = new ArrayList();
        r0.add(this.f);
        com.yy.hiyo.ktvtool.list.musiclibrary.view.d r1 = new com.yy.hiyo.ktvtool.list.musiclibrary.view.d(getContext(), r0);
        this.t = r1;
        this.i.setAdapter(r1);
        this.i.addOnPageChangeListener(new d(this));
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.g
    public boolean G0() {
        return this.v.G0();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.d
    public void H2() {
        this.u.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.d
    public void N6(List<KTVMusicInfo> r4, boolean r5) {
        this.p.hideLoading();
        if (r5 == false) goto L8;
        this.q.w();
        if (r.f(r4) == false) goto L7;
        this.p.showNoData(R.drawable.icon_default_no_data, x0.k(R.string.short_tips_no_song), null);
    L9:
        this.u.setData(r4);
        return;
    L7:
        this.p.hideNoData();
        goto L9
    L8:
        this.q.r();
        goto L9
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.g
    public void U() {
        if (v.a() == false) goto L10;
        com.yy.hiyo.ktvtool.list.musiclibrary.c r0 = this.v;
        if (r0 == null) goto L11;
        r0.c6(getContext(), this.d);
        if (this.v.K5() == false) goto L12;
        com.yy.hiyo.ktvtool.report.a.X();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.d
    public void V6(int r3) {
        if (r3 <= p1.N(this.k.getText().toString())) goto L5;
        this.o.startAnimation(this.r.a());
    L5:
        this.k.setText(String.valueOf(r3));
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.g
    public void c0() {
        if (v.a() == false) goto L9;
        com.yy.hiyo.ktvtool.list.musiclibrary.c r0 = this.v;
        if (r0 == null) goto L7;
        r0.ba(getContext(), this.d);
    L7:
        com.yy.hiyo.ktvtool.report.a.p();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.e
    public void e3(KTVMusicInfo r1) {
        B3(r1);
    }

    public String getCurrentPage() {
        if (this.i.getCurrentItem() != 0) goto L5;
        return "1";
    L5:
        return "2";
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.d
    public void hide() {
        e0 r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hc() == false) goto L9;
        this.h.lc();
        this.v.stop();
        u.X(new b(this), 300);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.d
    public void hideLoading() {
        if (this.i.getCurrentItem() != 0) goto L6;
        this.p.hideLoading();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        if (r4.getId() != R.id.cl_btn_song_list) goto L8;
        this.v.o1();
        if (getCurrentPage() != "1") goto L26;
        com.yy.hiyo.ktvtool.report.a.G("5");
        return;
    L26:
        return;
    L8:
        if (r4.getId() != R.id.tv_outside) goto L11;
        hide();
        return;
    L11:
        if (r4.getId() != R.id.iv_help) goto L14;
        C3();
        return;
    L14:
        if (r4.getId() != R.id.iv_upload) goto L20;
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_UPLOAD_SONG_WINDOW);
        if (com.yy.hiyo.ktvtool.list.musiclibrary.e.p != 0) goto L18;
        com.yy.hiyo.ktvtool.report.a.Z("1");
        return;
    L18:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.O0("1");
        return;
    L20:
        if (r4.getId() != R.id.ll_search) goto L32;
        this.v.U5();
        if (com.yy.hiyo.ktvtool.list.musiclibrary.e.p != 0) goto L24;
        com.yy.hiyo.ktvtool.report.a.K();
        return;
    L24:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.q0();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.g
    public void p0() {
        if (v.a() == false) goto L8;
        com.yy.hiyo.ktvtool.list.musiclibrary.c r0 = this.v;
        if (r0 == null) goto L9;
        r0.w2(getContext(), this.d);
        return;
    L9:
        return;
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(com.yy.hiyo.ktvtool.list.musiclibrary.c r1) {
        this.v = r1;
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.ktvtool.list.musiclibrary.c r1) {
        setPresenter2(r1);
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.d
    public void show() {
        e0 r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hc() == true) goto L14;
        this.v.start();
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(12);
        if (this.g != null) goto L9;
        this.g = new l(g.b);
    L9:
        l r2 = this.g;
        r2.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.g;
        r3.setHideAnim(r3.createBottomHideAnimation());
        this.g.setContent(this, r1);
        this.h.xc(this.g, true);
        this.g.setListener(new a(this));
        com.yy.hiyo.ktvtool.report.a.T("9", "1");
        if (this.v.K5() == false) goto L15;
        com.yy.hiyo.ktvtool.report.a.W();
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.d
    public void showLoading() {
        if (this.i.getCurrentItem() != 0) goto L6;
        this.p.showLoading();
        return;
    }
}
