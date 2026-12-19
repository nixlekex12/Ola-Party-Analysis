package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.guide;

import android.content.Context;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.weight.viewpager.YYViewPager;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class d extends YYFrameLayout {
    private YYViewPager a;
    private YYTextView b;
    private MoveSpotLayout c;
    private f d;
    private YYImageView f;
    RecycleImageView g;
    YYRelativeLayout h;
    private com.yy.hiyo.channel.cbase.widget.e i;

    class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
            if (d.jc(this.a) == null) goto L6;
            d.jc(this.a).S(r1, r2);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (r2 != (d.lc(this.a).getCount() - 1)) goto L5;
            YYTextView r3 = d.mc(this.a);
            int r0 = R.string.btn_mic_up_rule_get;
        L6:
            r3.setText(r0);
            return;
        L5:
            r3 = d.mc(this.a);
            r0 = R.string.btn_mic_up_rule_next;
            goto L6
        }
    }

    public d(Context r1) {
        super(r1);
        pc();
        uc();
    }

    private /* synthetic */ void Ac(View r1) {
        com.yy.hiyo.channel.cbase.widget.e r2 = this.i;
        if (r2 == null) goto L6;
        r2.onClose();
        return;
    }

    public static /* synthetic */ void gc(d r0, View r1) {
        r0.Ac(r1);
    }

    public static /* synthetic */ void hc(d r0, View r1) {
        r0.xc(r1);
    }

    static /* synthetic */ MoveSpotLayout jc(d r0) {
        return r0.c;
    }

    static /* synthetic */ f lc(d r0) {
        return r0.d;
    }

    static /* synthetic */ YYTextView mc(d r0) {
        return r0.b;
    }

    private void pc() {
        View.inflate(getContext(), R.layout.layout_game_guide_page_channel, this);
        this.a = (YYViewPager) findViewById(R.id.vp_rule);
        this.c = (MoveSpotLayout) findViewById(R.id.spot_rule);
        this.b = (YYTextView) findViewById(R.id.tv_next);
        this.f = (YYImageView) findViewById(R.id.iv_close);
        this.g = (RecycleImageView) findViewById(R.id.img_bg);
        this.h = (YYRelativeLayout) findViewById(R.id.bg_pager);
        this.d = new f();
    }

    private void uc() {
        this.b.setOnClickListener(new b(this));
        this.f.setOnClickListener(new c(this));
        this.a.setOnPageChangeListener(new a(this));
    }

    private /* synthetic */ void xc(View r3) {
        int r4 = this.a.getCurrentItem();
        int r5 = r4 + 1;
        if (r5 >= this.d.getCount()) goto L5;
        this.a.setCurrentItem(r5, true);
        return;
    L5:
        com.yy.hiyo.channel.cbase.widget.e r6 = this.i;
        if (r6 == null) goto L10;
        r6.onClose();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void qc(String r1, String r2) {
        this.h.setBackgroundColor(i.e(r2));     // Catch: NumberFormatException -> L4
        return;
    L4:
        e = move-exception;
        m.e("GameGuidePage", e);
    }

    public void setCallback(com.yy.hiyo.channel.cbase.widget.e r1) {
        this.i = r1;
    }

    public void wc(List<com.yy.hiyo.channel.cbase.model.bean.b> r3) {
        this.a.setAdapter(this.d);
        this.d.b(r3);
        this.c.T(r3.size(), this.a.getCurrentItem());
    }
}
