package com.yy.hiyo.channel.pk;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.weight.CircleProgressView;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MatchingTipView extends YYFrameLayout {
    private CircleProgressView a;
    private View b;

    @Nullable
    private com.yy.appbase.floatnotice.b c;

    @Nullable
    private com.yy.appbase.floatnotice.a d;

    @Nullable
    private ObjectAnimator f;

    @NotNull
    private final j g;

    @JvmOverloads
    public MatchingTipView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MatchingTipView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.g = k.b(new MatchingTipView$mCountDownTimer$2(this));
        LayoutInflater.from(r2).inflate(R.layout.view_vs_matching, this, true);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(w0.d(35.0f), w0.d(35.0f));
        r5.gravity = 17;
        setLayoutParams(r5);
        initView();
        setOnClickListener(new d(this));
    }

    public /* synthetic */ MatchingTipView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(MatchingTipView r0, View r1) {
        hc(r0, r1);
    }

    private final b getMCountDownTimer() {
        return (b) this.g.getValue();
    }

    private static final void hc(MatchingTipView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.appbase.floatnotice.a r2 = r0.d;
        if (r2 == null) goto L8;
        com.yy.appbase.floatnotice.b r3 = r0.c;
        if (r3 == null) goto L9;
        r3.BE(r2);
        return;
    L9:
        return;
    }

    private final void initView() {
        View r0 = findViewById(R.id.matching_progress_bar);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.matching_progress_bar)");
        this.a = (CircleProgressView) r0;
        View r1 = findViewById(R.id.matching_progress_center_iv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.matching_progress_center_iv)");
        this.b = r1;
    }

    public static final /* synthetic */ com.yy.appbase.floatnotice.b jc(MatchingTipView r0) {
        return r0.c;
    }

    public static final /* synthetic */ CircleProgressView lc(MatchingTipView r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.appbase.floatnotice.a mc(MatchingTipView r0) {
        return r0.d;
    }

    private final void startAnim() {
        if (this.f != null) goto L8;
        View r0 = this.b;
        if (r0 != null) goto L7;
        Intrinsics.x("mIconIv");
        r0 = null;
    L7:
        ObjectAnimator r1 = g.b(r0, "rotation", new float[]{0.0f, 360.0f});
        r1.setDuration(1000);
        r1.setInterpolator(new LinearInterpolator());
        r1.setRepeatMode(1);
        r1.setRepeatCount(-1);
        this.f = r1;
    L8:
        ObjectAnimator r2 = this.f;
        Intrinsics.e(r2);
        r2.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMCountDownTimer().f();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMCountDownTimer().e();
    }

    public final void setNoticeData(@NotNull com.yy.appbase.floatnotice.a r4) {
        Intrinsics.checkNotNullParameter(r4, "notice");
        this.d = r4;
        CircleProgressView r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mMatchingProgressBar");
        r0 = null;
    L5:
        r0.setMax((int) r4.l());
        getMCountDownTimer().g(r4.l());
        startAnim();
    }

    public final void setOnMatchListener(@Nullable com.yy.appbase.floatnotice.b r1) {
        this.c = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L6;
        getMCountDownTimer().i();
        return;
    }
}
