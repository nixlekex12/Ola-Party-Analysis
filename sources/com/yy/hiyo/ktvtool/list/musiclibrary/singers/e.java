package com.yy.hiyo.ktvtool.list.musiclibrary.singers;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.f;
import com.yy.hiyo.mvp.base.g;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.ktv.api.search.Singer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class e extends com.yy.hiyo.channel.component.base.ui.widget.a implements g, View.OnClickListener, com.yy.hiyo.ktvtool.list.musiclibrary.singers.a {
    private c g;
    private com.yy.hiyo.ktvtool.base.common.b h;
    private SlidingTabLayout i;
    private YYViewPager j;
    private d k;
    private List<KTVSingersPage> l;
    private com.yy.hiyo.ktvtool.list.musiclibrary.b m;
    private YYImageView n;

    class a implements ViewPager.OnPageChangeListener {
        private boolean a;
        final /* synthetic */ e b;

        a(e r1) {
            this.b = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r3) {
            if (r3 != 0) goto L8;
            if (this.a == true) goto L6;
            return;
        L6:
            boolean r4 = false;
        L11:
            this.a = r4;
            Iterator r5 = e.v3(this.b).iterator();
        L13:
            if (r5.hasNext() == false) goto L15;
            ((KTVSingersPage) r5.next()).z3(this.a);
            goto L13
        L15:
            return;
        L8:
            if (this.a == false) goto L10;
            return;
        L10:
            r4 = true;
            goto L11
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r1) {
        }
    }

    public e(Context r1, com.yy.hiyo.ktvtool.base.common.b r2) {
        super(r1);
        this.l = new ArrayList();
        this.h = r2;
        w3();
    }

    static /* synthetic */ List v3(e r0) {
        return r0.l;
    }

    private void w3() {
        View.inflate(this.d, R.layout.layout_singers_channel, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(x0.k(R.string.title_ktv_singers));
        this.i = (SlidingTabLayout) findViewById(R.id.stl_tab_layout);
        this.j = (YYViewPager) findViewById(R.id.vp_pagers);
        this.n = (YYImageView) findViewById(R.id.iv_close);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.n.setOnClickListener(this);
        y3();
    }

    private void y3() {
        boolean r3 = true;
        this.l.add(new KTVSingersPage(this.d, 1));
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PERFORMANCE_CONFIG);
        if (r0 != null) goto L5;
    L7:
        r3 = false;
    L8:
        if (r3 == true) goto L10;
        this.l.add(new KTVSingersPage(this.d, 2));
        this.l.add(new KTVSingersPage(this.d, 3));
        this.l.add(new KTVSingersPage(this.d, 4));
    L10:
        d r1 = new d(getContext(), this.l);
        this.k = r1;
        this.j.setAdapter(r1);
        this.i.setViewPager(this.j);
        Iterator<KTVSingersPage> r2 = this.l.iterator();
    L12:
        if (r2.hasNext() == false) goto L14;
        r2.next().setOnSelectSingerListener(this);
        goto L12
    L14:
        this.j.addOnPageChangeListener(new a(this));
        return;
    L5:
        if (r0.getBoolValue("ktv_singers_only_show_all", false) == false) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.singers.a
    public void b(Singer r4, int r5) {
        com.yy.hiyo.ktvtool.list.musiclibrary.singers.singersong.a r0 = new com.yy.hiyo.ktvtool.list.musiclibrary.singers.singersong.a(this.d, this.h, r4, r5);
        r0.setOnSelectSongListener(this.m);
        addView(r0);
    }

    @Override // com.yy.hiyo.channel.component.base.ui.widget.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_close) goto L6;
        this.n.setEnabled(false);
        t3();
        return;
    }

    public void setOnSelectSongListener(com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.m = r1;
    }

    public void setPresenter(c r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((c) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }

    public void showError() {
        Iterator<KTVSingersPage> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        KTVSingersPage r1 = r0.next();
        if (r1 == null) goto L4;
        r1.showError();
        goto L4
    }

    public void z3(@NotNull com.yy.hiyo.ktvtool.base.bean.f r3) {
        Iterator<KTVSingersPage> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        KTVSingersPage r1 = r0.next();
        if (r1 == null) goto L4;
        r1.w3(r3);
        goto L4
    }
}
