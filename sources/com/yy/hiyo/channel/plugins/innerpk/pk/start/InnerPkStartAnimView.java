package com.yy.hiyo.channel.plugins.innerpk.pk.start;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.audiopk.pk.start.PkStartAnimPresenter;
import com.yy.hiyo.mvp.base.x;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InnerPkStartAnimView extends YYConstraintLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final Function0<Unit> d;

    @NotNull
    private final com.yy.hiyo.channel.plugins.innerpk.databinding.b f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    @JvmOverloads
    public InnerPkStartAnimView(@NotNull Context r4, @Nullable AttributeSet r5, int r6, @NotNull Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r7, "onEnd");
        super(r4, r5, r6);
        this.d = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.innerpk.databinding.b r10 = com.yy.hiyo.channel.plugins.innerpk.databinding.b.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…tartViewBinding::inflate)");
        this.f = r10;
        this.g = k.b(InnerPkStartAnimView$innerLifeCycleOwner$2.INSTANCE);
        com.yy.weight.extensions.k.J(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.yy.hiyo.channel.plugins.innerpk.databinding.b.b(r11, this);
        goto L7
    }

    public /* synthetic */ InnerPkStartAnimView(Context r1, AttributeSet r2, int r3, Function0 r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3, r4);
    }

    private final void B3(final View r4, final Function0<Unit> r5) {
        final InnerPkStartAnimView$startCountDownAnim$showAnim$1 r0 = InnerPkStartAnimView$startCountDownAnim$showAnim$1.INSTANCE;
        final InnerPkStartAnimView$startCountDownAnim$hideAnim$1 r1 = InnerPkStartAnimView$startCountDownAnim$hideAnim$1.INSTANCE;
        final n<View, Integer, Function0<? extends Unit>, Unit> r2 = new InnerPkStartAnimView$startCountDownAnim$combineAnim$1(r0, r1);
        r2.invoke(r4, Integer.valueOf(R.drawable.audio_pk_start_three), new InnerPkStartAnimView$startCountDownAnim$1(r2, r4, r5));
    }

    private final x getInnerLifeCycleOwner() {
        return (x) this.g.getValue();
    }

    public static /* synthetic */ void r3(InnerPkStartAnimView r0, PkStartAnimPresenter r1, Triple r2) {
        v3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(Function0 r0) {
        z3(r0);
    }

    public static final /* synthetic */ void t3(InnerPkStartAnimView r0, PkStartAnimPresenter r1, Triple r2) {
        r0.u3(r1, r2);
    }

    private final void u3(PkStartAnimPresenter r3, Triple<Boolean, Boolean, String> r4) {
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
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L13;
        throw e;
    }

    private static final void v3(final InnerPkStartAnimView r2, final PkStartAnimPresenter r3, final Triple r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$vm");
        if (((Boolean) r4.getFirst()).booleanValue() == false) goto L5;
        r2.w3(com.yy.appbase.extension.a.a((Boolean) r4.getSecond()), new InnerPkStartAnimView$setPresenter$1$1(r2, r3, r4));
        com.yy.weight.extensions.k.Y(r2);
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r2.u3(r3, r4);
    }

    private final void w3(boolean r4, final Function0<Unit> r5) {
        m.l("InnerPkStartAnimView", "startAnim hasCountDown " + r4, new Object[0]);
        this.f.b.setAlpha(0.0f);
        this.f.d.setAlpha(1.0f);
        ViewCompat.e(this.f.b).b(1.0f).o();
        if (r4 == false) goto L5;
        RecycleImageView r6 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.countDownIcon");
        B3(r6, new InnerPkStartAnimView$startAnim$1(this, r5));
        return;
    L5:
        y3(new InnerPkStartAnimView$startAnim$2(r5));
    }

    private static final void z3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$onEnd");
        r1.invoke();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setPresenter(@NotNull final PkStartAnimPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "vm");
        getInnerLifeCycleOwner().E0(Lifecycle.Event.ON_RESUME);
        r4.zf().j(getInnerLifeCycleOwner(), new b(this, r4));
    }

    public final void y3(@NotNull final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "onEnd");
        this.f.d.setScaleX(0.0f);
        this.f.d.setScaleY(0.0f);
        this.f.d.setAlpha(1.0f);
        RecycleImageView r0 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.iconInnerPk");
        com.yy.weight.extensions.k.Y(r0);
        ViewCompat.e(this.f.d).g(1.0f).h(1.0f).i(500).j(new AccelerateDecelerateInterpolator()).m(180).o();
        ViewCompat.e(this).b(0.0f).r(new com.yy.hiyo.channel.plugins.innerpk.pk.start.a(r5)).m(2800).o();
    }
}
