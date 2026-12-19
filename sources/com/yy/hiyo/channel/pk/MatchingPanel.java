package com.yy.hiyo.channel.pk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import java.util.Arrays;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MatchingPanel extends l {

    @NotNull
    private final com.yy.appbase.floatnotice.b a;

    @NotNull
    private final View b;
    private YYTextView c;
    private YYImageView d;
    private YYImageView f;

    @NotNull
    private final j g;

    @Nullable
    private AnimatorSet h;

    @Nullable
    private com.yy.appbase.floatnotice.a i;

    public static final class a implements Animator.AnimatorListener {
        final /* synthetic */ MatchingPanel a;

        a(MatchingPanel r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYImageView r3 = MatchingPanel.W(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("mCenterIconBg");
            r3 = null;
        L5:
            r3.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYImageView r3 = MatchingPanel.V(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("mCenterIcon");
            r3 = null;
        L5:
            r3.setVisibility(0);
        }
    }

    public MatchingPanel(@NotNull Context r2, @NotNull com.yy.appbase.floatnotice.b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2);
        this.a = r3;
        View r4 = View.inflate(r2, R.layout.panel_vs_matching, null);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(context, R.layout.panel_vs_matching, null)");
        this.b = r4;
        this.g = k.b(new MatchingPanel$mCountDownTimer$2(this));
        setContent(r4);
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) r5;
        r6.width = -1;
        r6.height = w0.d(240.0f);
        r6.addRule(12);
        r4.setLayoutParams(r6);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
    }

    public static /* synthetic */ void U(MatchingPanel r0, View r1) {
        Z(r0, r1);
    }

    public static final /* synthetic */ YYImageView V(MatchingPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ YYImageView W(MatchingPanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ void X(MatchingPanel r0, long r1) {
        r0.d0(r1);
    }

    private static final void Z(MatchingPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Y();
        com.yy.appbase.floatnotice.a r3 = r1.i;
        if (r3 == null) goto L6;
        r1.a.Zr(r3);
        r1.getMCountDownTimer().i();
        return;
    }

    private final void c0() {
        AnimatorSet r0 = this.h;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.isRunning() == false) goto L7;
        return;
    L7:
        AnimatorSet r1 = this.h;
        if (r1 == null) goto L11;
        Intrinsics.e(r1);
        r1.setStartDelay(200);
        r1.start();
        return;
    L11:
        YYImageView r2 = this.d;
        YYImageView r4 = null;
        if (r2 != null) goto L14;
        Intrinsics.x("mCenterIcon");
        r2 = null;
    L14:
        ObjectAnimator r3 = g.d(r2, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.5f, 1.2f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{0.5f, 1.2f, 1.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.8f, 1.0f})}).setDuration(1000);
        Intrinsics.checkNotNullExpressionValue(r3, "ofPropertyValuesHolder(m…       .setDuration(1000)");
        r3.addListener(new a(this));
        YYImageView r11 = this.d;
        if (r11 != null) goto L17;
        Intrinsics.x("mCenterIcon");
        r11 = null;
    L17:
        ObjectAnimator r5 = g.b(r11, "rotation", new float[]{360.0f, 0.0f});
        r5.setDuration(1000);
        r5.setInterpolator(new LinearInterpolator());
        r5.setRepeatMode(1);
        r5.setRepeatCount(-1);
        r5.setStartDelay(1000);
        YYImageView r12 = this.f;
        if (r12 != null) goto L20;
        Intrinsics.x("mCenterIconBg");
    L21:
        ObjectAnimator r6 = g.d(r4, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 1.5f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 1.5f, 1.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.2f, 1.0f})});
        r6.setDuration(1000);
        r6.setInterpolator(new LinearInterpolator());
        r6.setRepeatMode(1);
        r6.setRepeatCount(-1);
        Intrinsics.checkNotNullExpressionValue(r6, "ofPropertyValuesHolder(m…imator.INFINITE\n        }");
        r6.setStartDelay(1000);
        AnimatorSet r7 = com.yy.base.ani.f.a();
        this.h = r7;
        Intrinsics.e(r7);
        r7.play(r3).with(r5).with(r6);
        r7.setStartDelay(200);
        r7.start();
        com.yy.base.ani.a.c(this.h, this, "");
        return;
    L20:
        r4 = r12;
        goto L21
    }

    private final void d0(long r5) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(x0.k(R.string.title_matching_tips));
        d0 r2 = d0.a;
        String r6 = String.format("(%1ss)", Arrays.copyOf(new Object[]{Long.valueOf(r5)}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
        SpannableStringBuilder r1 = new SpannableStringBuilder(r6);
        r1.setSpan(com.yy.weight.span.f.d().e(11).c(x0.b(R.color.color_ffffffff)).b(), 0, r1.length(), 17);
        r0.append(r1);
        YYTextView r7 = this.c;
        if (r7 != null) goto L5;
        Intrinsics.x("mTitle");
        r7 = null;
    L5:
        r7.setText(r0);
    }

    private final b getMCountDownTimer() {
        return (b) this.g.getValue();
    }

    private final void initView() {
        View r0 = findViewById(R.id.matching_title_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.matching_title_tv)");
        this.c = (YYTextView) r0;
        View r1 = findViewById(R.id.matching_center_icon);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.matching_center_icon)");
        this.d = (YYImageView) r1;
        View r2 = findViewById(R.id.matching_center_icon_bg);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.matching_center_icon_bg)");
        this.f = (YYImageView) r2;
        findViewById(R.id.matching_cancel_btn).setOnClickListener(new c(this));
    }

    public final void Y() {
        if (isShowing() == true) goto L5;
        return;
    L5:
        hide(true);
        AnimatorSet r0 = this.h;
        if (r0 == null) goto L9;
        r0.end();
        return;
    }

    public final void b0(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        if (isShowing() == false) goto L5;
        return;
    L5:
        r2.xc(this, true);
        c0();
    }

    public final void destroy() {
        Y();
        getMCountDownTimer().i();
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setNoticeData(@NotNull com.yy.appbase.floatnotice.a r6) {
        Intrinsics.checkNotNullParameter(r6, "notice");
        this.i = r6;
        if (r6.l() > 0) goto L5;
        return;
    L5:
        getMCountDownTimer().g(r6.l());
    }
}
