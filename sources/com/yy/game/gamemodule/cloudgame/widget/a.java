package com.yy.game.gamemodule.cloudgame.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.game.databinding.s;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.game.framework.container.ui.loading.d {

    @NotNull
    public static final C0874a v = null;
    private View t;

    @NotNull
    private final s u;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.cloudgame.widget.a$a, reason: collision with other inner class name */
    public static final class C0874a {
        private C0874a() {
        }

        public /* synthetic */ C0874a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            StringBuilder r0 = new StringBuilder();
            r0.append("CloudGameLoadingPage svga load error, ");
            if (r3 == null) goto L5;
            String r4 = r3.getMessage();
        L6:
            r0.append(r4);
            com.yy.base.logger.m.d("CloudGameLoadingPage", r0.toString(), new Object[0]);
            return;
        L5:
            r4 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            this.a.getBinding().f.A();
        }
    }

    static {
        v = new C0874a(null);
    }

    public a(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        s r7 = s.c(r2, this, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, fal…dingPageBinding::inflate)");
        this.u = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = s.c(r8, this, false);
        goto L7
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void Z(@Nullable Context r3) {
        YYConstraintLayout r4 = this.u.b();
        Intrinsics.checkNotNullExpressionValue(r4, "binding.root");
        this.t = r4;
        if (r4 != null) goto L5;
        Intrinsics.x("mView");
        r4 = null;
    L5:
        addView(r4, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void f0() {
    }

    @NotNull
    public final s getBinding() {
        return this.u;
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void i0() {
        this.u.f.I();
        this.u.g.stopFlipping();
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void n0(@Nullable GameInfo r1) {
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void o0(int r2) {
        this.u.c.setProgress(r2);
    }

    @Override // com.yy.hiyo.game.framework.container.ui.loading.d
    public void q0(@Nullable GameInfo r4) {
        RoundConerImageView r0 = this.u.d;
        Intrinsics.e(r4);
        com.yy.base.imageloader.g.Q(r0, r4.getIconUrl());
        this.u.i.setText(r4.getGname());
        DyResLoader r5 = DyResLoader.a;
        YYSvgaImageView r1 = this.u.f;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.game.a.v;
        Intrinsics.checkNotNullExpressionValue(r2, "game_queue_loading");
        r5.k(r1, r2, new b(this));
        this.u.g.setFlipInterval(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        this.u.g.startFlipping();
    }
}
