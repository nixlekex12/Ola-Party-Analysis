package com.yy.hiyo.channel.cbase.widget.seat.speakwave;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.ani.f;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends YYFrameLayout implements com.yy.hiyo.channel.cbase.widget.seat.speakwave.a {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.channel.cbase.widget.seat.speakwave.b a;

    @Nullable
    private SeatSpeakWaveBean b;
    private boolean c;
    private boolean d;

    @Nullable
    private AnimatorSet f;

    @Nullable
    private AnimatorSet g;

    @Nullable
    private String h;

    @Nullable
    private String i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final RecycleImageView k;

    @NotNull
    private final Animator.AnimatorListener l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            if (e.hc(this.a) == false) goto L5;
            return;
        L5:
            e.jc(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            if (e.hc(this.a) == false) goto L5;
            return;
        L5:
            e.jc(this.a);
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

    static {
        m = new a(null);
    }

    public e(@NotNull Context r2, @NotNull com.yy.hiyo.channel.cbase.widget.seat.speakwave.b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.a = r3;
        RecycleImageView r4 = new RecycleImageView(r2);
        this.j = r4;
        RecycleImageView r0 = new RecycleImageView(r2);
        this.k = r0;
        this.l = new b(this);
        addView(r4);
        addView(r0);
    }

    public static /* synthetic */ void gc(e r0) {
        uc(r0);
    }

    public static final /* synthetic */ boolean hc(e r0) {
        return r0.c;
    }

    public static final /* synthetic */ void jc(e r0) {
        r0.wc();
    }

    private final void lc() {
        SeatSpeakWaveBean r0 = this.b;
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.bean.speakwave.a r2 = r0.getThemeWaveParam();
        if (r2 == null) goto L7;
        String r3 = r2.a();
    L9:
        if (TextUtils.isEmpty(r3) == true) goto L31;
        String r4 = this.h;
        SeatSpeakWaveBean r5 = this.b;
        if (r5 == null) goto L15;
        com.yy.hiyo.channel.base.bean.speakwave.a r6 = r5.getThemeWaveParam();
        if (r6 == null) goto L15;
        String r7 = r6.a();
    L17:
        if (p1.k(r4, r7) == true) goto L32;
        RecycleImageView r8 = this.j;
        SeatSpeakWaveBean r9 = this.b;
        if (r9 == null) goto L23;
        com.yy.hiyo.channel.base.bean.speakwave.a r10 = r9.getThemeWaveParam();
        if (r10 == null) goto L23;
        String r11 = r10.a();
    L24:
        g.R(r8, r11, R.drawable.theme_room_disco_speak_default_blue);
        SeatSpeakWaveBean r12 = this.b;
        if (r12 == null) goto L29;
        com.yy.hiyo.channel.base.bean.speakwave.a r13 = r12.getThemeWaveParam();
        if (r13 == null) goto L29;
        String r14 = r13.a();
    L30:
        this.h = r14;
    L29:
        r14 = null;
    L23:
        r11 = null;
    L32:
        SeatSpeakWaveBean r15 = this.b;
        if (r15 == null) goto L37;
        com.yy.hiyo.channel.base.bean.speakwave.a r16 = r15.getThemeWaveParam();
        if (r16 == null) goto L37;
        String r17 = r16.b();
    L39:
        if (TextUtils.isEmpty(r17) == true) goto L60;
        String r18 = this.i;
        SeatSpeakWaveBean r19 = this.b;
        if (r19 == null) goto L45;
        com.yy.hiyo.channel.base.bean.speakwave.a r20 = r19.getThemeWaveParam();
        if (r20 == null) goto L45;
        String r21 = r20.b();
    L47:
        if (p1.k(r18, r21) == true) goto L62;
        RecycleImageView r22 = this.k;
        SeatSpeakWaveBean r23 = this.b;
        if (r23 == null) goto L53;
        com.yy.hiyo.channel.base.bean.speakwave.a r24 = r23.getThemeWaveParam();
        if (r24 == null) goto L53;
        String r25 = r24.b();
    L54:
        g.R(r22, r25, R.drawable.theme_room_disco_speak_default_red);
        SeatSpeakWaveBean r26 = this.b;
        if (r26 == null) goto L59;
        com.yy.hiyo.channel.base.bean.speakwave.a r27 = r26.getThemeWaveParam();
        if (r27 == null) goto L59;
        r1 = r27.b();
    L59:
        this.i = r1;
        return;
    L53:
        r25 = null;
        goto L54
    L62:
        return;
    L45:
        r21 = null;
        goto L47
    L60:
        this.k.setImageDrawable(x0.e(R.drawable.theme_room_disco_speak_default_red));
        return;
    L37:
        r17 = null;
    L15:
        r7 = null;
        goto L17
    L31:
        this.j.setImageDrawable(x0.e(R.drawable.theme_room_disco_speak_default_blue));
    L7:
        r3 = null;
        goto L9
    }

    private final void mc() {
        AnimatorSet r0 = this.f;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.removeAllListeners();
        AnimatorSet r1 = this.f;
        Intrinsics.e(r1);
        r1.cancel();
    L5:
        AnimatorSet r2 = this.g;
        if (r2 == null) goto L9;
        Intrinsics.e(r2);
        r2.removeAllListeners();
        AnimatorSet r3 = this.g;
        Intrinsics.e(r3);
        r3.cancel();
        return;
    }

    private final void pc(AnimatorSet r2) {
    L6:
        e = move-exception;
        m.e("ThemeSpeakWaveView", e);
        return;
    L3:
        if (r2.isStarted() == true) goto L11;
        r2.start();     // Catch: Exception -> L6
        return;
    }

    private final void qc() {
        SeatSpeakWaveBean r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.c == true) goto L13;
        Intrinsics.e(r0);
        if (this.d == false) goto L10;
        return;
    L10:
        mc();
        this.d = true;
        this.j.setVisibility(0);
        lc();
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.j, View.SCALE_X, new float[]{1.0f, 1.5f});
        ObjectAnimator r3 = com.yy.base.ani.g.a(this.j, View.SCALE_Y, new float[]{1.0f, 1.5f});
        ObjectAnimator r5 = com.yy.base.ani.g.a(this.j, View.ALPHA, new float[]{1.0f, 1.0f, 0.8f, 0.0f});
        AnimatorSet r6 = f.a();
        com.yy.base.ani.a.c(r6, this.j, "");
        r6.setDuration(800);
        r6.playTogether(new Animator[]{r1, r3, r5});
        r6.removeAllListeners();
        Intrinsics.checkNotNullExpressionValue(r6, "set");
        pc(r6);
        this.f = r6;
        ObjectAnimator r2 = com.yy.base.ani.g.a(this.k, View.SCALE_X, new float[]{1.0f, 1.5f});
        ObjectAnimator r4 = com.yy.base.ani.g.a(this.k, View.SCALE_Y, new float[]{1.0f, 1.5f});
        ObjectAnimator r7 = com.yy.base.ani.g.a(this.k, View.ALPHA, new float[]{1.0f, 1.0f, 0.8f, 0.0f});
        AnimatorSet r8 = f.a();
        com.yy.base.ani.a.c(r6, this.k, "");
        r8.setDuration(800);
        r8.playTogether(new Animator[]{r2, r4, r7});
        r8.removeAllListeners();
        r8.addListener(this.l);
        r8.setStartDelay(400);
        Intrinsics.checkNotNullExpressionValue(r8, "set1");
        pc(r8);
        this.g = r8;
        this.k.postDelayed(new d(this), 400);
        return;
    }

    private static final void uc(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.d == false) goto L6;
        r1.k.setVisibility(0);
        return;
    }

    private final void wc() {
        if (this.d == true) goto L5;
        return;
    L5:
        this.d = false;
        mc();
        this.j.setVisibility(4);
        this.k.setVisibility(4);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void B8() {
        qc();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void Y() {
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void destroy() {
        this.c = true;
        AnimatorSet r0 = this.f;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.removeAllListeners();
        AnimatorSet r1 = this.f;
        Intrinsics.e(r1);
        if (r1.isStarted() == false) goto L7;
        AnimatorSet r2 = this.f;
        Intrinsics.e(r2);
        r2.end();
    L7:
        this.f = null;
    L8:
        AnimatorSet r3 = this.g;
        if (r3 == null) goto L15;
        Intrinsics.e(r3);
        r3.removeAllListeners();
        AnimatorSet r4 = this.g;
        Intrinsics.e(r4);
        if (r4.isStarted() == false) goto L13;
        AnimatorSet r5 = this.g;
        Intrinsics.e(r5);
        r5.end();
    L13:
        this.g = null;
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.widget.seat.speakwave.b getCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void p9(boolean r1) {
        if (this.d == true) goto L6;
        wc();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void setData(@NotNull SeatSpeakWaveBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.b = r2;
    }
}
