package com.yy.game.gamemodule.cloudgame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.game.databinding.q;
import com.yy.game.databinding.t;
import com.yy.game.gamemodule.cloudgame.widget.FunctionContainer;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class CloudGameWindow extends AbsGameWindow implements c {

    @NotNull
    public static final a s = null;

    @Nullable
    private final com.yy.game.gamemodule.cloudgame.a n;

    @NotNull
    private final j o;

    @NotNull
    private final j p;

    @Nullable
    private View q;

    @Nullable
    private View r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        s = new a(null);
    }

    private final void Mc() {
        View r0 = this.r;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L25;
        ViewFlipper r3 = getMQueueLayoutBinding().f;
        if (r3 != null) goto L12;
    L14:
        r1 = false;
    L15:
        if (r1 == true) goto L17;
        return;
    L17:
        if (this.c.getVisibility() != 8) goto L27;
        ViewFlipper r4 = getMQueueLayoutBinding().f;
        if (r4 == null) goto L21;
        r4.setFlipInterval(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
    L21:
        ViewFlipper r5 = getMQueueLayoutBinding().f;
        if (r5 == null) goto L28;
        r5.startFlipping();
        return;
    L28:
        return;
    L27:
        return;
    L12:
        if (r3.isFlipping() == true) goto L14;
    L25:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        r2 = true;
        goto L8
    }

    private final q getMFunctionLayoutBinding() {
        return (q) this.o.getValue();
    }

    private final t getMQueueLayoutBinding() {
        return (t) this.p.getValue();
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow, com.yy.hiyo.game.framework.core.gameview.b
    public void A0() {
        super.A0();
        View r0 = this.q;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        FunctionContainer r1 = getMFunctionLayoutBinding().b;
        if (r1 == null) goto L9;
        r1.Ec();
    L9:
        Mc();
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    @NotNull
    public com.yy.hiyo.game.framework.container.ui.loading.d Ec() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        return new com.yy.game.gamemodule.cloudgame.widget.a(r1);
    }

    @Override // com.yy.game.gamemodule.cloudgame.c
    public void H0(int r2) {
        com.yy.hiyo.game.framework.core.gameview.c r0 = this.d;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    public void Jc(@Nullable RecycleImageView r1) {
    }

    @Override // com.yy.game.gamemodule.cloudgame.c
    public void r() {
        com.yy.game.gamemodule.cloudgame.a r0 = this.n;
        if (r0 == null) goto L6;
        r0.XG();
        return;
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    public void wc(@Nullable RelativeLayout r4) {
        YYConstraintLayout r0 = getMFunctionLayoutBinding().b();
        this.q = r0;
        Intrinsics.e(r0);
        r0.setVisibility(8);
        FunctionContainer r1 = getMFunctionLayoutBinding().b;
        if (r1 == null) goto L6;
        r1.setCallback(this);
    L6:
        if (r4 == null) goto L9;
        r4.addView(this.q, new RelativeLayout.LayoutParams(-1, -1));
        return;
    }
}
