package com.yy.hiyo.channel.plugins.pickme.ui;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.hiyo.channel.plugins.pickme.ui.view.PickMeStageView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class StageViewManager implements com.yy.hiyo.channel.plugins.pickme.ui.base.f {

    @NotNull
    private final YYPlaceHolderView a;
    private int b;

    @Nullable
    private PickMeStageView c;

    @Nullable
    private com.yy.hiyo.channel.plugins.pickme.ui.base.g d;

    public StageViewManager(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "viewContainer");
        this.a = r2;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.base.g g(StageViewManager r0) {
        return r0.d;
    }

    public static final /* synthetic */ int h(StageViewManager r0) {
        return r0.b;
    }

    private final void i() {
        PickMeStageView r0 = this.c;
        if (r0 != null) goto L13;
        Context r2 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "viewContainer.context");
        this.c = new PickMeStageView(r2, null, 0, 6, null);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, -2);
        PickMeStageView r3 = this.c;
        Intrinsics.e(r3);
        r3.setLayoutParams(r1);
        com.yy.weight.extensions.k.k(r3, 0, new StageViewManager$initStageView$1$1(this), 1, null);
        if (this.a.f() == true) goto L7;
        this.a.c(r3);
    L8:
        com.yy.hiyo.channel.plugins.pickme.ui.base.g r4 = this.d;
        if (r4 == null) goto L16;
        PickMeStageView r5 = this.c;
        if (r5 == null) goto L17;
        r5.setCallback(r4);
        return;
    L17:
        return;
    L16:
        return;
    L7:
        com.yy.base.logger.m.d("StageViewManager", "viewContainer.isInflated error!", new Object[0]);
        goto L8
    L13:
        if (r0 == null) goto L19;
        com.yy.weight.extensions.k.Y(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.f
    public void a(boolean r2) {
        PickMeStageView r0 = this.c;
        if (r0 == null) goto L6;
        r0.jc(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.f
    public void b(long r2) {
        i();
        PickMeStageView r0 = this.c;
        if (r0 == null) goto L6;
        r0.hc(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.f
    public void c(@NotNull com.yy.hiyo.channel.plugins.pickme.ui.base.g r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.f
    public int d() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.f
    public void e(int r4, boolean r5) {
        com.yy.base.logger.m.l("StageViewManager", "showStageView status: " + r4 + ",current status: " + this.b, new Object[0]);
        if (this.b != r4) goto L5;
        return;
    L5:
        this.b = r4;
        i();
        PickMeStageView r0 = this.c;
        if (r0 == null) goto L9;
        r0.gc(r4, r5);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.f
    public void f() {
        PickMeStageView r0 = this.c;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        this.b = 0;
    }
}
