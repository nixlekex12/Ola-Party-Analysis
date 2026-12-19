package com.yy.hiyo.module.homepage.returnuser;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends YYRelativeLayout {
    private YYImageView a;
    private YYTextView b;
    private YYTextView c;
    private View d;
    private ValueAnimator f;

    public d(Context r3) {
        super(r3);
        View r4 = LayoutInflater.from(r3).inflate(R.layout.view_return_award_layout, this, false);
        this.d = r4;
        r4.setBackgroundResource(R.drawable.bg_return_view_award);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(w0.d(160.0f), w0.d(160.0f));
        r5.addRule(13);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(this.d, r5);
        initView();
    }

    public static /* synthetic */ void S(d r0, ValueAnimator r1) {
        r0.W(r1);
    }

    public static /* synthetic */ void T(d r0, ValueAnimator r1) {
        r0.V(r1);
    }

    private /* synthetic */ void V(ValueAnimator r2) {
        float r3 = ((Float) r2.getAnimatedValue()).floatValue();
        if (Float.isNaN(r3) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r3) == true) goto L10;
        this.d.setScaleX(r3);
        this.d.setScaleY(r3);
        return;
    }

    private /* synthetic */ void W(ValueAnimator r2) {
        float r3 = ((Float) r2.getAnimatedValue()).floatValue();
        if (Float.isNaN(r3) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r3) == true) goto L10;
        this.d.setScaleX(r3);
        this.d.setScaleY(r3);
        return;
    }

    private void initView() {
        this.a = (YYImageView) findViewById(R.id.iv_award_icon);
        this.b = (YYTextView) findViewById(R.id.tv_award);
        this.c = (YYTextView) findViewById(R.id.tv_desc);
    }

    public void U(com.yy.appbase.callback.f r4) {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 0.01f}).setDuration(400);
        this.f = r0;
        com.yy.base.ani.a.c(r0, this, "");
        this.f.addUpdateListener(new c(this));
        this.f.addListener(r4);
        this.f.start();
    }

    public void X(boolean r3, int r4) {
        if (r3 == false) goto L4;
        YYImageView r5 = this.a;
        int r0 = R.drawable.ic_return_user_coins;
    L5:
        r5.setImageResource(r0);
        this.b.setText("+" + r4);
        this.c.setText(x0.k(R.string.tips_return_user_send_award));
        ValueAnimator r6 = com.yy.base.ani.h.ofFloat(new float[]{0.01f, 1.0f}).setDuration(400);
        this.f = r6;
        com.yy.base.ani.a.c(r6, this, "");
        this.f.addUpdateListener(new b(this));
        this.f.start();
        return;
    L4:
        r5 = this.a;
        r0 = R.drawable.ic_return_user_damonds;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator r0 = this.f;
        if (r0 == null) goto L6;
        r0.cancel();
        this.f = null;
        return;
    }
}
