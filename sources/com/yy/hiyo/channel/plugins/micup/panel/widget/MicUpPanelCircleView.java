package com.yy.hiyo.channel.plugins.micup.panel.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.e;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.dyres.api.DyResLoader;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpPanelCircleView extends YYFrameLayout {
    private SVGAImageView a;
    private RecycleImageView b;
    private MicUpCircleProgressBar c;
    private AnimatorSet d;

    class a implements Animator.AnimatorListener {
        final /* synthetic */ MicUpPanelCircleView a;

        a(MicUpPanelCircleView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.setScaleX(1.0f);
            this.a.setScaleY(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class b implements e {
        final /* synthetic */ com.yy.hiyo.channel.plugins.micup.panel.countdown.a a;
        final /* synthetic */ MicUpPanelCircleView b;

        b(MicUpPanelCircleView r1, com.yy.hiyo.channel.plugins.micup.panel.countdown.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            com.yy.hiyo.channel.plugins.micup.panel.countdown.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.t();
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public MicUpPanelCircleView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MicUpPanelCircleView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = f.a();
        createView(r1);
    }

    private void createView(Context r6) {
        LayoutInflater.from(r6).inflate(R.layout.view_mic_up_panel_circle_channel, this);
        this.a = (SVGAImageView) findViewById(R.id.view_svga);
        this.b = (RecycleImageView) findViewById(R.id.iv_bg);
        this.c = (MicUpCircleProgressBar) findViewById(R.id.iv_progress);
        ObjectAnimator r7 = g.a(this, View.SCALE_X, new float[]{1.0f, 0.8f});
        r7.setRepeatMode(1);
        ObjectAnimator r2 = g.a(this, View.SCALE_Y, new float[]{1.0f, 0.8f});
        r2.setRepeatMode(1);
        com.yy.base.ani.a.c(this.d, this, "");
        this.d.playTogether(new Animator[]{r7, r2});
        this.d.setDuration(200);
        this.d.addListener(new a(this));
    }

    @UiThread
    public void gc(@NonNull com.yy.hiyo.channel.plugins.micup.panel.countdown.a r4) {
        SVGAImageView r0 = this.a;
        if (r0 == null) goto L8;
        r0.setCallback(new b(this, r4));
        SVGAImageView r5 = this.a;
        if (r5 == null) goto L9;
        DyResLoader.a.m(r5, com.yy.hiyo.channel.plugins.micup.a.c, true);
        return;
    L9:
        return;
    }

    @UiThread
    public int getProgress() {
        MicUpCircleProgressBar r0 = this.c;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.getProgress();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @UiThread
    public void hc(@DrawableRes int r2) {
        this.b.setBackgroundResource(r2);
    }

    @UiThread
    public void jc(int r2, int r3) {
        this.c.d(r2, r3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        Object r0 = getTag();
        if ((r0 instanceof Integer) == true) goto L5;
    L12:
        this.d.cancel();
    L14:
        return super.onTouchEvent(r3);
    L5:
        if (((Integer) r0).intValue() != 1) goto L12;
        if (this.d.isRunning() == true) goto L14;
        if (r3.getAction() != 0) goto L14;
        this.d.cancel();
        this.d.start();
        goto L14
    }

    @UiThread
    public void setProgressVisibility(boolean r2) {
        MicUpCircleProgressBar r0 = this.c;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }
}
