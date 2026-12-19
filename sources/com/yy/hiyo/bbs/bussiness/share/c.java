package com.yy.hiyo.bbs.bussiness.share;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class c extends YYConstraintLayout {
    private SlidingTabLayout d;
    private YYViewPager f;
    private YYTextView g;
    private e h;
    private List<f> i;

    class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ c a;

        a(c r1) {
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
        }
    }

    public c(Context r2) {
        super(r2);
        this.i = new ArrayList(2);
        r3();
    }

    private void r3() {
        setBackgroundColor(Color.parseColor("#4d000000"));
        View.inflate(getContext(), R.layout.layout_bbs_share_panel, this);
        this.f = (YYViewPager) findViewById(R.id.view_pager);
        this.d = (SlidingTabLayout) findViewById(R.id.tabs);
        this.g = (YYTextView) findViewById(R.id.tv_title);
        e r0 = new e(this.i);
        this.h = r0;
        this.f.setAdapter(r0);
        this.d.setViewPager(this.f);
        this.f.addOnPageChangeListener(new a(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setTabItemList(List<f> r5) {
        this.i = r5;
        if (r5.size() != 1) goto L5;
        this.d.setVisibility(8);
        this.g.setVisibility(0);
        this.g.setText(r5.get(0).a());
    L6:
        this.h.b(this.i);
        this.d.r();
        return;
    L5:
        this.d.setVisibility(0);
        this.g.setVisibility(8);
        goto L6
    }
}
