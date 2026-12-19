package com.yy.hiyo.channel.plugins.radio.sticker.display;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.transition.AutoTransition;
import androidx.transition.x;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.radio.databinding.o;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends YYConstraintLayout implements com.yy.hiyo.channel.plugins.radio.sticker.display.b, com.yy.hiyo.channel.plugins.radio.sticker.callback.d, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    public static final a t = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.sticker.display.a d;

    @NotNull
    private final Map<Long, com.yy.hiyo.channel.plugins.radio.sticker.d> f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private final int l;
    private final int m;
    private ValueAnimator n;
    private ValueAnimator o;
    private ObjectAnimator p;
    private ObjectAnimator q;
    private androidx.constraintlayout.widget.b r;

    @NotNull
    private final o s;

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
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.B3(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.B3(this.a, true);
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.C3(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.C3(this.a, true);
        }
    }

    public static final class d implements Animator.AnimatorListener {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.D3(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.D3(this.a, true);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.sticker.display.e$e, reason: collision with other inner class name */
    public static final class C1646e implements Animator.AnimatorListener {
        final /* synthetic */ e a;
        final /* synthetic */ int b;

        C1646e(e r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.H3(this.a, false);
            e.z3(this.a, 1.0f);
            e.y3(this.a, this.b);
            e.t3(this.a).b.setTranslationY(-e.u3(this.a));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            e.H3(this.a, true);
        }
    }

    public static final class f implements com.opensource.svgaplayer.e {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            ObjectAnimator r0 = e.v3(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("mTranslationOutAnim");
            r0 = null;
        L5:
            r0.start();
            e.w3(this.a, true);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;

        g(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            e.t3(this.a).c.setClearsAfterStop(false);
            e.t3(this.a).c.setLoops(1);
            e.t3(this.a).c.setFillMode(SVGAImageView.FillMode.Forward);
            e.t3(this.a).c.A();
        }
    }

    public static final class h implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;
        final /* synthetic */ int b;

        h(e r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r5) {
            Intrinsics.checkNotNullParameter(r5, "svgaVideoEntity");
            e.t3(this.a).c.setLoops(1);
            e.t3(this.a).c.setClearsAfterStop(false);
            int r0 = this.b;
            if (r0 == 0) goto L10;
            if (r0 != 1) goto L6;
            e.t3(this.a).c.A();
            return;
        L6:
            if (r0 != 2) goto L14;
            e.t3(this.a).c.setFillMode(SVGAImageView.FillMode.Backward);
            e.t3(this.a).c.C(new com.opensource.svgaplayer.utils.d(0, r5.w()), true);
            return;
        L14:
            return;
        L10:
            e.t3(this.a).c.G(0, false);
        }
    }

    static {
        t = new a(null);
    }

    public e(@NotNull Context r5, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.display.g r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "presenter");
        super(r5);
        this.f = new LinkedHashMap();
        this.l = w0.d(250.0f);
        this.m = w0.d(80.0f);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        o r8 = o.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…layPanelBinding::inflate)");
        this.s = r8;
        this.d = r6;
        J3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = o.c(r9, this, true);
        goto L7
    }

    public static final /* synthetic */ void B3(e r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void C3(e r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void D3(e r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void H3(e r0, boolean r1) {
        r0.k = r1;
    }

    private final void J3() {
        K3();
    }

    private final void K3() {
        int r0 = Color.parseColor("#33000000");
        L3(r0, Color.parseColor("#ccff4d6f"));
        Q3(r0);
        P3();
        N3();
    }

    private final void L3(int r4, int r5) {
        ValueAnimator r6 = com.yy.base.ani.h.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
        Intrinsics.checkNotNullExpressionValue(r6, "ofObject(ArgbEvaluator(), colorInit, colorDelete)");
        this.n = r6;
        ValueAnimator r7 = null;
        if (r6 != null) goto L5;
        Intrinsics.x("mColorAnim");
        r6 = null;
    L5:
        com.yy.base.ani.a.c(r6, this, "");
        ValueAnimator r8 = this.n;
        if (r8 != null) goto L8;
        Intrinsics.x("mColorAnim");
        r8 = null;
    L8:
        r8.setDuration(150);
        ValueAnimator r9 = this.n;
        if (r9 != null) goto L11;
        Intrinsics.x("mColorAnim");
        r9 = null;
    L11:
        r9.addUpdateListener(new com.yy.hiyo.channel.plugins.radio.sticker.display.c(this));
        ValueAnimator r10 = this.n;
        if (r10 != null) goto L14;
        Intrinsics.x("mColorAnim");
    L15:
        r7.addListener(new b(this));
        return;
    L14:
        r7 = r10;
        goto L15
    }

    private static final void M3(e r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        r1.setBgColor(((Integer) r3).intValue());
    }

    private final void N3() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 1.1f});
        Intrinsics.checkNotNullExpressionValue(r0, "ofFloat(1f, 1.1f)");
        this.o = r0;
        ValueAnimator r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mScaleAnim");
        r0 = null;
    L5:
        com.yy.base.ani.a.c(r0, this, "");
        ValueAnimator r2 = this.o;
        if (r2 != null) goto L8;
        Intrinsics.x("mScaleAnim");
        r2 = null;
    L8:
        r2.setDuration(150);
        ValueAnimator r3 = this.o;
        if (r3 != null) goto L11;
        Intrinsics.x("mScaleAnim");
        r3 = null;
    L11:
        r3.addUpdateListener(new com.yy.hiyo.channel.plugins.radio.sticker.display.d(this));
        ValueAnimator r4 = this.o;
        if (r4 != null) goto L14;
        Intrinsics.x("mScaleAnim");
    L15:
        r1.addListener(new c(this));
        return;
    L14:
        r1 = r4;
        goto L15
    }

    private static final void O3(e r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.setDeleteScale(((Float) r3).floatValue());
    }

    private final void P3() {
        YYFrameLayout r0 = this.s.b;
        ObjectAnimator r1 = com.yy.base.ani.g.b(r0, "translationY", new float[]{r0.getTranslationY(), -(this.l - this.m)});
        Intrinsics.checkNotNullExpressionValue(r1, "ofFloat(\n               …).toFloat()\n            )");
        this.p = r1;
        ObjectAnimator r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mTranslationInAnim");
        r1 = null;
    L5:
        r1.setDuration(150);
        ObjectAnimator r3 = this.p;
        if (r3 != null) goto L8;
        Intrinsics.x("mTranslationInAnim");
    L9:
        r2.addListener(new d(this));
        return;
    L8:
        r2 = r3;
        goto L9
    }

    private final void Q3(int r10) {
        YYFrameLayout r0 = this.s.b;
        int r2 = this.l;
        ObjectAnimator r1 = com.yy.base.ani.g.b(r0, "translationY", new float[]{r0.getTranslationY(), -((float) (((double) r2) + (((double) r2) * 0.05d)))});
        Intrinsics.checkNotNullExpressionValue(r1, "ofFloat(\n               …).toFloat()\n            )");
        this.q = r1;
        ObjectAnimator r3 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mTranslationOutAnim");
        r1 = null;
    L5:
        r1.setDuration(150);
        ObjectAnimator r4 = this.q;
        if (r4 != null) goto L8;
        Intrinsics.x("mTranslationOutAnim");
    L9:
        r3.addListener(new C1646e(this, r10));
        return;
    L8:
        r3 = r4;
        goto L9
    }

    private final boolean R3(com.yy.hiyo.channel.plugins.radio.sticker.d r2) {
        if (r2.getTranslationY() > w0.d(92.5f)) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean S3() {
        if (this.s.b.getTranslationY() >= 0.0f) goto L5;
        double r3 = ((double) this.s.b.getTranslationY()) - 0.5d;
    L7:
        if (((int) r3) <= (-w0.d(250.0f))) goto L9;
        return true;
    L9:
        return false;
    L5:
        r3 = ((double) this.s.b.getTranslationY()) + 0.5d;
        goto L7
    }

    private final void T3() {
        this.s.c.setCallback(new f(this));
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.s.c;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.radio.a.x;
        Intrinsics.checkNotNullExpressionValue(r2, "sticker_delete_success");
        r0.k(r1, r2, new g(this));
    }

    private final void V3(boolean r9) {
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        this.r = r0;
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r1 = this.d;
        View r2 = null;
        if (r1 == null) goto L5;
        View r3 = r1.V0();
    L6:
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        r0.l((ConstraintLayout) r3);
        AutoTransition r4 = new AutoTransition();
        r4.r(150);
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r5 = this.d;
        if (r5 == null) goto L9;
        View r6 = r5.V0();
    L10:
        Intrinsics.f(r6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        x.a((ConstraintLayout) r6, r4);
        androidx.constraintlayout.widget.b r7 = this.r;
        if (r7 != null) goto L13;
        Intrinsics.x("mConstraintSet");
        r7 = null;
    L13:
        int r8 = 0;
        if (r9 == false) goto L16;
        int r10 = 0;
    L17:
        r7.L(R.id.clTopContainer, r10);
        if (r9 == true) goto L21;
        r8 = 4;
    L21:
        r7.L(R.id.seatHolder, r8);
        androidx.constraintlayout.widget.b r11 = this.r;
        if (r11 != null) goto L24;
        Intrinsics.x("mConstraintSet");
        r11 = null;
    L24:
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r12 = this.d;
        if (r12 == null) goto L27;
        r2 = r12.V0();
    L27:
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        r11.d((ConstraintLayout) r2);
        return;
    L16:
        r10 = 4;
        goto L17
    L9:
        r6 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private final void W3(int r5) {
        m.l("Sticker_StickerDisplayPanel", "playTriggerSvga , svgaMode=" + r5, new Object[0]);
        this.s.c.setCallback(null);
        this.s.c.setFillMode(SVGAImageView.FillMode.Forward);
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.s.c;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.radio.a.w;
        Intrinsics.checkNotNullExpressionValue(r2, "sticker_delete_start");
        r0.k(r1, r2, new h(this, r5));
    }

    public static /* synthetic */ void r3(e r0, ValueAnimator r1) {
        O3(r0, r1);
    }

    public static /* synthetic */ void s3(e r0, ValueAnimator r1) {
        M3(r0, r1);
    }

    private final void setBgColor(int r2) {
        Drawable r0 = this.s.b.getBackground();
        if (r0 == null) goto L6;
        ((GradientDrawable) r0).setColor(r2);
        return;
    }

    private final void setDeleteScale(float r2) {
        this.s.b.setScaleX(r2);
        this.s.b.setScaleY(r2);
        this.s.c.setScaleX(r2);
        this.s.c.setScaleY(r2);
    }

    public static final /* synthetic */ o t3(e r0) {
        return r0.s;
    }

    public static final /* synthetic */ int u3(e r0) {
        return r0.l;
    }

    public static final /* synthetic */ ObjectAnimator v3(e r0) {
        return r0.q;
    }

    public static final /* synthetic */ void w3(e r0, boolean r1) {
        r0.V3(r1);
    }

    public static final /* synthetic */ void y3(e r0, int r1) {
        r0.setBgColor(r1);
    }

    public static final /* synthetic */ void z3(e r0, float r1) {
        r0.setDeleteScale(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.d
    public boolean E() {
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r0 = this.d;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.E());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.b
    public void Ga(@NotNull List<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r8) {
        Intrinsics.checkNotNullParameter(r8, "stickers");
        StringBuilder r0 = new StringBuilder();
        r0.append("updateStickers,isVideoLive=");
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r1 = this.d;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.j1());
    L6:
        r0.append(r2);
        r0.append(",mStickerMap=");
        r0.append(this.f.values());
        r0.append(",stickers=");
        r0.append(r8);
        m.l("Sticker_StickerDisplayPanel", r0.toString(), new Object[0]);
        if (r.f(this.f.values()) == true) goto L12;
        Iterator<com.yy.hiyo.channel.plugins.radio.sticker.d> r3 = this.f.values().iterator();
    L10:
        if (r3.hasNext() == false) goto L12;
        removeView(r3.next());
    L12:
        this.f.clear();
        if (r.f(r8) == true) goto L26;
        Iterator<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r9 = r8.iterator();
    L16:
        if (r9.hasNext() == false) goto L22;
        com.yy.hiyo.channel.plugins.radio.sticker.base.a r4 = r9.next();
        Map<Long, com.yy.hiyo.channel.plugins.radio.sticker.d> r5 = this.f;
        Long r6 = Long.valueOf(r4.e());
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r10 = this.d;
        if (r10 == null) goto L20;
        Boolean r11 = Boolean.valueOf(r10.j1());
    L21:
        r5.put(r6, new com.yy.hiyo.channel.plugins.radio.sticker.d(r7, r4, com.yy.appbase.extension.a.a(r11), this));
        goto L16
    L20:
        r11 = null;
        goto L21
    L22:
        Iterator<com.yy.hiyo.channel.plugins.radio.sticker.d> r12 = this.f.values().iterator();
    L24:
        if (r12.hasNext() == false) goto L32;
        addView(r12.next());
        goto L24
    L32:
        return;
    L26:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.d
    public void Z2(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r9) {
        Intrinsics.checkNotNullParameter(r9, "stickerInfo");
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r0 = this.d;
        ValueAnimator r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.E());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L43;
        com.yy.hiyo.channel.plugins.radio.sticker.d r3 = this.f.get(Long.valueOf(r9.e()));
        if (r3 != null) goto L12;
        return;
    L12:
        if (this.j == true) goto L20;
        if (S3() == true) goto L20;
        m.l("Sticker_StickerDisplayPanel", "onStickerMoving, show delete, stickerInfo=" + r9, new Object[0]);
        ObjectAnimator r4 = this.p;
        if (r4 != null) goto L18;
        Intrinsics.x("mTranslationInAnim");
        r4 = null;
    L18:
        r4.start();
        W3(0);
        V3(false);
    L20:
        if (this.h == false) goto L22;
        return;
    L22:
        if (p1.k(String.valueOf(this.g), String.valueOf(R3(r3))) == false) goto L24;
        return;
    L24:
        if (R3(r3) == false) goto L33;
        m.l("Sticker_StickerDisplayPanel", "onStickerMoving, trigger delete, stickerInfo=" + r9, new Object[0]);
        ValueAnimator r10 = this.n;
        if (r10 != null) goto L28;
        Intrinsics.x("mColorAnim");
        r10 = null;
    L28:
        r10.start();
        ValueAnimator r11 = this.o;
        if (r11 != null) goto L31;
        Intrinsics.x("mScaleAnim");
    L32:
        r1.start();
        int r12 = 1;
    L41:
        W3(r12);
        this.g = R3(r3);
        return;
    L31:
        r1 = r11;
        goto L32
    L33:
        m.l("Sticker_StickerDisplayPanel", "onStickerMoving, untrigger delete, stickerInfo=" + r9, new Object[0]);
        ValueAnimator r13 = this.n;
        if (r13 != null) goto L36;
        Intrinsics.x("mColorAnim");
        r13 = null;
    L36:
        r13.reverse();
        ValueAnimator r14 = this.o;
        if (r14 != null) goto L39;
        Intrinsics.x("mScaleAnim");
    L40:
        r1.reverse();
        r12 = 2;
        goto L41
    L39:
        r1 = r14;
        goto L40
    L43:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        if (r.f(this.f.values()) == true) goto L8;
        Iterator<com.yy.hiyo.channel.plugins.radio.sticker.d> r0 = this.f.values().iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        removeView(r0.next());
    L8:
        this.f.clear();
        this.d = null;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.d
    public void g1(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r6) {
        Intrinsics.checkNotNullParameter(r6, "stickerInfo");
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r0 = this.d;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.E());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L24;
        com.yy.hiyo.channel.plugins.radio.sticker.d r2 = this.f.get(Long.valueOf(r6.e()));
        if (r2 != null) goto L12;
        return;
    L12:
        if (R3(r2) == false) goto L16;
        m.l("Sticker_StickerDisplayPanel", "onStickerPosChanged, deletable, stickerInfo=" + r6, new Object[0]);
        T3();
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r3 = this.d;
        if (r3 == null) goto L22;
        r3.ju(r6);
    L22:
        this.g = false;
        return;
    L16:
        m.l("Sticker_StickerDisplayPanel", "onStickerPosChanged, undeletable, stickerInfo=" + r6, new Object[0]);
        ObjectAnimator r4 = this.p;
        if (r4 != null) goto L19;
        Intrinsics.x("mTranslationInAnim");
        r4 = null;
    L19:
        r4.reverse();
        V3(true);
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r5 = this.d;
        if (r5 == null) goto L22;
        com.yy.hiyo.channel.plugins.radio.sticker.display.a.C1645a.a(r5, r6, null, 2, null);
        goto L22
    L24:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.d
    @NotNull
    public int[] getLimit() {
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r0 = this.d;
        if (r0 == null) goto L7;
        View r1 = r0.V0();
        if (r1 == null) goto L7;
        View r2 = r1.findViewById(R.id.publicScreenHolder);
    L8:
        int[] r3 = new int[2];
        if (r2 == null) goto L14;
        r2.getLocationInWindow(r3);
        if (e0.f() == false) goto L13;
        r3[0] = r3[0] + r2.getWidth();
    L13:
        r3[1] = r3[1] - SystemUtils.m(getContext());
    L14:
        return r3;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.b
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.b
    public void i6(boolean r6) {
        if (r.g(this.f) == true) goto L18;
        Iterator<com.yy.hiyo.channel.plugins.radio.sticker.d> r0 = this.f.values().iterator();
    L6:
        if (r0.hasNext() == false) goto L28;
        com.yy.hiyo.channel.plugins.radio.sticker.d r1 = r0.next();
        r1.v3(r6);
        if (r6 == true) goto L6;
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r2 = this.d;
        if (r2 == null) goto L12;
        Boolean r3 = Boolean.valueOf(r2.E());
    L14:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L6;
        r1.B3();
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r4 = this.d;
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.plugins.radio.sticker.display.a.C1645a.a(r4, r1.getInfo(), null, 2, null);
        goto L6
    L12:
        r3 = null;
        goto L14
    L28:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.d
    public void k0(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r2, @Nullable com.yy.hiyo.channel.plugins.radio.sticker.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "stickerInfo");
        com.yy.hiyo.channel.plugins.radio.sticker.display.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.jd(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.b
    public void setPresenter(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.display.a r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.d = r2;
    }
}
