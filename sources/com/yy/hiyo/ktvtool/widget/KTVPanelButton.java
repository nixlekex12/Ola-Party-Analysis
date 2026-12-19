package com.yy.hiyo.ktvtool.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class KTVPanelButton extends YYFrameLayout {
    private YYFrameLayout a;
    private RecycleImageView b;
    private View c;
    private YYTextView d;
    private ObjectAnimator f;

    public KTVPanelButton(Context r1, AttributeSet r2) {
        super(r1, r2);
        LayoutInflater.from(r1).inflate(R.layout.view_ktv_panel_btn_channel, this);
        this.a = (YYFrameLayout) findViewById(R.id.rlyt_btn_parent);
        this.b = (RecycleImageView) findViewById(R.id.iv_loading);
        this.c = findViewById(R.id.view_space);
        this.d = (YYTextView) findViewById(R.id.tv_text);
    }

    private void hc() {
        this.b.setVisibility(8);
        this.d.setVisibility(8);
        this.c.setVisibility(8);
        ObjectAnimator r0 = this.f;
        if (r0 == null) goto L6;
        r0.end();
        this.f = null;
        return;
    }

    public void gc() {
        ObjectAnimator r0 = this.f;
        if (r0 == null) goto L6;
        r0.end();
        this.f = null;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void jc() {
        hc();
        this.b.setVisibility(0);
        this.d.setVisibility(0);
        this.c.setVisibility(0);
        this.b.setImageResource(R.drawable.ico_ktv_panel_btn_mic);
        this.d.setTextSize(2, 15.0f);
        this.d.setText(x0.k(R.string.btn_choose_a_song));
        this.a.setBackgroundResource(R.drawable.ktv_btn_bg_horiz_new);
    }

    public void lc() {
        hc();
        this.b.setVisibility(0);
        this.d.setVisibility(0);
        this.c.setVisibility(0);
        this.b.setImageResource(R.drawable.ico_ktv_panel_btn_mic);
        this.d.setTextSize(2, 15.0f);
        this.d.setText(x0.k(R.string.btn_choose_a_song));
        this.a.setBackgroundResource(R.drawable.ktv_btn_bg_horiz_new);
    }

    public void mc() {
        hc();
        this.d.setVisibility(0);
        this.d.setTextSize(2, 15.0f);
        this.d.setText(x0.k(R.string.start_capital));
        this.a.setBackgroundResource(R.drawable.ktv_btn_bg_horiz_new);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator r0 = this.f;
        if (r0 == null) goto L6;
        r0.end();
        this.f = null;
        return;
    }
}
