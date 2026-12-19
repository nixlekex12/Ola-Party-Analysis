package com.yy.hiyo.record.common.mtv.musiclib.singer;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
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

/* JADX INFO: loaded from: classes9.dex */
public class e extends YYConstraintLayout implements g, View.OnClickListener, com.yy.hiyo.record.common.mtv.musiclib.singer.a {
    private c d;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a f;
    private SlidingTabLayout g;
    private YYViewPager h;
    private d i;
    private List<MusicLibSingersPage> j;
    private com.yy.hiyo.record.common.mtv.musiclib.a k;
    private YYImageView l;
    private com.yy.hiyo.record.common.mtv.musiclib.panel.c m;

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
            Iterator r5 = e.r3(this.b).iterator();
        L13:
            if (r5.hasNext() == false) goto L15;
            ((MusicLibSingersPage) r5.next()).B3(this.a);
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
        public void onPageSelected(int r2) {
            ((MusicLibSingersPage) e.r3(this.b).get(r2)).z3();
        }
    }

    public e(Context r1, com.yy.hiyo.record.common.mtv.musiclib.data.a r2) {
        super(r1);
        this.j = new ArrayList();
        this.f = r2;
        s3();
    }

    static /* synthetic */ List r3(e r0) {
        return r0.j;
    }

    private void s3() {
        View.inflate(getContext(), R.layout.layout_musiclib_singers, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(x0.k(R.string.title_ktv_singers));
        this.g = (SlidingTabLayout) findViewById(R.id.stl_tab_layout);
        this.h = (YYViewPager) findViewById(R.id.vp_pagers);
        this.l = (YYImageView) findViewById(R.id.iv_close);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.l.setOnClickListener(this);
        t3();
    }

    private void t3() {
        boolean r3 = true;
        this.j.add(new MusicLibSingersPage(getContext(), 1));
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PERFORMANCE_CONFIG);
        if (r0 != null) goto L5;
    L7:
        r3 = false;
    L8:
        if (r3 == true) goto L10;
        this.j.add(new MusicLibSingersPage(getContext(), 2));
        this.j.add(new MusicLibSingersPage(getContext(), 3));
        this.j.add(new MusicLibSingersPage(getContext(), 4));
    L10:
        d r1 = new d(getContext(), this.j);
        this.i = r1;
        this.h.setAdapter(r1);
        this.g.setViewPager(this.h);
        Iterator<MusicLibSingersPage> r2 = this.j.iterator();
    L12:
        if (r2.hasNext() == false) goto L14;
        r2.next().setOnSelectSingerListener(this);
        goto L12
    L14:
        this.h.addOnPageChangeListener(new a(this));
        this.j.get(0).z3();
        return;
    L5:
        if (r0.getBoolValue("ktv_singers_only_show_all", false) == false) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.singer.a
    public void b(Singer r4, int r5) {
        com.yy.hiyo.record.common.mtv.musiclib.singer.singersong.d r0 = new com.yy.hiyo.record.common.mtv.musiclib.singer.singersong.d(getContext(), this.f, r4, r5);
        r0.setOnSelectSongListener(this.k);
        addView(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_close) goto L8;
        this.l.setEnabled(false);
        com.yy.hiyo.record.common.mtv.musiclib.panel.c r3 = this.m;
        if (r3 == null) goto L9;
        r3.exit();
        return;
    L9:
        return;
    }

    public void setOnSelectSongListener(com.yy.hiyo.record.common.mtv.musiclib.a r1) {
        this.k = r1;
    }

    public void setPanelUICallBack(com.yy.hiyo.record.common.mtv.musiclib.panel.c r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((c) r1);
    }

    public void setPresenter(c r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }

    public void showError() {
        Iterator<MusicLibSingersPage> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        MusicLibSingersPage r1 = r0.next();
        if (r1 == null) goto L4;
        r1.showError();
        goto L4
    }

    public void u3(@NotNull com.yy.hiyo.record.common.mtv.musiclib.data.bean.a r3) {
        Iterator<MusicLibSingersPage> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        MusicLibSingersPage r1 = r0.next();
        if (r1 == null) goto L4;
        r1.w3(r3);
        goto L4
    }
}
