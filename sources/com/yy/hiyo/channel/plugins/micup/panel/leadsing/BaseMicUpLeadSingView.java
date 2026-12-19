package com.yy.hiyo.channel.plugins.micup.panel.leadsing;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.micup.widget.StepProgressView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.RelativePos;
import com.yy.weight.bubble.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseMicUpLeadSingView extends YYConstraintLayout {
    private StepProgressView d;
    private g f;
    private YYTextView g;
    private BubbleFrameLayout h;
    private Animator i;
    protected boolean j;

    public BaseMicUpLeadSingView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BaseMicUpLeadSingView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        t3();
        r3(r1);
        u3();
        setClipChildren(false);
    }

    private void t3() {
        View r0 = View.inflate(getContext(), R.layout.view_mic_up_pop_channel, null);
        this.g = (YYTextView) r0.findViewById(R.id.tv_tip);
        BubbleFrameLayout r1 = (BubbleFrameLayout) r0.findViewById(R.id.pop_container);
        this.h = r1;
        r1.setFillColor(Color.parseColor("#FF25D572"));
        this.h.setCornerRadius(w0.d(5.0f));
        g r2 = new g(r0, this.h);
        this.f = r2;
        r2.l(false);
        this.f.m(false);
    }

    private void u3() {
        this.d = (StepProgressView) View.inflate(getContext(), R.layout.view_mic_up_progress_channel, this).findViewById(R.id.progress_bar);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.j = true;
        super.onDetachedFromWindow();
    }

    protected abstract void r3(Context r1);

    protected void s3() {
        g r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        Animator r1 = this.i;
        if (r1 == null) goto L11;
        r1.cancel();
        this.i = null;
        return;
    L11:
        return;
    L5:
        if (r0.isShowing() == false) goto L7;
        this.f.dismiss();
        goto L7
    }

    @UiThread
    protected void setMaxProgress(int r2) {
        StepProgressView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setMaxValue(r2);
        return;
    }

    @UiThread
    protected void setProgress(int r2) {
        StepProgressView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setValue(r2);
        return;
    }

    protected void v3(@NonNull View r4, @StringRes int r5) {
        if (this.j == false) goto L5;
        return;
    L5:
        this.g.setText(x0.k(r5));
        this.f.q(r4, BubbleStyle.ArrowDirection.Right);
        Animator r6 = this.i;
        if (r6 == null) goto L8;
        r6.cancel();
        this.i = null;
    L8:
        ObjectAnimator r7 = com.yy.base.ani.g.b(this.h, "translationX", new float[]{-w0.d(20.0f), 0.0f});
        r7.setRepeatCount(-1);
        r7.setRepeatMode(2);
        r7.setDuration(500);
        r7.start();
        this.i = r7;
    }

    protected void w3(@NonNull View r4, @StringRes int r5) {
        if (this.j == false) goto L5;
        return;
    L5:
        this.g.setText(p1.v(r5, new Object[0]));
        this.g.setAutoLinkMask(2);
        RelativePos r6 = new RelativePos(0, 2);
        this.f.p(w0.d(55.0f));
        this.f.s(r4, r6, 0, w0.d(5.0f));
    }
}
