package com.yy.hiyo.channel.plugins.chat.seat;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.hiyo.channel.component.seat.SeatAnimationManager;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;
import com.yy.hiyo.channel.plugins.chat.seat.item.ChatFiveSeatItem;
import com.yy.hiyo.channel.plugins.chat.seat.item.ChatSixSeatItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.yy.hiyo.channel.component.seat.holder.h<SeatItem> {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> M;

    @NotNull
    private final h N;

    @Nullable
    private AnimatorSet O;
    private boolean P;

    public static final class a implements Animator.AnimatorListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(d r0) {
            b(r0);
        }

        private static final void b(d r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (d.D0(r1) == true) goto L5;
        L9:
            d.E0(r1);
            return;
        L5:
            if (d.B0(r1).isAttachToWindow() == false) goto L9;
            AnimatorSet r0 = d.C0(r1);
            if (r0 == null) goto L11;
            d.F0(r1, r0);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            d.E0(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r5) {
            Intrinsics.checkNotNullParameter(r5, "animation");
            if (d.D0(this.a) == false) goto L14;
            HeadFrameImageView r6 = d.B0(this.a);
            boolean r0 = true;
            if (r6 != null) goto L7;
        L9:
            r0 = false;
        L10:
            if (r0 == false) goto L14;
            HeadFrameImageView r7 = d.B0(this.a);
            if (r7 == null) goto L16;
            final d r1 = this.a;
            r7.postDelayed(new c(r1), 80);
            return;
        L16:
            return;
        L7:
            if (r6.isAttachToWindow() != true) goto L9;
        L14:
            d.E0(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public d(@NotNull View r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3, @NotNull h r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r2, r3);
        this.M = r3;
        this.N = r4;
    }

    public static /* synthetic */ void A0(d r0, ValueAnimator r1) {
        H0(r0, r1);
    }

    public static final /* synthetic */ HeadFrameImageView B0(d r0) {
        return r0.g;
    }

    public static final /* synthetic */ AnimatorSet C0(d r0) {
        return r0.O;
    }

    public static final /* synthetic */ boolean D0(d r0) {
        return r0.P;
    }

    public static final /* synthetic */ void E0(d r0) {
        r0.K0();
    }

    public static final /* synthetic */ void F0(d r0, AnimatorSet r1) {
        r0.M0(r1);
    }

    private final AnimatorSet G0() {
        if (this.O != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.g, View.ROTATION, new float[]{10.0f, 40.0f}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r0, "ofFloat(mAvatar, View.RO…        .setDuration(200)");
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.g, View.ROTATION, new float[]{40.0f, 10.0f});
        r0.addUpdateListener(new com.yy.hiyo.channel.plugins.chat.seat.a(this));
        r1.setStartDelay(40);
        r1.addUpdateListener(new b(this));
        r1.addListener(new a(this));
        AnimatorSet r3 = com.yy.base.ani.f.a();
        this.O = r3;
        com.yy.base.ani.a.c(r3, this.itemView, "");
        AnimatorSet r4 = this.O;
        Intrinsics.e(r4);
        r4.playSequentially(new Animator[]{r0, r1});
    L5:
        AnimatorSet r2 = this.O;
        Intrinsics.e(r2);
        return r2;
    }

    private static final void H0(d r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.h = ((Float) r3).floatValue();
    }

    private static final void I0(d r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.h = ((Float) r3).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean J0() {
        SeatItem r0 = (SeatItem) getData();
        Boolean r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.hasUser());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L14;
        com.yy.hiyo.channel.component.seat.bean.c r3 = this.C;
        if (r3 == null) goto L12;
        r1 = Boolean.valueOf(r3.b());
    L12:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L14;
        return true;
    L14:
        return false;
    L5:
        r2 = null;
        goto L7
    }

    private final void K0() {
        this.g.setRotation(0.0f);
        this.h = 0.0f;
    }

    private final void L0() {
        if (this.P == true) goto L5;
        return;
    L5:
        if (this.N.a() == false) goto L11;
        AnimatorSet r0 = this.O;
        if (r0 == null) goto L12;
        r0.end();
        M0(r0);
        return;
    L12:
        return;
    }

    private final void M0(AnimatorSet r2) {
    L6:
        e = move-exception;
        m.e("ChatSeatHolder", e);
        return;
    L3:
        if (r2.isStarted() == true) goto L11;
        r2.start();     // Catch: Exception -> L6
        return;
    }

    private final void P0(boolean r1) {
        if (r1 == false) goto L4;
        N0(false);
        return;
    L4:
        O0();
    }

    public static /* synthetic */ void z0(d r0, ValueAnimator r1) {
        I0(r0, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected int J(@Nullable SeatItem r4) {
        if ((r4 instanceof ChatFiveSeatItem) == false) goto L5;
        G().setPadding(0, w0.d(3.0f), 0, w0.d(3.0f));
    L7:
        return w0.d(96.0f);
    L5:
        G().setPadding(0, 0, 0, 0);
        goto L7
    }

    public final void N0(boolean r4) {
        if (this.P == true) goto L5;
    L17:
        this.P = true;
        if (this.N.a() == false) goto L25;
        SeatAnimationManager r5 = this.y;
        if (r5 == null) goto L22;
        r5.M(true);
    L22:
        M0(G0());
        return;
    L25:
        return;
    L5:
        if (this.N.a() == false) goto L13;
        AnimatorSet r0 = this.O;
        boolean r2 = false;
        if (r0 != null) goto L9;
    L11:
        if (r2 == false) goto L13;
    L14:
        if (r4 == false) goto L24;
        L0();
        return;
    L24:
        return;
    L9:
        if (r0.isRunning() != true) goto L11;
        r2 = true;
    L13:
        if (this.N.a() == true) goto L17;
        goto L14
    }

    public final void O0() {
        if (this.P == true) goto L5;
        return;
    L5:
        this.P = false;
        SeatAnimationManager r1 = this.y;
        if (r1 == null) goto L8;
        r1.M(false);
    L8:
        AnimatorSet r0 = this.O;
        if (r0 == null) goto L11;
        r0.end();
    L11:
        this.O = null;
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void T() {
        super.T();
        P0(J0());
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void V() {
        if ((getData() instanceof ChatFiveSeatItem) == false) goto L7;
        StrokeTextView r0 = this.d;
        float r1 = 48.0f;
    L5:
        r0.setMaxWidth(w0.n(r1));
        return;
    L7:
        if ((getData() instanceof ChatSixSeatItem) == false) goto L9;
        r0 = this.d;
        r1 = 40.0f;
        goto L5
    L9:
        super.V();
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void W() {
        if ((getData() instanceof ChatFiveSeatItem) == false) goto L6;
    L4:
        this.f.setTextSize(9.0f);
        return;
    L6:
        if ((getData() instanceof ChatSixSeatItem) == true) goto L4;
        super.W();
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void X(@NotNull SeatItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.X(r2);
        P0(J0());
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void j0() {
        SeatSpeakWaveBean r0 = this.l.getData();
        com.yy.hiyo.channel.base.bean.speakwave.a r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.bean.speakwave.a r2 = r0.getThemeWaveParam();
    L6:
        if (r2 == null) goto L9;
        r2.c(this.N.c());
    L9:
        SeatSpeakWaveBean r3 = this.l.getData();
        if (r3 == null) goto L12;
        r1 = r3.getThemeWaveParam();
    L12:
        if (r1 == null) goto L15;
        r1.d(this.N.b());
    L15:
        super.j0();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        AnimatorSet r0 = this.O;
        if (r0 == null) goto L6;
        r0.end();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        if (this.P == false) goto L11;
        SeatItem r0 = (SeatItem) getData();
        if (r0 == null) goto L7;
        Boolean r1 = Boolean.valueOf(r0.hasUser());
    L9:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        boolean r2 = true;
    L12:
        P0(r2);
        return;
    L7:
        r1 = null;
    L11:
        r2 = false;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        X((SeatItem) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void v0() {
        if ((getData() instanceof ChatFiveSeatItem) == false) goto L7;
        StrokeTextView r0 = this.d;
        float r1 = 40.0f;
    L5:
        r0.setMaxWidth(w0.n(r1));
        return;
    L7:
        if ((getData() instanceof ChatSixSeatItem) == false) goto L9;
        r0 = this.d;
        r1 = 36.0f;
        goto L5
    L9:
        super.V();
    }
}
