package com.yy.hiyo.wallet.base.giftbox;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.g;

/* JADX INFO: loaded from: classes9.dex */
public class GiftSweepImageView extends YYImageView implements g.a {
    private int d;
    private ObjectAnimator f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ int a;
        final /* synthetic */ GiftSweepImageView b;

        a(GiftSweepImageView r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            int r3 = GiftSweepImageView.h(this.b);
            int r0 = this.a;
            if (r3 <= r0) goto L7;
            if (r0 == (-1)) goto L7;
            return;
        L7:
            if (this.b.isAttachToWindow() == false) goto L11;
            GiftSweepImageView.i(this.b);
            this.b.setVisibility(4);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            super.onAnimationStart(r2);
            this.b.setVisibility(0);
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ int a;
        final /* synthetic */ GiftSweepImageView b;

        b(GiftSweepImageView r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            int r3 = GiftSweepImageView.h(this.b);
            int r0 = this.a;
            if (r3 <= r0) goto L7;
            if (r0 == (-1)) goto L7;
            return;
        L7:
            if (this.b.isAttachToWindow() == false) goto L11;
            GiftSweepImageView.i(this.b);
            this.b.setVisibility(4);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            super.onAnimationStart(r2);
            this.b.setVisibility(0);
        }
    }

    public GiftSweepImageView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        addListener(this);
    }

    static /* synthetic */ int h(GiftSweepImageView r0) {
        return r0.d;
    }

    static /* synthetic */ void i(GiftSweepImageView r0) {
        r0.o();
    }

    private void k() {
        if (this.f == null) goto L5;
        setTranslationX(0.0f);
        this.f.cancel();
        this.f.removeAllListeners();
    L5:
        this.f = null;
    }

    @NonNull
    private ObjectAnimator l(View r6, int r7, boolean r8) {
        PropertyValuesHolder r9 = PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).leftMargin, r7});
        if (r8 == false) goto L7;
        return com.yy.base.ani.g.d(r6, new PropertyValuesHolder[]{r9, PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f, 0.0f})});
    L7:
        return com.yy.base.ani.g.d(r6, new PropertyValuesHolder[]{r9});
    }

    private void o() {
        ObjectAnimator r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        this.d++;
        r0.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void j() {
        this.j = false;
        k();
    }

    public void m(int r3, int r4) {
        this.d = 0;
        this.j = true;
        this.g = r3;
        this.h = r4;
        this.i = false;
        if (this.f != null) goto L6;
        ObjectAnimator r5 = l(this, r4, false);
        this.f = r5;
        r5.addListener(new a(this, r3));
        this.f.setStartDelay(500);
        this.f.setDuration(1200);
        o();
        return;
    }

    public void n(int r2, int r3, boolean r4) {
        this.d = 0;
        this.j = true;
        this.i = r4;
        if (this.f != null) goto L6;
        ObjectAnimator r5 = l(this, r3, r4);
        this.f = r5;
        r5.addListener(new b(this, r2));
        this.f.setStartDelay(500);
        this.f.setDuration(1200);
        o();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public /* synthetic */ void onStartAnimation(g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewInvisible(g r1) {
        k();
        this.k = true;
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewVisible(g r3) {
        if (this.j == true) goto L5;
    L7:
        this.k = false;
        return;
    L5:
        if (this.k == false) goto L7;
        n(this.g, this.h, this.i);
        goto L7
    }
}
