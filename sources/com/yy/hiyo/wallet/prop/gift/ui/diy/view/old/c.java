package com.yy.hiyo.wallet.prop.gift.ui.diy.view.old;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.databinding.p;
import com.yy.weight.extensions.k;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
@SourceDebugExtension
public final class c extends YYConstraintLayout implements com.yy.hiyo.wallet.prop.gift.ui.diy.view.g {

    @NotNull
    private final Function0<Unit> d;

    @NotNull
    private final p f;

    @Nullable
    private AnimatorSet g;

    public static final class a extends com.yy.appbase.callback.g {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
            if (r1 != 15) goto L5;
            c.s3(this.a);
            return;
        L5:
            if (r1 != 25) goto L11;
            c.t3(this.a);
            return;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            c.u3(this.a);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.d("DiyGiftEffectView", "download error!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L4;
            c.r3(this.a).i.A();
            return;
        L4:
            m.d("DiyGiftEffectView", "download path error!", new Object[0]);
        }
    }

    @JvmOverloads
    public c(@NotNull Context r4, @NotNull Function0<Unit> r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "onFinish");
        super(r4, r6);
        this.d = r5;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        p r9 = p.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…fectViewBinding::inflate)");
        this.f = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = p.b(r10, this);
        goto L7
    }

    public /* synthetic */ c(Context r1, Function0 r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private final void B3() {
        v3();
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.f.c, View.SCALE_X, new float[]{0.53f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.f.c, View.SCALE_Y, new float[]{0.53f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.a(this.f.c, View.TRANSLATION_Y, new float[]{-w0.d(21), 0.0f});
        AnimatorSet r4 = this.g;
        if (r4 == null) goto L6;
        r4.setDuration(350);
        r4.setInterpolator(new DecelerateInterpolator());
        r4.playTogether(new Animator[]{r0, r1, r3});
        r4.start();
        return;
    }

    private final void C3() {
        if (getParent() != null) goto L5;
    L13:
        w3();
        this.d.invoke();
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private final void D3(String r4, String r5, String r6) {
        YYConstraintLayout r0 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.contentContainer");
        k.E(r0);
        this.f.g.setText(r4);
        float r1 = 26;
        com.yy.base.imageloader.g.D(this.f.b, r5, w0.d(r1), w0.d(r1), R.drawable.ico_hago);
        this.f.h.setText(r6);
    }

    public static final /* synthetic */ p r3(c r0) {
        return r0.f;
    }

    public static final /* synthetic */ void s3(c r0) {
        r0.z3();
    }

    public static final /* synthetic */ void t3(c r0) {
        r0.B3();
    }

    public static final /* synthetic */ void u3(c r0) {
        r0.C3();
    }

    private final void v3() {
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L5;
        r0.cancel();
        r0.removeAllListeners();
    L5:
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.g = r1;
        com.yy.base.ani.a.c(r1, this.f.c, "");
    }

    private final void w3() {
        this.f.c.clearAnimation();
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L6;
        r0.cancel();
        r0.removeAllListeners();
        return;
    }

    private final void y3(String r11) {
        com.yy.appbase.resource.file.e r9 = new com.yy.appbase.resource.file.e(r11, "", null, -1, null, 16, null);
        this.f.i.setCallback(new a(this));
        ResPersistUtils.l(this.f.i, ResPersistUtils.Dir.GIFT_SVGA, r9, new b(this));
    }

    private final void z3() {
        this.f.c.setTranslationY(-w0.d(21));
        YYConstraintLayout r0 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.contentContainer");
        k.Y(r0);
        this.f.c.setScaleX(0.53f);
        this.f.c.setScaleY(0.53f);
        v3();
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.f.c, View.ALPHA, new float[]{0.0f, 1.0f});
        AnimatorSet r2 = this.g;
        if (r2 == null) goto L6;
        r2.setDuration(666);
        r2.play(r1);
        r2.start();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.diy.view.g
    public void P0(@NotNull com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "resConfig");
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r4, "senderNick");
        Intrinsics.checkNotNullParameter(r5, "senderHeader");
        Intrinsics.checkNotNullParameter(r6, "receiverNick");
        Intrinsics.checkNotNullParameter(r7, "receiverHeader");
        y3(r2.d());
        D3(r3, r5, r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.diy.view.g
    public void k2(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "result");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        this.f.d.lc(r2, r3);
    }
}
