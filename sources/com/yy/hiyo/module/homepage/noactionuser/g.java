package com.yy.hiyo.module.homepage.noactionuser;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends l {

    @Nullable
    private d a;
    private boolean b;

    public g(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.b = true;
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setBackgroundColor(x0.b(R.color.color_black_50));
    }

    public static /* synthetic */ void U(g r0, ValueAnimator r1) {
        V(r0, r1);
    }

    private static final void V(g r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.setBackgroundColor(Color.argb((int) (((Float) r3).floatValue() * 255), 0, 0, 0));
    }

    private final void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 0.5f});
        String r0 = "{\n            YYValueAni…Float(0f, 0.5f)\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        com.yy.base.ani.a.c(r3, this, "");
        r3.addUpdateListener(new f(this));
        r3.start();
        return;
    L5:
        r3 = com.yy.base.ani.h.ofFloat(new float[]{0.5f, 0.0f});
        r0 = "{\n            YYValueAni…Float(0.5f, 0f)\n        }";
        goto L6
    }

    public final boolean getCloseByOutSide() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        dimBg(false);
        if (this.b == false) goto L8;
        d r0 = this.a;
        if (r0 == null) goto L9;
        r0.M0();
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        dimBg(true);
    }

    public final void setCloseByOutSide(boolean r1) {
        this.b = r1;
    }

    public final void setPanelCallback(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "panelCallback");
        this.a = r2;
    }
}
