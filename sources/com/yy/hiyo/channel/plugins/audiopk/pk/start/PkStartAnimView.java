package com.yy.hiyo.channel.plugins.audiopk.pk.start;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.e0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.x;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PkStartAnimView extends YYConstraintLayout {

    @NotNull
    private final Function0<Unit> d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.databinding.k g;

    @JvmOverloads
    public PkStartAnimView(@NotNull Context r4, @Nullable AttributeSet r5, int r6, @NotNull Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r7, "onEnd");
        super(r4, r5, r6);
        this.d = r7;
        this.f = kotlin.k.b(PkStartAnimView$innerLifeCycleOwner$2.INSTANCE);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.audiopk.databinding.k r10 = com.yy.hiyo.channel.plugins.audiopk.databinding.k.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(\n        …inding::inflate\n        )");
        this.g = r10;
        DyResLoader r11 = DyResLoader.a;
        RecycleImageView r12 = r10.f;
        com.yy.hiyo.dyres.inner.d r13 = com.yy.hiyo.channel.plugins.audiopk.b.C;
        Intrinsics.checkNotNullExpressionValue(r13, "audio_pk_start_anim_light");
        r11.f(r12, r13);
        com.yy.weight.extensions.k.J(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r14 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r10 = com.yy.hiyo.channel.plugins.audiopk.databinding.k.b(r14, this);
        goto L7
    }

    public /* synthetic */ PkStartAnimView(Context r1, AttributeSet r2, int r3, Function0 r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3, r4);
    }

    private final void B3(boolean r4, final Function0<Unit> r5) {
        com.yy.base.logger.m.l("FTAPk.PkStartAnimView", "startAnim hasCountDown " + r4, new Object[0]);
        this.g.b.setAlpha(0.0f);
        ViewCompat.e(this.g.b).b(1.0f).o();
        if (r4 == false) goto L5;
        RecycleImageView r6 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.countDownIcon");
        K3(r6, new PkStartAnimView$startAnim$1(this, r5));
        return;
    L5:
        C3(new PkStartAnimView$startAnim$2(r5));
    }

    private final void C3(final Function0<Unit> r9) {
        if (this.g.g != null) goto L6;
        return;
    L6:
        if (e0.i() == false) goto L8;
        final int r0 = -1;
    L9:
        PkTeamLeftView r1 = this.g.k;
        r1.setTranslationX(-r1.getMeasuredWidth());
        PkTeamLeftView r2 = this.g.k;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.teamLeft");
        com.yy.weight.extensions.k.Y(r2);
        PkTeamRightView r3 = this.g.l;
        r3.setTranslationX(r3.getMeasuredWidth());
        PkTeamRightView r4 = this.g.l;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.teamRight");
        com.yy.weight.extensions.k.Y(r4);
        ValueAnimator r5 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        com.yy.base.ani.a.c(r5, this, "");
        r5.addUpdateListener(new i(this, r0));
        r5.setDuration(300);
        r5.setInterpolator(new AccelerateInterpolator());
        r5.start();
        this.g.g.setAlpha(0.0f);
        this.g.g.setScaleX(0.5f);
        this.g.g.setScaleY(0.5f);
        RecycleImageView r6 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.iconP");
        com.yy.weight.extensions.k.Y(r6);
        ViewCompat.e(this.g.g).g(1.0f).h(1.0f).b(1.0f).i(500).j(new AccelerateDecelerateInterpolator()).m(180).o();
        this.g.d.setAlpha(0.0f);
        this.g.d.setScaleX(0.5f);
        this.g.d.setScaleY(0.5f);
        RecycleImageView r7 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.iconK");
        com.yy.weight.extensions.k.Y(r7);
        ViewCompat.e(this.g.d).g(1.0f).h(1.0f).b(1.0f).i(500).m(180).j(new AccelerateDecelerateInterpolator()).o();
        this.g.f.setScaleX(0.8f);
        this.g.f.setScaleY(0.8f);
        this.g.f.setAlpha(0.0f);
        RecycleImageView r8 = this.g.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.iconLight");
        com.yy.weight.extensions.k.Y(r8);
        ViewCompat.e(this.g.f).b(1.0f).i(700).g(1.0f).h(1.0f).j(new AccelerateDecelerateInterpolator()).m(280).r(new j(this)).o();
        ViewCompat.e(this).b(0.0f).r(new k(r9)).m(2800).o();
        return;
    L8:
        r0 = 1;
        goto L9
    }

    private static final void D3(PkStartAnimView r3, int r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r5, "it");
        Object r6 = r5.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        float r7 = ((Float) r6).floatValue();
        PkTeamLeftView r0 = r3.g.k;
        float r8 = r4;
        float r1 = 1.0f - r7;
        r0.setTranslationX(((-r1) * r8) * r0.getMeasuredWidth());
        PkTeamRightView r9 = r3.g.l;
        r9.setTranslationX((r8 * r1) * r9.getMeasuredWidth());
    }

    private static final void H3(PkStartAnimView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ViewCompat.e(r2.g.f).g(0.9f).h(0.9f).b(0.8f).i(1500).o();
    }

    private static final void J3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$onEnd");
        r1.invoke();
    }

    private final void K3(final View r4, final Function0<Unit> r5) {
        final PkStartAnimView$startCountDownAnim$showAnim$1 r0 = PkStartAnimView$startCountDownAnim$showAnim$1.INSTANCE;
        final PkStartAnimView$startCountDownAnim$hideAnim$1 r1 = PkStartAnimView$startCountDownAnim$hideAnim$1.INSTANCE;
        final kotlin.jvm.functions.n<View, Integer, Function0<? extends Unit>, Unit> r2 = new PkStartAnimView$startCountDownAnim$combineAnim$1(r0, r1);
        r2.invoke(r4, Integer.valueOf(R.drawable.audio_pk_start_three), new PkStartAnimView$startCountDownAnim$1(r2, r4, r5));
    }

    private final x getInnerLifeCycleOwner() {
        return (x) this.f.getValue();
    }

    public static /* synthetic */ void r3(PkStartAnimView r0, int r1, ValueAnimator r2) {
        D3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(PkStartAnimView r0) {
        H3(r0);
    }

    public static /* synthetic */ void t3(Function0 r0) {
        J3(r0);
    }

    public static /* synthetic */ void u3(PkStartAnimView r0, PkStartAnimPresenter r1, Triple r2) {
        z3(r0, r1, r2);
    }

    public static final /* synthetic */ void v3(PkStartAnimView r0, PkStartAnimPresenter r1, Triple r2) {
        r0.y3(r1, r2);
    }

    public static final /* synthetic */ void w3(PkStartAnimView r0, Function0 r1) {
        r0.C3(r1);
    }

    private final void y3(PkStartAnimPresenter r3, Triple<Boolean, Boolean, String> r4) {
        getInnerLifeCycleOwner().E0(Lifecycle.Event.ON_DESTROY);
        r3.Bf(r4.getThird());
        if (getParent() != null) goto L5;
    L13:
        this.d.invoke();
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r5 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r5).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private static final void z3(final PkStartAnimView r2, final PkStartAnimPresenter r3, final Triple r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$vm");
        if (((Boolean) r4.getFirst()).booleanValue() == false) goto L5;
        r2.g.k.X(r3, r3.yf());
        r2.g.l.X(r3, r3.xf());
        r2.B3(com.yy.appbase.extension.a.a((Boolean) r4.getSecond()), new PkStartAnimView$setPresenter$1$1(r2, r3, r4));
        com.yy.weight.extensions.k.Y(r2);
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r2.y3(r3, r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPresenter(@NotNull final PkStartAnimPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "vm");
        getInnerLifeCycleOwner().E0(Lifecycle.Event.ON_RESUME);
        r4.zf().j(getInnerLifeCycleOwner(), new l(this, r4));
    }
}
