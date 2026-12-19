package com.yy.im.floatnotice;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.im.databinding.t;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FloatNoticeView extends YYFrameLayout implements View.OnTouchListener {

    @NotNull
    public static final a m = null;

    @Nullable
    private h a;

    @Nullable
    private com.yy.appbase.floatnotice.a b;
    private boolean c;
    private boolean d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;

    @NotNull
    private Runnable k;

    @NotNull
    private final t l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ FloatNoticeView a;

        b(FloatNoticeView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.requestLayout();
            com.yy.appbase.floatnotice.a r3 = FloatNoticeView.wc(this.a);
            if (r3 == null) goto L10;
            com.yy.appbase.floatnotice.a r0 = FloatNoticeView.wc(this.a);
            if (r0 == null) goto L11;
            com.yy.appbase.floatnotice.b r1 = r0.p();
            if (r1 == null) goto L12;
            r1.BE(r3);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ FloatNoticeView a;

        c(FloatNoticeView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            com.yy.appbase.floatnotice.a r3 = FloatNoticeView.wc(this.a);
            if (r3 == null) goto L9;
            com.yy.appbase.floatnotice.a r0 = FloatNoticeView.wc(this.a);
            if (r0 == null) goto L9;
            com.yy.appbase.floatnotice.b r1 = r0.p();
            if (r1 == null) goto L9;
            r1.Lx(r3);
        L9:
            h r4 = this.a.getCallback();
            if (r4 == null) goto L13;
            r4.onDismiss(this.a);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }
    }

    public static final class d implements Animator.AnimatorListener {
        final /* synthetic */ FloatNoticeView a;

        d(FloatNoticeView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            FloatNoticeView.Ac(this.a);
            FloatNoticeView.xc(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }
    }

    static {
        m = new a(null);
    }

    @JvmOverloads
    public FloatNoticeView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public FloatNoticeView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FloatNoticeView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.i = w0.d(8.0f);
        this.k = new com.yy.im.floatnotice.b(this);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        t r8 = t.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ticeViewBinding::inflate)");
        this.l = r8;
        FrameLayout.LayoutParams r9 = generateDefaultLayoutParams();
        r9.height = -2;
        setLayoutParams(r9);
        setClipChildren(false);
        r8.g.setOnClickListener(new com.yy.im.floatnotice.c(this));
        r8.b.setOnTouchListener(this);
        r8.b.setVisibility(4);
        YYTextView r10 = r8.g;
        if (r10 == null) goto L11;
        r10.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
    L11:
        com.yy.framework.core.ui.t.j(k.n(this), this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = t.c(r11, this, true);
        goto L7
    }

    public /* synthetic */ FloatNoticeView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void Ac(FloatNoticeView r0) {
        r0.Uc();
    }

    private final void Bc() {
        YYConstraintLayout r0 = this.l.b;
        r0.setTranslationY(r0.getHeight());
        this.l.b.setVisibility(0);
        setFocusable(true);
        YYConstraintLayout r2 = this.l.b;
        ObjectAnimator r3 = com.yy.base.ani.g.b(r2, "translationY", new float[]{-r2.getHeight(), 0.0f});
        r3.setDuration(300);
        r3.addListener(new b(this));
        float r4 = w0.d(8.0f);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.l.b, "translationX", new float[]{0.0f, -r4, 0.0f, r4, 0.0f});
        r5.setInterpolator(new LinearInterpolator());
        r5.setRepeatCount(1);
        r5.setDuration(200);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.playSequentially(new Animator[]{r3, r5});
        r6.start();
    }

    private static final void Cc(final FloatNoticeView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.W(new f(r1));
    }

    private static final void Ec(FloatNoticeView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Kc();
    }

    private final int Ic(int r7, int r8) {
        if (((int) Math.sqrt(Math.pow(r7 - this.g, 2.0d) + Math.pow(r8 - this.f, 2.0d))) >= this.i) goto L6;
        return 0;
    L6:
        if (Math.abs(r7 - this.g) < Math.abs(r8 - this.f)) goto L8;
        int r9 = 1;
    L9:
        m.l("MessageToastView", "judgeMoveDirection value: %s", new Object[]{Integer.valueOf(r9)});
        return r9;
    L8:
        r9 = 2;
        goto L9
    }

    private static final void Jc(FloatNoticeView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Bc();
    }

    private final void Kc() {
        Vc();
        com.yy.appbase.floatnotice.a r0 = this.b;
        if (r0 == null) goto L8;
        if (r0 == null) goto L8;
        com.yy.appbase.floatnotice.b r1 = r0.p();
        if (r1 == null) goto L8;
        r1.j6(r0);
    L8:
        ViewCompat.e(this.l.b).q(-this.l.b.getHeight()).i(300).j(new AccelerateInterpolator()).r(new g(this)).o();
    }

    private static final void Mc(FloatNoticeView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.floatnotice.a r0 = r2.b;
        if (r0 == null) goto L8;
        if (r0 == null) goto L8;
        com.yy.appbase.floatnotice.b r1 = r0.p();
        if (r1 == null) goto L8;
        r1.Lx(r0);
    L8:
        h r3 = r2.a;
        if (r3 == null) goto L12;
        r3.onDismiss(r2);
        return;
    }

    private final void Nc(final int r6, final int r7, int r8, int r9) {
        Vc();
        com.yy.appbase.floatnotice.a r0 = this.b;
        if (r0 == null) goto L8;
        if (r0 == null) goto L8;
        com.yy.appbase.floatnotice.b r1 = r0.p();
        if (r1 == null) goto L8;
        r1.Zr(r0);
    L8:
        this.d = true;
        if (r7 != 1) goto L11;
        r8 = r9;
    L11:
        ValueAnimator r10 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r6), r8});
        com.yy.base.ani.a.c(r10, this, "");
        r10.setDuration(500);
        r10.setRepeatCount(0);
        r10.setRepeatMode(1);
        r10.addUpdateListener(new com.yy.im.floatnotice.d(r7, r6, this));
        r10.addListener(new c(this));
        r10.start();
    }

    private static final void Oc(int r2, int r3, FloatNoticeView r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "valueAnimator");
        Object r6 = r5.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        int r7 = ((Integer) r6).intValue();
        if (r2 != 1) goto L7;
        if (r3 <= 0) goto L6;
        r7 = -r7;
    L6:
        r4.scrollTo(r7, 0);
        return;
    L7:
        r4.scrollTo(0, r7);
    }

    private final void Sc(final int r7, final int r8) {
        this.d = true;
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r7), 0});
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(50);
        r1.setRepeatCount(0);
        r1.setRepeatMode(1);
        r1.addUpdateListener(new com.yy.im.floatnotice.a(r7, r8, this));
        r1.addListener(new d(this));
        r1.start();
    }

    private static final void Tc(int r1, int r2, FloatNoticeView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "valueAnimator");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        if (r1 <= 0) goto L6;
        r6 = -r6;
    L6:
        if (r2 != 1) goto L8;
        r3.scrollTo(r6, 0);
        return;
    L8:
        r3.scrollTo(0, r6);
    }

    private final void Uc() {
        u.Y(this.k);
        com.yy.appbase.floatnotice.a r0 = this.b;
        if (r0 == null) goto L6;
        long r1 = r0.l();
        u.X(this.k, r1);
        return;
    }

    private final void Vc() {
        u.Y(this.k);
    }

    public static /* synthetic */ void gc(int r0, int r1, FloatNoticeView r2, ValueAnimator r3) {
        Oc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void hc(FloatNoticeView r0) {
        Jc(r0);
    }

    public static /* synthetic */ void jc(FloatNoticeView r0) {
        Mc(r0);
    }

    public static /* synthetic */ void lc(FloatNoticeView r0, View r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void mc(int r0, int r1, FloatNoticeView r2, ValueAnimator r3) {
        Tc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void pc(FloatNoticeView r0) {
        Cc(r0);
    }

    public static /* synthetic */ void qc(FloatNoticeView r0) {
        Ec(r0);
    }

    private static final void uc(FloatNoticeView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.floatnotice.a r4 = r2.b;
        if (r4 == null) goto L59;
        CharSequence r0 = null;
        if (r4 == null) goto L7;
        com.yy.appbase.floatnotice.d r5 = r4.s();
    L8:
        String r1 = "FloawToast:";
        if (r5 == null) goto L40;
        com.yy.appbase.floatnotice.a r6 = r2.b;
        if (r6 == null) goto L15;
        com.yy.appbase.floatnotice.d r7 = r6.s();
        if (r7 == null) goto L15;
        CharSequence r8 = r7.a();
    L16:
        if (r8 == null) goto L40;
        StringBuilder r9 = new StringBuilder();
        r9.append("FloawToast:");
        com.yy.appbase.floatnotice.a r10 = r2.b;
        if (r10 == null) goto L22;
        com.yy.appbase.floatnotice.d r11 = r10.s();
        if (r11 == null) goto L22;
        CharSequence r12 = r11.a();
    L23:
        r9.append(r12);
        r1 = r9.toString();
        com.yy.appbase.floatnotice.a r13 = r2.b;
        if (r13 == null) goto L26;
        com.yy.appbase.floatnotice.d r14 = r13.k();
    L27:
        if (r14 == null) goto L58;
        com.yy.appbase.floatnotice.a r15 = r2.b;
        if (r15 == null) goto L33;
        com.yy.appbase.floatnotice.d r16 = r15.k();
        if (r16 == null) goto L33;
        CharSequence r17 = r16.a();
    L34:
        if (r17 == null) goto L58;
        StringBuilder r18 = new StringBuilder();
        r18.append(r1);
        com.yy.appbase.floatnotice.a r19 = r2.b;
        if (r19 == null) goto L57;
        com.yy.appbase.floatnotice.d r20 = r19.k();
        if (r20 == null) goto L57;
    L56:
        r0 = r20.a();
    L57:
        r18.append(r0);
        r1 = r18.toString();
    L33:
        r17 = null;
    L58:
        com.yy.appbase.useractionstat.b.j(r1);
        goto L59
    L26:
        r14 = null;
    L22:
        r12 = null;
    L15:
        r8 = null;
    L40:
        com.yy.appbase.floatnotice.a r21 = r2.b;
        if (r21 == null) goto L43;
        com.yy.appbase.floatnotice.d r22 = r21.k();
    L44:
        if (r22 == null) goto L58;
        com.yy.appbase.floatnotice.a r23 = r2.b;
        if (r23 == null) goto L50;
        com.yy.appbase.floatnotice.d r24 = r23.k();
        if (r24 == null) goto L50;
        CharSequence r25 = r24.a();
    L51:
        if (r25 == null) goto L58;
        r18 = new StringBuilder();
        r18.append("FloawToast:");
        com.yy.appbase.floatnotice.a r26 = r2.b;
        if (r26 == null) goto L57;
        r20 = r26.k();
        if (r20 == null) goto L57;
    L50:
        r25 = null;
        goto L51
    L43:
        r22 = null;
        goto L44
    L7:
        r5 = null;
    L59:
        com.yy.appbase.floatnotice.a r27 = r2.b;
        if (r27 == null) goto L65;
        if (r27 == null) goto L65;
        com.yy.appbase.floatnotice.b r28 = r27.p();
        if (r28 == null) goto L65;
        r28.NC(r27);
    L65:
        h r29 = r2.a;
        if (r29 == null) goto L69;
        r29.onDismiss(r2);
        return;
    }

    public static final /* synthetic */ com.yy.appbase.floatnotice.a wc(FloatNoticeView r0) {
        return r0.b;
    }

    public static final /* synthetic */ void xc(FloatNoticeView r0, boolean r1) {
        r0.d = r1;
    }

    public final boolean Fc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "noticeId");
        com.yy.appbase.floatnotice.a r0 = this.b;
        if (r0 == null) goto L5;
        String r1 = r0.q();
    L7:
        return Intrinsics.c(r2, r1);
    L5:
        r1 = null;
        goto L7
    }

    public final void Yc(@NotNull com.yy.appbase.floatnotice.a r8) {
        Intrinsics.checkNotNullParameter(r8, "notice");
        if (Intrinsics.c(this.b, r8) == true) goto L128;
        com.yy.appbase.floatnotice.a r0 = this.b;
        com.yy.appbase.floatnotice.d r1 = null;
        if (r0 == null) goto L7;
        String r2 = r0.q();
    L8:
        if (r2 == null) goto L16;
        com.yy.appbase.floatnotice.a r3 = this.b;
        if (r3 == null) goto L12;
        String r4 = r3.q();
    L14:
        if (Intrinsics.c(r4, r8.q()) == true) goto L16;
        return;
    L12:
        r4 = null;
    L16:
        com.yy.appbase.floatnotice.a r5 = this.b;
        if (r5 == null) goto L19;
        com.yy.appbase.floatnotice.c r6 = r5.o();
    L20:
        if (r6 == null) goto L27;
        com.yy.appbase.floatnotice.c r7 = r8.o();
        com.yy.appbase.floatnotice.a r9 = this.b;
        if (r9 == null) goto L24;
        com.yy.appbase.floatnotice.c r10 = r9.o();
    L26:
        if (Intrinsics.c(r7, r10) == false) goto L27;
    L28:
        com.yy.appbase.floatnotice.a r11 = this.b;
        if (r11 == null) goto L31;
        com.yy.appbase.floatnotice.c r12 = r11.r();
    L32:
        if (r12 == null) goto L39;
        com.yy.appbase.floatnotice.c r13 = r8.r();
        com.yy.appbase.floatnotice.a r14 = this.b;
        if (r14 == null) goto L36;
        com.yy.appbase.floatnotice.c r15 = r14.r();
    L38:
        if (Intrinsics.c(r13, r15) == false) goto L39;
    L42:
        com.yy.appbase.floatnotice.a r16 = this.b;
        if (r16 == null) goto L45;
        com.yy.appbase.floatnotice.d r17 = r16.s();
    L46:
        boolean r18 = true;
        if (r17 == null) goto L54;
        com.yy.appbase.floatnotice.d r19 = r8.s();
        com.yy.appbase.floatnotice.a r20 = this.b;
        if (r20 == null) goto L51;
        com.yy.appbase.floatnotice.d r21 = r20.s();
    L53:
        if (Intrinsics.c(r19, r21) == false) goto L54;
    L75:
        com.yy.appbase.floatnotice.a r22 = this.b;
        if (r22 == null) goto L78;
        com.yy.appbase.floatnotice.d r23 = r22.k();
    L79:
        if (r23 == null) goto L86;
        com.yy.appbase.floatnotice.d r24 = r8.k();
        com.yy.appbase.floatnotice.a r25 = this.b;
        if (r25 == null) goto L83;
        com.yy.appbase.floatnotice.d r26 = r25.k();
    L85:
        if (Intrinsics.c(r24, r26) == false) goto L86;
    L106:
        com.yy.appbase.floatnotice.a r27 = this.b;
        if (r27 == null) goto L109;
        com.yy.appbase.floatnotice.d r28 = r27.j();
    L110:
        if (r28 == null) goto L116;
        com.yy.appbase.floatnotice.d r29 = r8.j();
        com.yy.appbase.floatnotice.a r30 = this.b;
        if (r30 == null) goto L115;
        r1 = r30.j();
    L115:
        if (Intrinsics.c(r29, r1) == false) goto L116;
    L117:
        long r31 = 0;
        if (r8.l() > 0) goto L120;
        u.Y(this.k);
    L126:
        this.b = r8;
        return;
    L120:
        com.yy.appbase.floatnotice.a r32 = this.b;
        if (r32 == null) goto L124;
        r31 = r32.l();
    L124:
        if (r31 == r8.l()) goto L126;
        u.Y(this.k);
        u.X(this.k, r8.l());
    L116:
        com.yy.appbase.floatnotice.d r33 = r8.j();
        YYTextView r34 = this.l.g;
        Intrinsics.checkNotNullExpressionValue(r34, "binding.rightBtn");
        r33.e(r34);
        goto L117
    L109:
        r28 = null;
        goto L110
    L83:
        r26 = null;
    L86:
        com.yy.appbase.floatnotice.d r35 = r8.k();
        if (r35 == null) goto L89;
        CharSequence r36 = r35.a();
    L90:
        if (r36 == null) goto L96;
        if (r36.length() == 0) goto L96;
        r18 = false;
    L96:
        if (r18 == false) goto L100;
        YYTextView r37 = this.l.c;
        Intrinsics.checkNotNullExpressionValue(r37, "binding.desc");
        if (r37.getVisibility() == 8) goto L106;
        r37.setVisibility(8);
        goto L106
    L100:
        YYTextView r38 = this.l.c;
        Intrinsics.checkNotNullExpressionValue(r38, "binding.desc");
        if (r38.getVisibility() == 0) goto L103;
        r38.setVisibility(0);
    L103:
        com.yy.appbase.floatnotice.d r39 = r8.k();
        if (r39 == null) goto L106;
        YYTextView r40 = this.l.c;
        Intrinsics.checkNotNullExpressionValue(r40, "binding.desc");
        r39.e(r40);
        goto L106
    L89:
        r36 = null;
        goto L90
    L78:
        r23 = null;
        goto L79
    L51:
        r21 = null;
    L54:
        com.yy.appbase.floatnotice.d r41 = r8.s();
        if (r41 == null) goto L57;
        CharSequence r42 = r41.a();
    L58:
        if (r42 != null) goto L60;
    L63:
        boolean r43 = true;
    L65:
        if (r43 == false) goto L69;
        YYTextView r44 = this.l.h;
        Intrinsics.checkNotNullExpressionValue(r44, "binding.title");
        if (r44.getVisibility() == 8) goto L75;
        r44.setVisibility(8);
        goto L75
    L69:
        YYTextView r45 = this.l.h;
        Intrinsics.checkNotNullExpressionValue(r45, "binding.title");
        if (r45.getVisibility() == 0) goto L72;
        r45.setVisibility(0);
    L72:
        com.yy.appbase.floatnotice.d r46 = r8.s();
        if (r46 == null) goto L75;
        YYTextView r47 = this.l.h;
        Intrinsics.checkNotNullExpressionValue(r47, "binding.title");
        r46.e(r47);
        goto L75
    L60:
        if (r42.length() == 0) goto L63;
        r43 = false;
        goto L65
    L57:
        r42 = null;
        goto L58
    L45:
        r17 = null;
        goto L46
    L36:
        r15 = null;
    L39:
        com.yy.appbase.floatnotice.c r48 = r8.r();
        if (r48 == null) goto L42;
        RecycleImageView r49 = this.l.f;
        Intrinsics.checkNotNullExpressionValue(r49, "binding.leftSmallIcon");
        r48.a(r49);
        goto L42
    L31:
        r12 = null;
        goto L32
    L24:
        r10 = null;
    L27:
        com.yy.appbase.floatnotice.c r50 = r8.o();
        RoundImageView r51 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r51, "binding.leftIcon");
        r50.a(r51);
        goto L28
    L19:
        r6 = null;
        goto L20
    L7:
        r2 = null;
        goto L8
    }

    @Nullable
    public final h getCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Vc();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.c == true) goto L6;
        this.c = true;
        post(new e(this));
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@NotNull View r5, @NotNull MotionEvent r6) {
        Intrinsics.checkNotNullParameter(r5, "view");
        Intrinsics.checkNotNullParameter(r6, "motionEvent");
        if (this.d == false) goto L5;
        return false;
    L5:
        int r7 = r6.getAction();
        if (r7 != 0) goto L8;
        this.h = 0;
        this.j = 0;
        this.f = (int) r6.getRawY();
        this.g = (int) r6.getRawX();
        Vc();
    L48:
        return true;
    L8:
        if (r7 == 1) goto L32;
        if (r7 != 2) goto L11;
        int r8 = (int) r6.getRawX();
        int r9 = (int) r6.getRawY();
        int r2 = this.j;
        if (r2 != 0) goto L26;
        this.j = Ic(r8, r9);
        goto L48
    L26:
        if (r2 != 1) goto L28;
        int r10 = r8 - this.g;
        this.h = r10;
        scrollTo(-r10, 0);
        goto L48
    L28:
        int r11 = this.f;
        if (r11 < r9) goto L48;
        int r12 = r11 - r9;
        this.h = r12;
        scrollTo(0, r12);
        goto L48
    L11:
        if (this.j != 0) goto L13;
    L46:
        Uc();
        goto L48
    L13:
        if (this.h == 0) goto L46;
        int r13 = getMeasuredWidth();
        int r14 = getMeasuredHeight();
        if (this.j != 1) goto L21;
        if (Math.abs(this.h) > ((r13 * 2) / 10)) goto L40;
    L41:
        Sc(this.h, 1);
    L40:
        Nc(this.h, 1, r14, r13);
        goto L48
    L21:
        if (Math.abs(this.h) > ((r14 * 2) / 10)) goto L44;
    L45:
        Sc(this.h, 2);
    L44:
        Nc(this.h, 2, r14, r13);
        goto L48
    L32:
        if (this.j == 0) goto L46;
        if (this.h == 0) goto L46;
        r13 = this.l.b.getMeasuredWidth();
        r14 = this.l.b.getMeasuredHeight();
        if (this.j != 1) goto L43;
        if (Math.abs(this.h) <= ((r13 * 2) / 10)) goto L41;
    L43:
        if (Math.abs(this.h) <= ((r14 * 2) / 10)) goto L45;
        goto L44
    }

    public final void setCallback(@Nullable h r1) {
        this.a = r1;
    }

    public final void setNotice(@NotNull com.yy.appbase.floatnotice.a r2) {
        Intrinsics.checkNotNullParameter(r2, "notice");
        Yc(r2);
    }
}
