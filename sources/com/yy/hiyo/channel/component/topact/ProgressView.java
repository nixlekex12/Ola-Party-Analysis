package com.yy.hiyo.channel.component.topact;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.weight.rclayout.RCRelativeLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ProgressView extends RCRelativeLayout {

    @NotNull
    public static final a m = null;

    @NotNull
    private final ProgressBar b;

    @NotNull
    private final View c;

    @NotNull
    private final View d;

    @NotNull
    private final YYImageView f;

    @NotNull
    private final ConstraintLayout.LayoutParams g;
    private float h;

    @Nullable
    private AnimatorSet i;
    private int j;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener k;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    public ProgressView(@Nullable Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r3, "attr");
        super(r2, r3);
        View.inflate(r2, R.layout.top_progress_layout, this);
        View r4 = findViewById(R.id.progressBar);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.progressBar)");
        this.b = (ProgressBar) r4;
        View r5 = findViewById(R.id.guide);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.guide)");
        this.c = r5;
        View r6 = findViewById(R.id.sweep_img);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.sweep_img)");
        this.f = (YYImageView) r6;
        View r7 = findViewById(R.id.ll_content);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.ll_content)");
        this.d = r7;
        ViewGroup.LayoutParams r8 = r5.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        this.g = (ConstraintLayout.LayoutParams) r8;
        setRadius(com.yy.appbase.f.k);
        this.k = new j(this);
        this.l = new k();
    }

    public static /* synthetic */ void S(ProgressView r0, ValueAnimator r1) {
        U(r0, r1);
    }

    public static /* synthetic */ void T(ValueAnimator r0) {
        Y(r0);
    }

    private static final void U(ProgressView r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "animator");
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Float");
        float r5 = ((Float) r4).floatValue();
        r2.b.setProgress((int) (100 * r5));
        r2.h = r5;
    }

    private static final void Y(ValueAnimator r1) {
        Intrinsics.checkNotNullParameter(r1, "animator");
        Object r2 = r1.getAnimatedValue();
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Float");
        ((Float) r2).floatValue();
    }

    public final void V(int r2, int r3) {
        this.j = r2;
        this.b.setProgressDrawable(x0.e(r2));
        this.f.setBackground(x0.e(r3));
    }

    public final void W(float r10, int r11) {
        X();
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.i = r0;
        com.yy.base.ani.a.c(r0, this, "");
        float r1 = this.h;
        if (r1 != r10) goto L5;
        boolean r4 = true;
    L7:
        if (r4 == true) goto L9;
        ValueAnimator r2 = com.yy.base.ani.h.ofFloat(new float[]{r1, r10});
        com.yy.base.ani.a.c(r2, this, "");
        r2.addUpdateListener(this.k);
        r2.setDuration(1000);
    L10:
        ValueAnimator r5 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, this.h});
        com.yy.base.ani.a.c(r5, this, "");
        r5.addUpdateListener(this.l);
        r5.setDuration(800);
        if (r11 == (-1)) goto L18;
        if (r11 > 0) goto L18;
        if (r2 == null) goto L16;
        AnimatorSet r12 = this.i;
        Intrinsics.e(r12);
        r12.play(r2).after(r5);
    L22:
        AnimatorSet r13 = this.i;
        if (r13 == null) goto L26;
        r13.start();
        return;
    L26:
        return;
    L16:
        m.l("ProgressView", "startProgressChange return", new Object[0]);
        return;
    L18:
        ValueAnimator r14 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 0.0f, r10});
        com.yy.base.ani.a.c(r14, this, "");
        r14.addUpdateListener(this.l);
        r14.setDuration(1600);
        r14.setRepeatCount(r11);
        AnimatorSet r15 = this.i;
        Intrinsics.e(r15);
        if (r2 == null) goto L21;
        r15.play(r2).after(r5).before(r14);
        goto L22
    L21:
        r15.play(r14);
        goto L22
    L9:
        r2 = null;
        goto L10
    L5:
        r4 = false;
        goto L7
    }

    public final void X() {
        AnimatorSet r0 = this.i;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        AnimatorSet r1 = this.i;
        if (r1 == null) goto L9;
        r1.removeAllListeners();
        return;
    }

    public final int getProgressDrawableId() {
        return this.j;
    }

    @Override // com.yy.weight.rclayout.RCRelativeLayout, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setStyle(int r2) {
        this.j = r2;
        this.b.setProgressDrawable(x0.e(r2));
    }
}
