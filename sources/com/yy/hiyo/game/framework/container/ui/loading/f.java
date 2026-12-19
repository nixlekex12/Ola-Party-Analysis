package com.yy.hiyo.game.framework.container.ui.loading;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.DR;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f extends d {
    private com.yy.hiyo.game.framework.databinding.d t;

    @Nullable
    private AnimatorSet u;

    @Nullable
    private GameInfo v;
    private boolean w;

    public static final class a implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "filePath");
            com.yy.hiyo.game.framework.databinding.d r0 = f.r0(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("vb");
            r0 = null;
        L5:
            r0.c.qc(r2);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f.t0(this.a);
        }
    }

    public f(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public static final /* synthetic */ com.yy.hiyo.game.framework.databinding.d r0(f r0) {
        return r0.t;
    }

    public static final /* synthetic */ void t0(f r0) {
        r0.u0();
    }

    private final void u0() {
        GameInfo r0 = this.v;
        if (r0 == null) goto L7;
        String r1 = r0.gid;
        if (r1 == null) goto L7;
        String r2 = na.b.b(r1);
    L8:
        m.l("PokerGameLoadingPage", "loadResource:" + r2, new Object[0]);
        com.yy.hiyo.game.framework.databinding.d r3 = null;
        if (TextUtils.isEmpty(r2) == true) goto L15;
        com.yy.hiyo.game.framework.databinding.d r4 = this.t;
        if (r4 != null) goto L13;
        Intrinsics.x("vb");
    L14:
        r3.c.setEffectUrl(r2);
        return;
    L13:
        r3 = r4;
        goto L14
    L15:
        com.yy.hiyo.game.framework.databinding.d r5 = this.t;
        if (r5 != null) goto L18;
        Intrinsics.x("vb");
    L19:
        r3.c.pc(R.drawable.poker_game_logo_icon);
        DyResLoader r6 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r7 = DR.icon_dezhoupoker_logo;
        Intrinsics.checkNotNullExpressionValue(r7, "icon_dezhoupoker_logo");
        r6.c(r7, new a(this));
        return;
    L18:
        r3 = r5;
    L7:
        r2 = "";
        goto L8
    }

    private final void v0() {
        AnimatorSet r0 = this.u;
        if (r0 == null) goto L5;
        r0.cancel();
        r0.removeAllListeners();
    L5:
        com.yy.hiyo.game.framework.databinding.d r1 = this.t;
        if (r1 != null) goto L8;
        Intrinsics.x("vb");
        r1 = null;
    L8:
        r1.c.destroy();
        this.u = null;
    }

    private final void w0() {
        AnimatorSet r0 = this.u;
        com.yy.hiyo.game.framework.databinding.d r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L9;
        return;
    L9:
        com.yy.hiyo.game.framework.databinding.d r3 = this.t;
        if (r3 != null) goto L12;
        Intrinsics.x("vb");
        r3 = null;
    L12:
        ObjectAnimator r4 = g.a(r3.c, View.SCALE_X, new float[]{0.0f, 1.1f, 1.0f});
        com.yy.hiyo.game.framework.databinding.d r5 = this.t;
        if (r5 != null) goto L15;
        Intrinsics.x("vb");
    L16:
        ObjectAnimator r6 = g.a(r1.c, View.SCALE_Y, new float[]{0.0f, 1.1f, 1.0f});
        AnimatorSet r7 = com.yy.base.ani.f.a();
        this.u = r7;
        Intrinsics.e(r7);
        r7.setDuration(1000);
        r7.playTogether(new Animator[]{r4, r6});
        r7.addListener(new b(this));
        r7.start();
        return;
    L15:
        r1 = r5;
        goto L16
    L5:
        r2 = null;
        goto L7
    }

    private final void x0(GameInfo r1) {
        this.v = r1;
        u0();
        this.q = 2;
        m0();
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void Z(@Nullable Context r5) {
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.game.framework.databinding.d r6 = com.yy.hiyo.game.framework.databinding.d.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        this.t = r6;
        com.yy.hiyo.game.framework.databinding.d r1 = null;
        if (r6 != null) goto L10;
        Intrinsics.x("vb");
        r6 = null;
    L10:
        com.yy.base.imageloader.g.s0(r6.b, com.yy.hiyo.game.framework.f.e.f()).p(R.drawable.poker_game_loading_bg).m();
        com.yy.hiyo.game.framework.databinding.d r7 = this.t;
        if (r7 != null) goto L13;
        Intrinsics.x("vb");
    L14:
        r1.c.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
        return;
    L13:
        r1 = r7;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r3 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r6 = com.yy.hiyo.game.framework.databinding.d.c(r3, this, true);
        goto L7
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void f0() {
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void i0() {
        v0();
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void j0(boolean r1) {
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void n0(@Nullable GameInfo r1) {
        x0(r1);
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void o0(int r5) {
        if (r5 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        com.yy.hiyo.game.framework.databinding.d r2 = null;
        if (r1 == false) goto L18;
        com.yy.hiyo.game.framework.databinding.d r3 = this.t;
        if (r3 != null) goto L13;
        Intrinsics.x("vb");
        r3 = null;
    L13:
        r3.f.setVisibility(0);
        com.yy.hiyo.game.framework.databinding.d r0 = this.t;
        if (r0 != null) goto L16;
        Intrinsics.x("vb");
    L17:
        r2.f.setProgress(r5);
        return;
    L16:
        r2 = r0;
        goto L17
    L18:
        com.yy.hiyo.game.framework.databinding.d r6 = this.t;
        if (r6 != null) goto L21;
        Intrinsics.x("vb");
    L22:
        r2.f.setVisibility(8);
        return;
    L21:
        r2 = r6;
        goto L22
    L5:
        if (r5 >= 100) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void q0(@Nullable GameInfo r1) {
        x0(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r3) {
        int r0 = getVisibility();
        super.setVisibility(r3);
        if (this.w == true) goto L10;
        if (r3 == 0) goto L6;
        v0();
        return;
    L6:
        if (r0 == r3) goto L12;
        if (r3 != 0) goto L13;
        w0();
        return;
    L13:
        return;
    L12:
        return;
    }
}
