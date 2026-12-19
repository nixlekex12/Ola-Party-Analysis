package com.yy.hiyo.plugintools.throwthunder.ui;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.callback.g;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.databinding.s;
import com.yy.hiyo.plugintools.throwthunder.data.ThrowThunderData;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.throwthunder.ThunderMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ThrowThunderSeatAnimView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.plugintools.b {

    @NotNull
    private final j d;

    @NotNull
    private final s f;

    @Nullable
    private l0 g;

    @Nullable
    private ThrowThunderData h;
    private int i;

    @NotNull
    private final j j;

    public static abstract class a extends g {
        private boolean a;

        public a() {
        }

        public final boolean a() {
            return this.a;
        }

        public final void c(boolean r1) {
            this.a = r1;
        }
    }

    public static final class b extends a {
        final /* synthetic */ ThrowThunderSeatAnimView b;

        b(ThrowThunderSeatAnimView r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (a() == false) goto L5;
            return;
        L5:
            c(true);
            ThrowThunderSeatAnimView.y3(this.b, false, 1, null);
        }
    }

    public static final class c extends a {
        final /* synthetic */ Function0<Unit> b;

        c(Function0<Unit> r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (a() == false) goto L5;
            return;
        L5:
            c(true);
            this.b.invoke();
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ThrowThunderSeatAnimView a;
        final /* synthetic */ long b;
        final /* synthetic */ e c;

        d(ThrowThunderSeatAnimView r1, long r2, e r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.d("ThrowThunderSeatAnimView", "onFailed!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r13) {
            if (r13 == null) goto L18;
            ThrowThunderSeatAnimView r0 = this.a;
            long r1 = this.b;
            e r3 = this.c;
            ThrowThunderSeatAnimView.r3(r0).d.setLoops(1);
            if (r1 > 0) goto L7;
            ThrowThunderSeatAnimView.t3(r0);
            return;
        L7:
            long r8 = ((long) r13.w()) - (((long) r13.s()) * r1);
            if (r8 >= 0) goto L10;
            r8 = 0;
        L10:
            boolean r2 = false;
            m.l("ThrowThunderSeatAnimView", "startFrame: " + r8, new Object[0]);
            if (0 <= r8) goto L13;
        L15:
            if (r2 == false) goto L19;
            ThrowThunderSeatAnimView.r3(r0).d.G((int) r8, true);
            ThrowThunderSeatAnimView.r3(r0).d.setCallback(r3);
            return;
        L19:
            return;
        L13:
            if (r8 >= r13.w()) goto L15;
            r2 = true;
            goto L15
        }
    }

    public static final class e extends a {
        final /* synthetic */ ThrowThunderSeatAnimView b;

        e(ThrowThunderSeatAnimView r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (a() == false) goto L5;
            return;
        L5:
            c(true);
            ThrowThunderSeatAnimView.t3(this.b);
        }
    }

    @JvmOverloads
    public ThrowThunderSeatAnimView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        this.d = k.b(new ThrowThunderSeatAnimView$mBinder$2(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        s r7 = s.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eatAnimVBinding::inflate)");
        this.f = r7;
        this.j = k.b(new ThrowThunderSeatAnimView$mCountDownTimer$2(this));
        setClipChildren(false);
        com.yy.weight.extensions.k.J(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = s.b(r8, this);
        goto L7
    }

    public /* synthetic */ ThrowThunderSeatAnimView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final boolean B3(long r6) {
        l0 r0 = this.g;
        if (r0 == null) goto L5;
        long r3 = r0.uid();
    L7:
        if (this.g != null) goto L9;
    L16:
        return true;
    L9:
        if (r3 == 0) goto L16;
        if (r6 == 0) goto L16;
        if (r3 != r6) goto L16;
        return false;
    L5:
        r3 = 0;
        goto L7
    }

    private final void C3() {
        this.i = 3;
        m.l("ThrowThunderSeatAnimView", "playBigBurstAnim", new Object[0]);
        H3(new ThrowThunderSeatAnimView$playBigBurstAnim$1(this));
    }

    private final void D3() {
        ThrowThunderData r0 = this.h;
        if (r0 == null) goto L6;
        r0.setShowedBurstAnim(true);
    L6:
        this.f.b.setLoops(1);
        SVGAImageView r1 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.thunderBurstIv");
        com.yy.weight.extensions.k.Y(r1);
        DyResLoader r2 = DyResLoader.a;
        SVGAImageView r3 = this.f.b;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.plugintools.a.s;
        Intrinsics.checkNotNullExpressionValue(r4, "throw_thunder_anim_seat_bg");
        r2.m(r3, r4, true);
        this.f.b.setCallback(new b(this));
    }

    private final void H3(Function0<Unit> r5) {
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.f.d;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.plugintools.a.p;
        Intrinsics.checkNotNullExpressionValue(r2, "throw_thunder_anim_end");
        r0.m(r1, r2, true);
        this.f.d.setCallback(new c(r5));
    }

    private final void J3(long r6) {
        this.i = 2;
        e r0 = new e(this);
        SVGAImageView r1 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.thunderLogoIv");
        com.yy.weight.extensions.k.J(r1);
        SVGAImageView r2 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.thunderLogoBurstIv");
        com.yy.weight.extensions.k.Y(r2);
        DyResLoader r3 = DyResLoader.a;
        SVGAImageView r4 = this.f.d;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.plugintools.a.q;
        Intrinsics.checkNotNullExpressionValue(r5, "throw_thunder_anim_last_time");
        r3.k(r4, r5, new d(this, r6, r0));
    }

    private final void K3() {
        this.i = 1;
        this.f.f.setLoops(-1);
        DyResLoader r1 = DyResLoader.a;
        SVGAImageView r2 = this.f.f;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.plugintools.a.r;
        Intrinsics.checkNotNullExpressionValue(r3, "throw_thunder_anim_normal");
        r1.m(r2, r3, true);
        SVGAImageView r0 = this.f.d;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.plugintools.a.q;
        Intrinsics.checkNotNullExpressionValue(r4, "throw_thunder_anim_last_time");
        r1.m(r0, r4, false);
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final com.yy.hiyo.channel.pk.b getMCountDownTimer() {
        return (com.yy.hiyo.channel.pk.b) this.j.getValue();
    }

    public static final /* synthetic */ s r3(ThrowThunderSeatAnimView r0) {
        return r0.f;
    }

    public static final /* synthetic */ int s3(ThrowThunderSeatAnimView r0) {
        return r0.i;
    }

    private final void setRemainingTime(long r11) {
        if (r11 >= 0) goto L5;
        int r6 = 0;
    L11:
        this.f.h.setText(com.yy.hiyo.plugintools.throwthunder.e.a.a(r11));
        getMCountDownTimer().g(r11);
        m.l("ThrowThunderSeatAnimView", "setRemainingTime time: " + r11, new Object[0]);
        if (r6 != this.i) goto L14;
        return;
    L14:
        l0 r7 = this.g;
        if (r7 == null) goto L17;
        long r8 = r7.uid();
    L19:
        if (r8 > 0) goto L21;
        return;
    L21:
        z3();
        com.yy.weight.extensions.k.Y(this);
        if (r6 == 0) goto L28;
        if (r6 == 2) goto L27;
        if (r6 == 3) goto L26;
        K3();
        return;
    L26:
        C3();
        return;
    L27:
        J3(r11);
        return;
    L28:
        y3(this, false, 1, null);
        return;
    L17:
        r8 = 0;
        goto L19
    L5:
        if (r11 != 0) goto L8;
        r6 = 3;
        goto L11
    L8:
        if (r11 <= 5) goto L10;
        r6 = 1;
        goto L11
    L10:
        r6 = 2;
        goto L11
    }

    public static final /* synthetic */ void t3(ThrowThunderSeatAnimView r0) {
        r0.C3();
    }

    public static final /* synthetic */ void u3(ThrowThunderSeatAnimView r0) {
        r0.D3();
    }

    public static final /* synthetic */ void v3(ThrowThunderSeatAnimView r0, long r1) {
        r0.J3(r1);
    }

    private final void w3(boolean r2) {
        this.i = 0;
        this.h = null;
        getMBinder().a();
        getMCountDownTimer().i();
        this.f.d.I();
        this.f.b.I();
        this.f.f.I();
        if (r2 == true) goto L5;
        com.yy.weight.extensions.k.J(this);
        return;
    L5:
        if (getParent() != null) goto L7;
        return;
    L7:
        if ((getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r3 = getParent();     // Catch: Exception -> L10
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r3).removeView(this);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L22;
        throw e;
    L22:
        return;
    }

    static /* synthetic */ void y3(ThrowThunderSeatAnimView r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.w3(r1);
    }

    private final void z3() {
        com.opensource.svgaplayer.e r0 = this.f.b.getCallback();
        a r2 = null;
        if ((r0 instanceof a) == false) goto L5;
        a r1 = (a) r0;
    L7:
        if (r1 == null) goto L9;
        r1.c(true);
    L9:
        com.opensource.svgaplayer.e r3 = this.f.d.getCallback();
        if ((r3 instanceof a) == false) goto L12;
        r2 = (a) r3;
    L12:
        if (r2 == null) goto L14;
        r2.c(true);
    L14:
        this.f.d.I();
        this.f.b.I();
        this.f.f.I();
        SVGAImageView r4 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.thunderLogoBurstIv");
        com.yy.weight.extensions.k.Y(r4);
        YYTextView r5 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.thunderTimeTv");
        com.yy.weight.extensions.k.Y(r5);
        SVGAImageView r6 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.thunderBurstIv");
        com.yy.weight.extensions.k.E(r6);
        SVGAImageView r7 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.thunderLogoIv");
        com.yy.weight.extensions.k.Y(r7);
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void L3(@NotNull ThrowThunderData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (Intrinsics.c(this.h, r4) == false) goto L7;
        m.l("ThrowThunderSeatAnimView", "updateRemainingTime return!", new Object[0]);
        return;
    L7:
        if (r4.isShowedBurstAnim() == false) goto L10;
        m.l("ThrowThunderSeatAnimView", "updateRemainingTime isShowedBurstAnim return!", new Object[0]);
        return;
    L10:
        this.h = r4;
        getMBinder().a();
        getMBinder().d(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.b
    public void c(@NotNull l0 r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        this.g = r5;
        if (r5.uid() <= 0) goto L5;
        return;
    L5:
        if (getVisibility() != 0) goto L7;
        boolean r6 = true;
    L8:
        if (r6 == false) goto L12;
        y3(this, false, 1, null);
        return;
    L12:
        return;
    L7:
        r6 = false;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.b
    public void destroy() {
        this.g = null;
        w3(true);
    }

    @NotNull
    public final View getThunderLogo() {
        SVGAImageView r0 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.thunderLogoBurstIv");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getMCountDownTimer().b() <= 0) goto L6;
        getMCountDownTimer().f();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMCountDownTimer().e();
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_end_time", sourceClass = ThrowThunderData.class)
    public final void onGameIntervalTimeChanged(@NotNull com.yy.base.event.kvo.b r11) {
        Intrinsics.checkNotNullParameter(r11, "eventIntent");
        com.yy.hiyo.plugintools.throwthunder.data.c r12 = (com.yy.hiyo.plugintools.throwthunder.data.c) r11.o();
        if (r12 == null) goto L5;
        long r2 = r12.b();
    L7:
        if (B3(r2) == false) goto L10;
        y3(this, false, 1, null);
        return;
    L10:
        if (r12 == null) goto L16;
        long r6 = (r12.a() - SystemClock.elapsedRealtime()) / ((long) 1000);
        if (r6 <= 0) goto L14;
        setRemainingTime(r6);
        return;
    L14:
        y3(this, false, 1, null);
        return;
    L16:
        return;
    L5:
        r2 = 0;
        goto L7
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_user", sourceClass = ThrowThunderData.class)
    public final void onThunderUserChanged(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        ThunderMsg r7 = (ThunderMsg) r6.o();
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L9;
        return;
    L9:
        if (r7 == null) goto L11;
        Long r8 = r7.uid;
    L12:
        if (r8 != null) goto L14;
        long r3 = 0;
    L16:
        if (B3(r3) == false) goto L19;
        y3(this, false, 1, null);
        return;
    L19:
        return;
    L14:
        r3 = r8.longValue();
        goto L16
    L11:
        r8 = null;
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r2) {
        int r0 = getVisibility();
        super.setVisibility(r2);
        if (r0 == 0) goto L7;
        if (r2 != 0) goto L8;
        com.yy.hiyo.plugintools.throwthunder.d.a.k();
        return;
    L8:
        return;
    }
}
