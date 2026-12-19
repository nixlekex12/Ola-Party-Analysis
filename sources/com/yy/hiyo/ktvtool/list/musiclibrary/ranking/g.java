package com.yy.hiyo.ktvtool.list.musiclibrary.ranking;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.ktv.api.search.RankingType;

/* JADX INFO: loaded from: classes8.dex */
public class g extends com.yy.hiyo.channel.component.base.ui.widget.a implements com.yy.hiyo.mvp.base.g, View.OnClickListener {
    private d g;
    private com.yy.hiyo.ktvtool.base.common.b h;
    private SlidingTabLayout i;
    private YYViewPager j;
    private f k;
    private List<com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a> l;
    private e m;
    private e n;
    private e o;
    private c p;
    private YYImageView q;

    class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (r2 == 2) goto L5;
            return;
        L5:
            if (g.v3(this.a) == null) goto L9;
            g.w3(this.a).o(2);
            return;
        }
    }

    public g(Context r1, com.yy.hiyo.ktvtool.base.common.b r2) {
        super(r1);
        this.l = new ArrayList();
        this.h = r2;
        y3();
    }

    static /* synthetic */ c v3(g r0) {
        return r0.p;
    }

    static /* synthetic */ SlidingTabLayout w3(g r0) {
        return r0.i;
    }

    private void y3() {
        View.inflate(this.d, R.layout.layout_ranking_channel, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(x0.k(R.string.title_ktv_ranking_ab));
        this.i = (SlidingTabLayout) findViewById(R.id.stl_tab_layout);
        this.j = (YYViewPager) findViewById(R.id.vp_pagers);
        this.q = (YYImageView) findViewById(R.id.iv_close);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.q.setOnClickListener(this);
        z3();
    }

    private void z3() {
        this.m = new e(this.d, this.h, RankingType.kRankingWeek);
        this.n = new e(this.d, this.h, RankingType.kRankingMonth);
        this.o = new e(this.d, this.h, RankingType.kRankingAll);
        this.l.add(this.m);
        this.l.add(this.n);
    L11:
        e = move-exception;
        m.c("KTVRankingView", "initPagers", e, new Object[0]);
    L13:
        this.l.add(this.o);
        f r0 = new f(getContext(), this.l);
        this.k = r0;
        this.j.setAdapter(r0);
        this.i.setViewPager(this.j);
        this.j.addOnPageChangeListener(new a(this));
        return;
    L4:
        if (this.h.b().getContext() == null) goto L13;
        if (this.h.b().getContext().a() == null) goto L13;
        if (this.h.b().getContext().a().Nd().isKtv3D() == false) goto L13;
        c r1 = new c(this.d, this.h);     // Catch: Exception -> L11
        this.p = r1;     // Catch: Exception -> L11
        this.l.add(r1);     // Catch: Exception -> L11
        goto L13
    }

    public void B3(boolean r2) {
        if (this.p == null) goto L7;
        if (r2 == false) goto L8;
        this.i.A(2);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.channel.component.base.ui.widget.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator<com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().A0();
        goto L4
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_close) goto L6;
        this.q.setEnabled(false);
        t3();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().J0();
        goto L4
    }

    public void setOnSelectSongListener(com.yy.hiyo.ktvtool.list.musiclibrary.b r2) {
        this.m.setOnSelectSongListener(r2);
        this.n.setOnSelectSongListener(r2);
        this.o.setOnSelectSongListener(r2);
        c r0 = this.p;
        if (r0 == null) goto L6;
        r0.setOnSelectSongListener(r2);
        return;
    }

    public void setPresenter(d r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((d) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
