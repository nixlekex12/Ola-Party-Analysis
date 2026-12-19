package com.yy.hiyo.wallet.prop.gift.ui.freegift;

import android.animation.Animator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends k {

    @NotNull
    public static final a s = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            m.l("FloatGroupView", "float animation cancel: %s", new Object[]{Integer.valueOf(hashCode())});
            if (this.a.r == true) goto L5;
            return;
        L5:
            if (this.a.b.b() != 2) goto L9;
            this.a.mc();
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            m.l("FloatGroupView", "float animation end: %s", new Object[]{Integer.valueOf(hashCode())});
            if (this.a.r == false) goto L8;
            if (this.a.b.b() != 2) goto L11;
        L9:
            this.a.mc();
            return;
        L11:
            return;
        L8:
            if (this.a.getParent() != null) goto L9;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            m.l("FloatGroupView", "start float animation : %s", new Object[]{Integer.valueOf(hashCode())});
            this.a.setVisibility(0);
        }
    }

    static {
        s = new a(null);
    }

    public c(@NotNull Context r2, @NotNull e r3, @NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "presenter");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        super(r2, r3, r4);
    }

    private final long getDuration() {
        if (this.b.b() != 2) goto L7;
        Object r0 = this.b.a();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.revenue.gift.bean.ActivityPropertyInfo");
        com.yy.hiyo.wallet.base.revenue.gift.bean.a r1 = (com.yy.hiyo.wallet.base.revenue.gift.bean.a) r0;
        if (r1.c() <= 0) goto L7;
        int r2 = r1.c() * 1000;
    L8:
        int r3 = r2 / 2;
        return this.a.nextInt(r3) + r3;
    L7:
        r2 = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        goto L8
    }

    private final long pc(int r3) {
        return (this.a.nextInt(500) + CrashConfig.DEFAULT_MAX_NO_OF_LINES) * r3;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.k, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.k, com.yy.hiyo.wallet.prop.gift.ui.freegift.f
    public void t6(@Nullable ViewGroup r7) {
        setEnabled(true);
        this.c = r7;
        if ((this.b.a() instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.a) == false) goto L5;
        Object r8 = this.b.a();
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.revenue.gift.bean.ActivityPropertyInfo");
        int r9 = ((com.yy.hiyo.wallet.base.revenue.gift.bean.a) r8).b();
    L6:
        long r1 = pc(r9);
        if (getParent() == null) goto L9;
        m.l("FloatGroupView", "removed from parent : %s", new Object[]{Integer.valueOf(hashCode())});
        ViewParent r10 = getParent();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r10).removeView(this);
    L9:
        this.c.addView(this, this.h);
        this.n = this.a.nextInt(this.p - this.j);
        if (e0.i() == false) goto L12;
        this.n = -this.n;
    L12:
        int r11 = this.q - this.k;
        this.o = r11;
        m.l("enterAnim", "mRangeY = %s", new Object[]{Integer.valueOf(r11)});
        setTranslationX(this.n);
        if (this.f != null) goto L15;
        this.f = com.yy.base.ani.g.b(this, "translationY", new float[]{-this.k, this.o});
    L15:
        this.f.removeAllListeners();
        this.f.setStartDelay(r1);
        this.f.setDuration(getDuration());
        setVisibility(8);
        this.f.addListener(new b(this));
        this.f.start();
        return;
    L5:
        r9 = 1;
        goto L6
    }
}
