package com.yy.hiyo.pk.video.business.progress;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import java.math.RoundingMode;
import java.text.NumberFormat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class IntegalView extends YYLinearLayout {

    @Nullable
    private ValueAnimator a;
    private int b;
    private int c;
    private int d;
    private long f;
    private int g;
    private boolean h;

    @Nullable
    private YYTextView i;
    private boolean j;

    @NotNull
    private final com.yy.hiyo.pk.databinding.d k;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ IntegalView a;
        final /* synthetic */ int b;

        a(IntegalView r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            IntegalView.u(this.a, this.b);
            YYTextView r4 = IntegalView.s(this.a);
            if (r4 == null) goto L7;
            r4.setTextSize(13.0f);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2);
            YYTextView r3 = IntegalView.s(this.a);
            if (r3 == null) goto L7;
            r3.setTextSize(18.0f);
            return;
        }
    }

    public IntegalView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        this.c = R.color.color_0076ff;
        this.d = R.drawable.video_pk_icon_charm_blue;
        this.h = true;
        this.j = true;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.pk.databinding.d r7 = com.yy.hiyo.pk.databinding.d.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ItemViewBinding::inflate)");
        this.k = r7;
        YYTextView r8 = r7.d;
        this.i = r8;
        if (r8 == null) goto L10;
        r8.setTextColor(x0.b(this.c));
    L10:
        r7.b.setImageResource(this.d);
        YYTextView r9 = r7.c;
        if (r9 == null) goto L14;
        r9.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
    L14:
        YYTextView r10 = r7.d;
        if (r10 == null) goto L21;
        r10.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L21:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = com.yy.hiyo.pk.databinding.d.c(r11, this, true);
        goto L7
    }

    private static final void A(IntegalView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "valueAnimator");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        r3.f = ((Integer) r5).intValue();
        NumberFormat r6 = p1.y(2);
        r6.setRoundingMode(RoundingMode.DOWN);
        YYTextView r0 = r3.i;
        if (r0 == null) goto L7;
        r0.setText(p1.u(r3.f, r6));
        return;
    }

    public static /* synthetic */ void r(IntegalView r0, ValueAnimator r1) {
        A(r0, r1);
    }

    public static final /* synthetic */ YYTextView s(IntegalView r0) {
        return r0.i;
    }

    public static final /* synthetic */ void u(IntegalView r0, long r1) {
        r0.f = r1;
    }

    private final void z(int r5) {
        if (this.j == true) goto L8;
        this.f = r5;
        YYTextView r6 = this.i;
        if (r6 == null) goto L25;
        r6.setTextSize(13.0f);
        NumberFormat r0 = p1.y(2);
        r0.setRoundingMode(RoundingMode.DOWN);
        r6.setText(p1.u(this.f, r0));
        return;
    L25:
        return;
    L8:
        ValueAnimator r1 = this.a;
        if (r1 == null) goto L11;
        r1.end();
    L11:
        ValueAnimator r2 = com.yy.base.ani.h.ofInt(new int[]{(int) this.f, r5});
        this.a = r2;
        com.yy.base.ani.a.c(r2, this, "");
        ValueAnimator r3 = this.a;
        if (r3 == null) goto L15;
        r3.setDuration(1000);
    L15:
        ValueAnimator r4 = this.a;
        if (r4 == null) goto L18;
        r4.addListener(new a(this, r5));
    L18:
        ValueAnimator r7 = this.a;
        if (r7 == null) goto L21;
        r7.addUpdateListener(new com.yy.hiyo.pk.video.business.progress.a(this));
    L21:
        ValueAnimator r8 = this.a;
        if (r8 == null) goto L26;
        r8.start();
        return;
    }

    public final int B(int r2) {
        int r0 = this.g;
        if (r0 != r2) goto L6;
        return 0;
    L6:
        int r1 = r2 - r0;
        this.g = r2;
        z(r2);
        return r1;
    }

    public final void C(int r2) {
        this.d = r2;
        this.k.b.setImageResource(r2);
    }

    public final void D(boolean r2) {
        if (r2 == true) goto L4;
        this.b = 1;
        this.c = R.color.color_bb2216;
        this.d = R.drawable.video_pk_icon_charm_red;
    L4:
        this.k.d.setVisibility(8);
        this.k.c.setVisibility(0);
        YYTextView r3 = this.k.c;
        this.i = r3;
        if (r3 == null) goto L7;
        r3.setTextColor(x0.b(this.c));
    L7:
        this.k.b.setImageResource(this.d);
    }

    public final void E(int r2) {
        this.c = r2;
        YYTextView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setTextColor(x0.b(r2));
        return;
    }

    public final void F(float r2) {
        this.k.c.setTextSize(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setSupportNumAnim(boolean r1) {
        this.j = r1;
    }
}
