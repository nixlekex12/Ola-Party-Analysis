package com.yy.hiyo.channel.plugins.pickme.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes7.dex */
public class PickMeTipView extends YYRelativeLayout {
    private YYTextView a;
    private Runnable b;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ PickMeTipView a;

        a(PickMeTipView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            u.X(PickMeTipView.T(this.a), 2000);
        }
    }

    public PickMeTipView(Context r2) {
        super(r2);
        this.b = new f(this);
        W(r2);
    }

    public PickMeTipView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.b = new f(this);
        W(r1);
    }

    public PickMeTipView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = new f(this);
        W(r1);
    }

    public static /* synthetic */ void S(PickMeTipView r0) {
        r0.X();
    }

    static /* synthetic */ Runnable T(PickMeTipView r0) {
        return r0.b;
    }

    @DrawableRes
    private int U(int r3) {
        if (r3 != 1) goto L6;
        return R.drawable.bg_pick_me_pick;
    L6:
        if (r3 != 2) goto L8;
        return R.drawable.bg_pick_me_pick;
    L8:
        return R.drawable.bg_pick_me_announce;
    }

    private String V(int r2) {
        if (r2 != 1) goto L8;
        int r3 = R.string.title_pick_me_introduce;
    L6:
        return x0.k(r3);
    L8:
        if (r2 != 2) goto L10;
        r3 = R.string.title_pick_me;
        goto L6
    L10:
        r3 = R.string.title_announce;
        goto L6
    }

    private void W(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_pick_me_tip_channel, this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.a = (YYTextView) findViewById(R.id.tv_title);
    }

    private /* synthetic */ void X() {
        clearAnimation();
        setVisibility(8);
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) getParent()).removeView(this);
        return;
    }

    private void Y() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this, "scale", new float[]{1.2f, 0.8f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this, "alpha", new float[]{0.3f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.play(r0).with(r1);
        r2.setDuration(600);
        r2.start();
        r2.addListener(new a(this));
    }

    public void Z(int r3) {
        if (getVisibility() == 0) goto L5;
        setVisibility(0);
    L5:
        this.a.setText(V(r3));
        FontUtils.d(this.a, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        setBackgroundResource(U(r3));
        Y();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Z(this.b);
        setVisibility(8);
        clearAnimation();
    }

    protected void setScale(float r2) {
        if (Float.isNaN(r2) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r2) == true) goto L10;
        setScaleX(r2);
        setScaleY(r2);
        return;
    }
}
