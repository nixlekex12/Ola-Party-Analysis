package com.yy.hiyo.channel.plugins.micup.guide;

import android.content.Context;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class e extends YYFrameLayout {
    private YYViewPager a;
    private YYTextView b;
    private MoveSpotLayout c;
    private h d;
    private YYImageView f;
    private com.yy.hiyo.channel.cbase.widget.e g;

    class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
            if (e.jc(this.a) == null) goto L6;
            e.jc(this.a).S(r1, r2);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (r2 != (e.lc(this.a).getCount() - 1)) goto L5;
            YYTextView r3 = e.mc(this.a);
            int r0 = R.string.btn_mic_up_rule_get;
        L6:
            r3.setText(r0);
            return;
        L5:
            r3 = e.mc(this.a);
            r0 = R.string.btn_mic_up_rule_next;
            goto L6
        }
    }

    public e(Context r1) {
        super(r1);
        pc();
        uc();
        qc();
    }

    public static /* synthetic */ void gc(e r0, View r1) {
        r0.xc(r1);
    }

    public static /* synthetic */ void hc(e r0, View r1) {
        r0.wc(r1);
    }

    static /* synthetic */ MoveSpotLayout jc(e r0) {
        return r0.c;
    }

    static /* synthetic */ h lc(e r0) {
        return r0.d;
    }

    static /* synthetic */ YYTextView mc(e r0) {
        return r0.b;
    }

    private void pc() {
        View.inflate(getContext(), R.layout.layout_mic_up_guide_page_channel, this);
        this.a = (YYViewPager) findViewById(R.id.vp_rule);
        this.c = (MoveSpotLayout) findViewById(R.id.spot_rule);
        this.b = (YYTextView) findViewById(R.id.tv_next);
        this.f = (YYImageView) findViewById(R.id.iv_close);
    }

    private void qc() {
        this.b.setOnClickListener(new c(this));
        this.f.setOnClickListener(new d(this));
        this.a.setOnPageChangeListener(new a(this));
    }

    private void uc() {
        h r0 = new h();
        this.d = r0;
        this.a.setAdapter(r0);
        ArrayList r1 = new ArrayList();
        r1.add(new com.yy.hiyo.channel.cbase.model.bean.b(R.drawable.img_mic_up_rule_get, x0.k(R.string.tips_mic_up_rule_get)));
        r1.add(new com.yy.hiyo.channel.cbase.model.bean.b(R.drawable.img_mic_up_rule_win, x0.k(R.string.tips_mic_up_rule_win)));
        r1.add(new com.yy.hiyo.channel.cbase.model.bean.b(R.drawable.img_mic_up_rule_fail, x0.k(R.string.tips_mic_up_rule_fail)));
        this.d.b(r1);
        this.c.T(r1.size(), this.a.getCurrentItem());
    }

    private /* synthetic */ void wc(View r3) {
        int r4 = this.a.getCurrentItem();
        int r5 = r4 + 1;
        if (r5 >= this.d.getCount()) goto L5;
        this.a.setCurrentItem(r5, true);
        return;
    L5:
        com.yy.hiyo.channel.cbase.widget.e r6 = this.g;
        if (r6 == null) goto L10;
        r6.onClose();
        return;
    }

    private /* synthetic */ void xc(View r1) {
        com.yy.hiyo.channel.cbase.widget.e r2 = this.g;
        if (r2 == null) goto L6;
        r2.onClose();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setBgColor(int r1) {
        setBackgroundColor(r1);
    }

    public void setBgImg(@DrawableRes int r1) {
        setBackgroundResource(r1);
    }

    public void setCallback(com.yy.hiyo.channel.cbase.widget.e r1) {
        this.g = r1;
    }
}
