package com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.utils.b;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.unifyconfig.config.opt.crash.a;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x1;

/* JADX INFO: loaded from: classes9.dex */
public class ForeShowHeadView extends YYFrameLayout {
    RecycleImageView a;
    HeadFrameImageView b;
    RecycleImageView c;
    RecycleImageView d;
    YYTextView f;

    public ForeShowHeadView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    public ForeShowHeadView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initView();
    }

    private void gc() {
        this.c.clearAnimation();
        AnimationSet r0 = new AnimationSet(true);
        AlphaAnimation r1 = new AlphaAnimation(0.3f, 1.0f);
        r1.setRepeatMode(2);
        r1.setRepeatCount(-1);
        ScaleAnimation r13 = new ScaleAnimation(0.5f, 1.0f, 0.5f, 1.0f, 1, 0.0f, 1, 0.0f);
        r13.setRepeatMode(2);
        r13.setRepeatMode(-1);
        r0.addAnimation(r1);
        r0.addAnimation(r13);
        r0.setDuration(500);
        r0.setInterpolator(new LinearInterpolator());
        this.c.setAnimation(r0);
    }

    private void hc() {
        this.d.clearAnimation();
        AnimationSet r0 = new AnimationSet(true);
        AlphaAnimation r1 = new AlphaAnimation(1.0f, 0.3f);
        r1.setRepeatMode(2);
        r1.setRepeatCount(-1);
        ScaleAnimation r13 = new ScaleAnimation(0.5f, 1.0f, 0.5f, 1.0f, 1, 0.0f, 1, 0.0f);
        r13.setRepeatMode(2);
        r13.setRepeatMode(-1);
        r0.addAnimation(r1);
        r0.addAnimation(r13);
        r0.setDuration(500);
        r0.setInterpolator(new LinearInterpolator());
        this.d.setAnimation(r0);
    }

    private void startAnim() {
        this.a.clearAnimation();
        RotateAnimation r0 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        r0.setDuration(8000);
        r0.setFillAfter(true);
        r0.setInterpolator(new LinearInterpolator());
        r0.setRepeatMode(1);
        r0.setRepeatCount(-1);
        this.a.setAnimation(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_foreshow_headview, this, true);
        this.a = (RecycleImageView) findViewById(R.id.foreshow_head_light);
        this.b = (HeadFrameImageView) findViewById(R.id.img_avtor);
        this.f = (YYTextView) findViewById(R.id.tv_username);
        this.c = (RecycleImageView) findViewById(R.id.foreshow_left_start);
        this.d = (RecycleImageView) findViewById(R.id.foreshow_right_start);
        this.c.setScaleX(0.7f);
        this.c.setScaleY(0.7f);
        this.c.setRotation(-45.0f);
        jc(null);
    }

    public void jc(@NonNull String r3) {
        g.R(this.b.getCircleImageView(), r3 + x1.s(75), b.a(1));
    }

    public void lc(@NonNull String r2) {
        this.f.setText(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.clearAnimation();
        this.c.clearAnimation();
        this.d.clearAnimation();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 == 0) goto L5;
        this.a.clearAnimation();
        this.c.clearAnimation();
        this.d.clearAnimation();
        return;
    L5:
        if (a.j() == true) goto L7;
    L8:
        startAnim();
        gc();
        hc();
        return;
    L7:
        if (getVisibility() == 0) goto L8;
    }
}
