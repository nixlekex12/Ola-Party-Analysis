package com.yy.hiyo.wallet.prop.gift.ui.flymic;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Point;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;

/* JADX INFO: loaded from: classes9.dex */
public class b extends YYConstraintLayout {
    private final int d;
    private int f;
    private int g;
    private int h;
    private com.yy.hiyo.wallet.prop.gift.ui.flymic.c i;
    private int j;
    private int k;
    private int l;
    private int m;
    private float n;
    private float o;
    private RecycleImageView p;
    private YYTextView q;
    private int r;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            super.onAnimationStart(r2);
            this.a.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.flymic.b$b, reason: collision with other inner class name */
    class C2528b extends AnimatorListenerAdapter {
        final /* synthetic */ b a;

        C2528b(b r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            b.r3(this.a).a(this.a);
            m.l("FlyMicView", "", new Object[0]);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ b a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.s3(this.a.a);
            }
        }

        c(b r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            u.X(new a(this), 128);
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            b.r3(this.a).a(this.a);
        }
    }

    public b(Context r3, com.yy.hiyo.wallet.prop.gift.ui.flymic.d r4, Point r5, Point r6, int r7) {
        super(r3);
        LayoutInflater.from(r3).inflate(R.layout.layout_fly_mic_view, this);
        this.p = (RecycleImageView) findViewById(R.id.fly_img);
        this.q = (YYTextView) findViewById(R.id.tv_combo);
        this.i = r4;
        this.r = r7;
        this.h = w0.g(r3);
        this.g = w0.j(r3);
        if (r5 == null) goto L6;
        if (r6 == null) goto L6;
        this.k = r6.x;
        this.l = r6.y;
        this.f = r5.x;
        this.j = r5.y;
    L6:
        if (r7 != 0) goto L8;
        int r8 = f.i;
    L9:
        this.d = r8;
        setLayoutParams(new FrameLayout.LayoutParams(r8, r8));
        FrameLayout.LayoutParams r9 = (FrameLayout.LayoutParams) getLayoutParams();
        r9.setMarginStart(this.f - (r8 / 2));
        r9.topMargin = this.j - (r8 / 2);
        setVisibility(8);
        return;
    L8:
        r8 = f.f;
        goto L9
    }

    private AnimatorSet getEnterAnim() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "Gift_FlyMicVie");
        if (this.m != 1) goto L5;
        float r1 = (((this.h >> 1) - this.j) - this.d) * 0.7f;
    L6:
        this.o = r1;
        int r2 = (this.g / 2) - this.f;
        if (e0.i() == false) goto L9;
        r2 = -((this.g / 2) - this.f);
    L9:
        ObjectAnimator r3 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, r2}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{0.0f, this.o})});
        ObjectAnimator r4 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.0f, 0.5f, 0.18f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.0f, 0.5f, 0.18f})});
        if (this.m != 1) goto L12;
        float r5 = 0.56f;
    L13:
        this.n = r5;
        ObjectAnimator r6 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.18f, r5}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.18f, this.n})});
        r4.setDuration(500);
        r3.setDuration(800);
        r6.setDuration(800);
        r0.play(r3).after(r4).with(r6);
        setVisibility(0);
        r0.addListener(new c(this));
        return r0;
    L12:
        r5 = 0.8f;
        goto L13
    L5:
        r1 = ((this.h >> 1) - this.j) - this.d;
        goto L6
    }

    private AnimatorSet getNewEnterAnim() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "Gift_FlyMicVie");
        this.o = -f.h;
        if (this.r != 3) goto L5;
        this.o = ((this.h >> 1) - this.j) - this.d;
    L5:
        ObjectAnimator r5 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.88f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.88f})});
        ObjectAnimator r6 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{2.0f, 1.3f, 2.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{2.0f, 1.3f, 2.0f})});
        int r8 = (this.g / 2) - this.f;
        if (e0.i() == false) goto L8;
        r8 = -r8;
    L8:
        ObjectAnimator r9 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, r8}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{0.0f, this.o}), PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.88f, 2.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.88f, 2.0f})});
        r5.setDuration(100);
        r9.setDuration(700);
        r6.setDuration(367);
        int r12 = this.r;
        if (r12 == 1) goto L13;
        if (r12 == 3) goto L13;
        r0.play(r9).after(r5);
    L14:
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, this, "Gift_FlyMicVie");
        int r10 = this.k - this.f;
        if (e0.i() == false) goto L17;
        r10 = -r10;
    L17:
        ObjectAnimator r3 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r10}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{this.l - this.j}), PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{2.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{2.0f, 1.0f})});
        ObjectAnimator r11 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.9f, 1.15f, 0.5f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.9f, 1.15f, 0.5f})});
        ObjectAnimator r2 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        r11.setDuration(600);
        r3.setDuration(566);
        r2.setDuration(100);
        r2.setStartDelay(500);
        r7.play(r11).after(r3).with(r2);
        AnimatorSet r4 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r4, this, "Gift_FlyMicVie");
        r4.setStartDelay(433);
        r4.play(r0).before(r7);
        r0.addListener(new a(this));
        r4.addListener(new C2528b(this));
        return r4;
    L13:
        r0.play(r9).after(r5).before(r6);
        goto L14
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.flymic.c r3(b r0) {
        return r0.i;
    }

    static /* synthetic */ void s3(b r0) {
        r0.u3();
    }

    private void u3() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "Gift_FlyMicVie");
        int r1 = this.k - this.f;
        if (e0.i() == false) goto L5;
        r1 = -r1;
    L5:
        ObjectAnimator r2 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r1}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{this.l - this.j})});
        ObjectAnimator r3 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{this.n, 0.24f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{this.n, 0.24f})});
        ObjectAnimator r4 = g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.24f, 0.5f, 0.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.24f, 0.5f, 0.0f})});
        r4.setDuration(500);
        r2.setDuration(800);
        r3.setDuration(800);
        r0.play(r2).with(r3).before(r4);
        r0.addListener(new d(this));
        r0.start();
    }

    public int getAnimType() {
        return this.r;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setComboNum(SpannableStringBuilder r3) {
        this.q.setVisibility(0);
        this.q.setText(r3);
    }

    public void setGiftType(int r1) {
        this.m = r1;
    }

    public void t3() {
        if (this.r != 0) goto L5;
        AnimatorSet r0 = getEnterAnim();
    L6:
        r0.start();
        setAlpha(1.0f);
        return;
    L5:
        r0 = getNewEnterAnim();
        goto L6
    }

    public void v3(String r3) {
        com.yy.base.imageloader.g.Q(this.p, r3 + x1.r());
    }
}
