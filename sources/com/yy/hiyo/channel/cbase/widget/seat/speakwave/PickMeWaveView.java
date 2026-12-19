package com.yy.hiyo.channel.cbase.widget.seat.speakwave;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.callback.f;
import com.yy.base.ani.g;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.weight.image.CircleImageView;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class PickMeWaveView extends YYFrameLayout implements com.yy.hiyo.channel.cbase.widget.seat.speakwave.a {

    @NotNull
    private final com.yy.hiyo.channel.cbase.widget.seat.speakwave.b a;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private RecycleImageView c;

    @NotNull
    private final CircleImageView d;

    @NotNull
    private final j f;

    @Nullable
    private AnimatorSet g;

    @Nullable
    private AnimatorSet h;
    private boolean i;
    private boolean j;
    private boolean k;

    @NotNull
    private final Animator.AnimatorListener l;

    @NotNull
    private final Animator.AnimatorListener m;

    public static final class a extends f {
        final /* synthetic */ PickMeWaveView a;

        a(PickMeWaveView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            PickMeWaveView.jc(this.a).setVisibility(4);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            PickMeWaveView.jc(this.a).setVisibility(4);
        }
    }

    public static final class b extends f {
        final /* synthetic */ PickMeWaveView a;

        b(PickMeWaveView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            PickMeWaveView.pc(this.a, false);
            PickMeWaveView.lc(this.a).setVisibility(4);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            PickMeWaveView.pc(this.a, false);
            PickMeWaveView.lc(this.a).setVisibility(4);
            if (PickMeWaveView.hc(this.a) == false) goto L6;
            return;
        L6:
            if (PickMeWaveView.mc(this.a) == false) goto L9;
            PickMeWaveView.qc(this.a);
            return;
        }
    }

    public PickMeWaveView(@NotNull Context r5, @NotNull com.yy.hiyo.channel.cbase.widget.seat.speakwave.b r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r5);
        this.a = r6;
        RecycleImageView r7 = new RecycleImageView(r5);
        this.b = r7;
        this.c = new RecycleImageView(r5);
        CircleImageView r0 = new CircleImageView(r5);
        this.d = r0;
        this.f = k.b(new PickMeWaveView$kvoBinder$2(this));
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r7.setLayoutParams(new FrameLayout.LayoutParams(w0.d(56.0f), w0.d(56.0f)));
        this.c.setLayoutParams(new FrameLayout.LayoutParams(w0.d(56.0f), w0.d(56.0f)));
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(w0.d(59.0f), w0.d(59.0f));
        r8.topMargin = -w0.d(1.5f);
        r0.setLayoutParams(r8);
        addView(r7);
        addView(this.c);
        addView(r0);
        xc(false);
        this.l = new a(this);
        this.m = new b(this);
    }

    private final void Ac() {
        this.d.setVisibility(0);
    }

    public static /* synthetic */ void gc(PickMeWaveView r0) {
        wc(r0);
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    public static final /* synthetic */ boolean hc(PickMeWaveView r0) {
        return r0.k;
    }

    public static final /* synthetic */ RecycleImageView jc(PickMeWaveView r0) {
        return r0.b;
    }

    public static final /* synthetic */ RecycleImageView lc(PickMeWaveView r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean mc(PickMeWaveView r0) {
        return r0.j;
    }

    public static final /* synthetic */ void pc(PickMeWaveView r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void qc(PickMeWaveView r0) {
        r0.uc();
    }

    private final void uc() {
        if (this.i == false) goto L5;
        return;
    L5:
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L8;
        r0.removeAllListeners();
    L8:
        AnimatorSet r1 = this.g;
        if (r1 == null) goto L11;
        r1.cancel();
    L11:
        AnimatorSet r2 = this.h;
        if (r2 == null) goto L14;
        r2.removeAllListeners();
    L14:
        AnimatorSet r3 = this.h;
        if (r3 == null) goto L17;
        r3.cancel();
    L17:
        this.i = true;
        this.b.setVisibility(0);
        ObjectAnimator r4 = g.a(this.b, FrameLayout.SCALE_X, new float[]{1.0f, 1.6f});
        ObjectAnimator r5 = g.a(this.b, FrameLayout.SCALE_Y, new float[]{1.0f, 1.6f});
        ObjectAnimator r6 = g.a(this.b, FrameLayout.ALPHA, new float[]{1.0f, 0.7f});
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.b(r7, this.b, "PickMeWaveView_ivSpeaking");
        r7.setDuration(800);
        r7.playTogether(new Animator[]{r4, r5, r6});
        r7.removeAllListeners();
        r7.addListener(this.l);
        r7.start();
        this.g = r7;
        ObjectAnimator r8 = g.a(this.c, FrameLayout.SCALE_X, new float[]{1.0f, 1.6f});
        ObjectAnimator r9 = g.a(this.c, FrameLayout.SCALE_Y, new float[]{1.0f, 1.6f});
        ObjectAnimator r10 = g.a(this.c, FrameLayout.ALPHA, new float[]{1.0f, 0.7f});
        AnimatorSet r11 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.b(r11, this.c, "PickMeWaveView_ivSpeaking1");
        r11.setDuration(800);
        r11.playTogether(new Animator[]{r8, r9, r10});
        r11.removeAllListeners();
        r11.addListener(this.m);
        r11.setStartDelay(300);
        r11.start();
        this.h = r11;
        this.c.postDelayed(new c(this), 300);
        m.l("animator", "updateSpeaking", new Object[0]);
        Ac();
    }

    private static final void wc(PickMeWaveView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.i == false) goto L6;
        r1.c.setVisibility(0);
        return;
    }

    private final void xc(boolean r2) {
        if (this.i == false) goto L6;
        if (r2 == false) goto L6;
        return;
    L6:
        if (r2 == true) goto L8;
        this.i = false;
    L8:
        this.b.setVisibility(4);
        this.c.setVisibility(4);
        this.d.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void B8() {
        this.j = true;
        uc();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void Y() {
        this.j = false;
        xc(false);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void destroy() {
        this.j = false;
        this.k = true;
        xc(false);
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L5;
        r0.removeAllListeners();
    L5:
        AnimatorSet r1 = this.h;
        if (r1 == null) goto L8;
        r1.removeAllListeners();
    L8:
        this.c.clearAnimation();
        this.b.clearAnimation();
        getKvoBinder().a();
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.widget.seat.speakwave.b getCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_speak_sex", sourceClass = SeatSpeakWaveBean.class, thread = 1)
    public final void onSexChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Integer r4 = (Integer) r3.o();
        if (r4 == null) goto L14;
        CircleImageView r0 = this.d;
        if (r4.intValue() != 0) goto L7;
        int r1 = R.color.color_FF4684;
    L8:
        r0.setImageDrawable(x0.e(r1));
        if (r4.intValue() != 0) goto L11;
        int r5 = R.drawable.bg_pickme_speak_red;
    L12:
        Drawable r6 = x0.e(r5);
        this.b.setImageDrawable(r6);
        this.c.setImageDrawable(r6);
        return;
    L11:
        r5 = R.drawable.bg_pickme_speak_blue;
        goto L12
    L7:
        r1 = R.color.color_2EEAFF;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void p9(boolean r2) {
        this.j = false;
        xc(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void setData(@NotNull SeatSpeakWaveBean r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.d.setVisibility(4);
        getKvoBinder().a();
        getKvoBinder().d(r3);
    }
}
