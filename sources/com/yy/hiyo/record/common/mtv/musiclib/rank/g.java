package com.yy.hiyo.record.common.mtv.musiclib.rank;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.record.common.music.b0;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.ktv.api.search.RankingType;

/* JADX INFO: loaded from: classes9.dex */
public class g extends YYConstraintLayout implements com.yy.hiyo.mvp.base.g, View.OnClickListener, com.yy.hiyo.record.common.music.b {
    private com.yy.hiyo.record.common.mtv.musiclib.rank.a d;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a f;
    private SlidingTabLayout g;
    private YYViewPager h;
    private f i;
    private List<e> j;
    private e k;
    private e l;
    private e m;
    private YYImageView n;
    private Context o;
    private com.yy.hiyo.record.common.mtv.musiclib.panel.c p;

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
            g.r3(this.a);
            ((e) g.s3(this.a).get(r2)).N3();
        }
    }

    public g(Context r2, com.yy.hiyo.record.common.mtv.musiclib.data.a r3) {
        super(r2);
        this.j = new ArrayList();
        this.o = r2;
        this.f = r3;
        t3();
    }

    private Context getMContext() {
        return this.o;
    }

    static /* synthetic */ void r3(g r0) {
        r0.u3();
    }

    static /* synthetic */ List s3(g r0) {
        return r0.j;
    }

    private void t3() {
        View.inflate(getMContext(), R.layout.layout_musiclib_ranking, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(x0.k(R.string.title_ktv_ranking_ab));
        this.g = (SlidingTabLayout) findViewById(R.id.stl_tab_layout);
        this.h = (YYViewPager) findViewById(R.id.vp_pagers);
        this.n = (YYImageView) findViewById(R.id.iv_close);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.n.setOnClickListener(this);
        v3();
        b0.a.w(this);
    }

    private void u3() {
        b0.a.C();
        Iterator<e> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().xa();
        goto L4
    }

    private void v3() {
        this.k = new e(getMContext(), this.f, RankingType.kRankingWeek);
        this.l = new e(getMContext(), this.f, RankingType.kRankingMonth);
        this.m = new e(getMContext(), this.f, RankingType.kRankingAll);
        this.j.add(this.k);
        this.j.add(this.l);
        this.j.add(this.m);
        f r0 = new f(getContext(), this.j);
        this.i = r0;
        this.h.setAdapter(r0);
        this.g.setViewPager(this.h);
        this.h.addOnPageChangeListener(new a(this));
        this.j.get(0).N3();
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void I7() {
        int r0 = this.h.getCurrentItem();
        if (this.j.size() <= r0) goto L6;
        this.j.get(r0).I7();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void k3() {
        int r0 = this.h.getCurrentItem();
        if (this.j.size() <= r0) goto L6;
        this.j.get(r0).k3();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_close) goto L8;
        this.n.setEnabled(false);
        com.yy.hiyo.record.common.mtv.musiclib.panel.c r3 = this.p;
        if (r3 == null) goto L9;
        r3.exit();
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b0.a.F(this);
        m.l("MusicLibRankingView", "rankView detach", new Object[0]);
    }

    public void setOnSelectSongListener(com.yy.hiyo.record.common.mtv.musiclib.a r2) {
        this.k.setOnSelectSongListener(r2);
        this.l.setOnSelectSongListener(r2);
        this.m.setOnSelectSongListener(r2);
    }

    public void setPanelUICallBack(com.yy.hiyo.record.common.mtv.musiclib.panel.c r1) {
        this.p = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.record.common.mtv.musiclib.rank.a) r1);
    }

    public void setPresenter(com.yy.hiyo.record.common.mtv.musiclib.rank.a r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void xa() {
        int r0 = this.h.getCurrentItem();
        if (this.j.size() <= r0) goto L6;
        this.j.get(r0).xa();
        return;
    }
}
