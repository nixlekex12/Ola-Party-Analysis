package com.yy.hiyo.channel.plugins.radio.video.top.gift;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.f;
import com.yy.hiyo.mvp.base.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoGiftContributionView extends YYLinearLayout implements g, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    public static final a g = null;
    private YYTextView a;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.video.top.gift.a b;
    private long c;
    private boolean d;

    @Nullable
    private Runnable f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public VideoGiftContributionView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        A();
    }

    public VideoGiftContributionView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        A();
    }

    private final void A() {
        View.inflate(getContext(), R.layout.layout_channel_radio_video_gift_contribution, this);
        View r0 = findViewById(R.id.mCharmTv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<YYTextView>(R.id.mCharmTv)");
        this.a = (YYTextView) r0;
        setBackgroundResource(R.drawable.bg_4d000000_20dp);
        YYTextView r1 = this.a;
        if (r1 != null) goto L5;
        Intrinsics.x("mCharmTv");
        r1 = null;
    L5:
        r1.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        setGravity(16);
        setMinimumWidth(w0.d(50.0f));
        setOrientation(0);
        setOnClickListener(new b(this));
    }

    private static final void B(VideoGiftContributionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.radio.video.top.gift.a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.v7();
        return;
    }

    private static final void E(VideoGiftContributionView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        YYTextView r0 = r3.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mCharmTv");
        r0 = null;
    L5:
        r0.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r0.setFocusableInTouchMode(true);
        r0.setFocusable(true);
        r0.requestFocus();
        r3.f = null;
    }

    private final void F() {
        final ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L5;
        int r1 = r0.width;
    L6:
        final int r2 = l.c(r1, getMeasuredWidth());
        int r3 = w0.d(110.0f);
        if (r2 < r3) goto L10;
        J(r3);
        return;
    L10:
        if (r0 == null) goto L15;
        if (r2 <= 0) goto L13;
        final int r4 = r3 - r2;
        ValueAnimator r5 = h.ofFloat(new float[]{0.0f, 1.0f});
        Intrinsics.checkNotNullExpressionValue(r5, "animator");
        z(r5, "");
        r5.setInterpolator(new AccelerateInterpolator());
        r5.setDuration(300);
        r5.addUpdateListener(new d(r2, r4, r0, this));
        r5.start();
        return;
    L13:
        J(r3);
        return;
    L15:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private static final void H(int r1, int r2, ViewGroup.LayoutParams r3, VideoGiftContributionView r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "animation");
        Object r6 = r5.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        r3.width = (int) (r1 + (((Float) r6).floatValue() * r2));
        Intrinsics.checkNotNullExpressionValue(r3, "params");
        r4.K(r3);
    }

    private final void J(int r2) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L6;
        r0.width = r2;
        setLayoutParams(r0);
        return;
    }

    private final void K(ViewGroup.LayoutParams r1) {
        setLayoutParams(r1);
    }

    public static /* synthetic */ void r(VideoGiftContributionView r0) {
        E(r0);
    }

    public static /* synthetic */ void s(int r0, int r1, ViewGroup.LayoutParams r2, VideoGiftContributionView r3, ValueAnimator r4) {
        H(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void u(VideoGiftContributionView r0, View r1) {
        B(r0, r1);
    }

    private final void z(Animator r1, String r2) {
        com.yy.base.ani.a.c(r1, this, r2);
    }

    public void C() {
        if (this.d == true) goto L5;
        return;
    L5:
        this.d = false;
        setBackgroundResource(R.drawable.bg_4d000000_20dp);
        YYTextView r0 = this.a;
        if (r0 != null) goto L8;
        Intrinsics.x("mCharmTv");
        r0 = null;
    L8:
        r0.setText(s0.a.d(this.c));
        r0.setTextColor(x0.b(R.color.color_ffec87));
        J(-2);
    }

    public void D(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "text");
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        if (this.d == true) goto L16;
        this.d = true;
        setBackgroundResource(r3);
        YYTextView r5 = this.a;
        if (r5 != null) goto L10;
        Intrinsics.x("mCharmTv");
        r5 = null;
    L10:
        r5.setText(r4);
        r5.setTextColor(x0.b(R.color.common_white_text));
        F();
        Runnable r6 = this.f;
        if (r6 == null) goto L13;
        u.Y(r6);
    L13:
        Runnable r7 = new c(this);
        this.f = r7;
        u.X(r7, 2000);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.c = 0;
        YYTextView r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mCharmTv");
        r0 = null;
    L5:
        r0.setText(s0.a.d(this.c));
        this.b = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable r0 = this.f;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        this.f = null;
    }

    public void setCharmCount(long r4) {
        if (r4 != this.c) goto L6;
        m.l("VideoGiftContributionView", "setCharmCount same return " + r4, new Object[0]);
        return;
    L6:
        this.c = r4;
        if (this.d == false) goto L9;
        return;
    L9:
        YYTextView r5 = this.a;
        if (r5 != null) goto L12;
        Intrinsics.x("mCharmTv");
        r5 = null;
    L12:
        r5.setText(s0.a.d(this.c));
    }

    public void setPresenter(@NotNull com.yy.hiyo.channel.plugins.radio.video.top.gift.a r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.b = r2;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.plugins.radio.video.top.gift.a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
