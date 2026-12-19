package com.yy.voice.officialvoice.record;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.voice.base.offlinevoice.VoiceScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class g extends YYFrameLayout {

    @NotNull
    private final String a;
    private float b;
    private float c;
    private int d;

    @Nullable
    private Boolean f;
    private boolean g;
    private boolean h;
    private long i;
    private long j;
    private boolean k;

    @NotNull
    private String l;

    @NotNull
    private VoiceScene m;

    @Nullable
    private com.yy.voice.officialvoice.record.a n;

    @NotNull
    private final Runnable o;

    @NotNull
    private final com.yy.voice.databinding.a p;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.Ec();
        }
    }

    public g(@Nullable Context r4, @NotNull VoiceScene r5) {
        Intrinsics.checkNotNullParameter(r5, UserInfoKS.kvo_scene);
        super(r4);
        this.a = "RecordView";
        this.k = true;
        this.l = "";
        this.m = VoiceScene.CHANNEL;
        this.o = new c(this);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.voice.databinding.a r7 = com.yy.voice.databinding.a.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Voi…atRecordBinding::inflate)");
        this.p = r7;
        uc();
        r7.l.setOnTouchListener(new d(this));
        this.m = r5;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.voice.databinding.a.b(r8, this);
        goto L7
    }

    private final AnimatorSet Ac() {
        YYLinearLayout r0 = this.p.h;
        ObjectAnimator r1 = com.yy.base.ani.g.b(r0, "translationX", new float[]{r0.getTranslationX(), (this.p.d.getX() + (this.p.d.getMeasuredWidth() / 2)) - this.b});
        YYLinearLayout r2 = this.p.h;
        ObjectAnimator r3 = com.yy.base.ani.g.b(r2, "translationY", new float[]{r2.getTranslationY(), this.p.d.getY() - this.p.h.getY()});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.p.h, "scaleX", new float[]{1.0f, 0.0f});
        ObjectAnimator r6 = com.yy.base.ani.g.b(this.p.h, "scaleY", new float[]{1.0f, 0.0f});
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, this, "");
        r7.playTogether(new Animator[]{r1, r3, r4, r6});
        r7.setDuration(300);
        Intrinsics.checkNotNullExpressionValue(r7, "set");
        return r7;
    }

    private final void Bc(float r2) {
        this.p.h.setTranslationX(r2);
    }

    private final boolean Cc(MotionEvent r6) {
        if (r6 == null) goto L5;
        int r1 = (int) r6.getRawX();
    L6:
        if (r6 == null) goto L8;
        r6.getRawY();
    L8:
        if (r6 == null) goto L10;
        Integer r7 = Integer.valueOf(r6.getAction());
    L11:
        boolean r2 = true;
        if (r7 == null) goto L54;
        if (r7.intValue() != 0) goto L54;
        if (this.p.c.getVisibility() != 0) goto L19;
        return true;
    L19:
        Rect r8 = getRecordRect();
        boolean r9 = r8.contains(r1, r8.centerY());
        if (r9 == false) goto L82;
        com.yy.voice.officialvoice.record.a r3 = this.n;
        if (r3 != null) goto L24;
    L26:
        boolean r4 = false;
    L27:
        if (r4 == false) goto L32;
        com.yy.voice.officialvoice.record.a r10 = this.n;
        if (r10 == null) goto L31;
        r10.q0();
    L31:
        return true;
    L32:
        com.yy.voice.officialvoice.record.a r5 = this.n;
        if (r5 == null) goto L36;
        Intrinsics.e(r5);
        this.k = r5.k();
    L36:
        if (this.k == true) goto L47;
        if (p1.E(this.l) == false) goto L44;
        com.yy.voice.officialvoice.record.a r11 = this.n;
        if (r11 == null) goto L44;
        Intrinsics.e(r11);
        if (r11.g() == false) goto L44;
        Context r12 = com.yy.base.g.b;
        String r13 = x0.k(R.string.tips_mic_open_can_not_record);
    L45:
        ToastUtils.q(r12, r13, 0);
    L44:
        r12 = com.yy.base.g.b;
        r13 = this.l;
        goto L45
    L47:
        if (this.g == true) goto L82;
        long r0 = System.currentTimeMillis() - this.j;
        Kc();
        if (r0 >= 1000) goto L51;
        u.X(this.o, ((long) 1000) - r0);
        goto L82
    L51:
        startRecord();
        goto L82
    L24:
        if (r3.e() != true) goto L26;
        r4 = true;
    L82:
        return r9;
    L54:
        if (r7 != null) goto L57;
    L71:
        if (r7 != null) goto L74;
        return false;
    L74:
        if (r7.intValue() == 1) goto L76;
        return false;
    L76:
        if (this.k == false) goto L89;
        u.Z(this.o);
        this.j = System.currentTimeMillis();
        if (this.h == false) goto L80;
        pc();
        return false;
    L80:
        xc();
        return false;
    L89:
        return false;
    L57:
        if (r7.intValue() != 2) goto L71;
        if (this.k == true) goto L61;
        return false;
    L61:
        if (this.g == true) goto L84;
        float r14 = r1;
        float r15 = this.b;
        if (r14 < r15) goto L65;
        return false;
    L65:
        if (r14 <= this.c) goto L86;
        Bc(r14 - r15);
        if (r1 < this.d) goto L70;
        r2 = false;
    L70:
        this.h = r2;
        qc(r2);
        return false;
    L86:
        return false;
    L84:
        return false;
    L10:
        r7 = null;
        goto L11
    L5:
        r1 = 0;
        goto L6
    }

    private static final void Fc(g r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.g = false;
        r2.h = false;
        r2.p.c.setVisibility(8);
        r2.Ic();
    }

    private final void Ic() {
        this.p.h.setTranslationX(0.0f);
        this.p.h.setTranslationY(0.0f);
        this.p.h.setScaleX(1.0f);
        this.p.h.setScaleY(1.0f);
    }

    private final void Kc() {
        this.p.c.setVisibility(0);
        qc(false);
        this.p.h.post(new f(this));
        this.i = System.currentTimeMillis();
        Oc(0);
    }

    private static final void Mc(g r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b = r2.p.h.getX() + (r2.p.h.getMeasuredWidth() / 2);
        r2.c = r2.p.h.getMeasuredWidth();
    }

    @SuppressLint({"MissingPermission"})
    private final void Nc() {
        Vibrator r0 = q1.p(getContext());
        if (r0 != null) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        b0.a(r0, a0.a(150, -1));
        return;
    L7:
        r0.vibrate(150);
    }

    public static /* synthetic */ boolean gc(g r0, View r1, MotionEvent r2) {
        return mc(r0, r1, r2);
    }

    private final Rect getRecordRect() {
        com.yy.voice.officialvoice.record.a r0 = this.n;
        if (r0 == null) goto L5;
        Rect r1 = r0.getRecordIconRect();
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return new Rect();
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void hc(g r0) {
        Mc(r0);
    }

    public static /* synthetic */ void jc(g r0) {
        Fc(r0);
    }

    public static /* synthetic */ void lc(g r0) {
        wc(r0);
    }

    private static final boolean mc(g r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0.Cc(r2);
    }

    private final void pc() {
        this.g = true;
        com.yy.voice.officialvoice.record.a r0 = this.n;
        if (r0 == null) goto L5;
        r0.c(false);
    L5:
        AnimatorSet r1 = Ac();
        r1.addListener(new a(this));
        r1.start();
    }

    private final void qc(boolean r5) {
        Boolean r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        this.f = Boolean.valueOf(r5);
        if (r5 == false) goto L14;
        this.p.h.setBackgroundResource(R.drawable.record_timer_cancel_bg);
        this.p.d.setImageResource(R.drawable.input_voice_delete_cancel);
        if (this.m != VoiceScene.CHANNEL) goto L12;
        YYImageView r6 = this.p.f;
        int r2 = R.drawable.input_record_icon_disable;
    L13:
        r6.setImageResource(r2);
        this.p.i.setVisibility(0);
        this.p.j.setVisibility(8);
        return;
    L12:
        r6 = this.p.f;
        r2 = R.drawable.input_record_icon_disable_im;
        goto L13
    L14:
        this.p.h.setBackgroundResource(R.drawable.record_timer_bg);
        this.p.d.setImageResource(R.drawable.input_voice_delete_icon);
        YYImageView r7 = this.p.f;
        int r3 = R.drawable.input_record_icon_pressed;
        r7.setImageResource(R.drawable.input_record_icon_pressed);
        if (this.m != VoiceScene.CHANNEL) goto L17;
        YYImageView r8 = this.p.f;
    L18:
        r8.setImageResource(r3);
        this.p.i.setVisibility(8);
        this.p.j.setVisibility(0);
        com.yy.framework.core.ui.svga.i.m(this.p.j, "record_wave.svga", true);
        return;
    L17:
        r8 = this.p.f;
        r3 = R.drawable.input_record_icon_pressed_im;
        goto L18
    L5:
        if (Intrinsics.c(r0, Boolean.valueOf(r5)) == false) goto L7;
    }

    private final void startRecord() {
        com.yy.voice.officialvoice.record.a r0 = this.n;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        Nc();
        return;
    L10:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_record_open), 0);
        Ec();
        return;
    L5:
        if (r0.startRecord() != true) goto L7;
        goto L7
    }

    private final void uc() {
        this.d = w0.j(getContext().getApplicationContext()) / 2;
    }

    private static final void wc(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.startRecord();
    }

    private final void xc() {
        long r0 = System.currentTimeMillis() - this.i;
        com.yy.voice.officialvoice.record.a r1 = this.n;
        if (r0 < 1000) goto L5;
        if (r1 == null) goto L10;
        r1.E2();
    L10:
        Ec();
        return;
    L5:
        if (r1 == null) goto L7;
        r1.c(false);
    L7:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_record_open), 0);
        goto L10
    }

    public final void Ec() {
        u.W(new e(this));
    }

    public final void Jc(boolean r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "disableTips");
        this.k = r2;
        this.l = r3;
    }

    public final void Oc(long r7) {
        long r2 = 60;
        this.p.k.setText(p1.o("%d:%02d", new Object[]{Long.valueOf(r7 / r2), Long.valueOf(r7 % r2)}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setBarHeight(int r2) {
        YYView r0 = this.p.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 <= r0.getMinimumHeight()) goto L9;
        this.p.b.getLayoutParams().height = r2 - 2;
        this.p.b.requestLayout();
        return;
    }

    public final void setViewCallback(@NotNull com.yy.voice.officialvoice.record.a r2) {
        Intrinsics.checkNotNullParameter(r2, "viewCallback");
        this.n = r2;
        this.k = !r2.g();
    }
}
