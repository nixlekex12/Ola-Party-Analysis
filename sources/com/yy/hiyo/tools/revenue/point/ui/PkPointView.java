package com.yy.hiyo.tools.revenue.point.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.tools.revenue.point.PKNone;
import com.yy.hiyo.tools.revenue.point.PkDefend;
import com.yy.hiyo.tools.revenue.point.PkDefendEnd;
import com.yy.hiyo.tools.revenue.point.PkDefendFinish;
import com.yy.hiyo.tools.revenue.point.PkLuckBag;
import com.yy.hiyo.tools.revenue.point.PkLuckBagDefend;
import com.yy.hiyo.tools.revenue.point.PkLuckBagSpoil;
import com.yy.hiyo.tools.revenue.point.PkLuckBagSurpass;
import com.yy.hiyo.tools.revenue.point.PkOvertake;
import com.yy.hiyo.tools.revenue.point.PkOvertakeEnd;
import com.yy.hiyo.tools.revenue.point.PkOvertakeFinish;
import com.yy.hiyo.tools.revenue.point.PkPointContext;
import com.yy.hiyo.tools.revenue.point.PkPointSpoilViewModel;
import com.yy.hiyo.tools.revenue.point.PkPointStatus;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkPointView extends YYFrameLayout implements com.yy.hiyo.mvp.base.g, androidx.lifecycle.m {
    private com.yy.hiyo.tools.revenue.point.f a;

    @NotNull
    private final kotlin.j b;

    @JvmOverloads
    public PkPointView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkPointView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.b = kotlin.k.b(new PkPointView$owner$2(this));
    }

    public /* synthetic */ PkPointView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(PkPointView r0, com.yy.hiyo.tools.revenue.point.f r1, PkPointStatus r2) {
        mc(r0, r1, r2);
    }

    private final com.yy.hiyo.mvp.base.i getOwner() {
        return (com.yy.hiyo.mvp.base.i) this.b.getValue();
    }

    public static /* synthetic */ void hc(PkPointView r0, Pair r1) {
        pc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.point.f jc(PkPointView r0) {
        return r0.a;
    }

    private final void lc(View r2) {
        addView(r2, -1, -1);
    }

    private static final void mc(PkPointView r3, com.yy.hiyo.tools.revenue.point.f r4, PkPointStatus r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$this_with");
        com.yy.base.logger.m.l("PkPoint.View", "status " + r5, new Object[0]);
        if (Intrinsics.c(r5, PKNone.INSTANCE) == false) goto L6;
        r3.getOwner().E0(Lifecycle.Event.ON_DESTROY);
        return;
    L6:
        if (Intrinsics.c(r5, PkOvertake.INSTANCE) == false) goto L9;
    L7:
        r3.xc();
        return;
    L9:
        if (Intrinsics.c(r5, PkOvertakeFinish.INSTANCE) == false) goto L12;
    L10:
        r4.o5();
        return;
    L12:
        if (Intrinsics.c(r5, PkOvertakeEnd.INSTANCE) == true) goto L10;
        if (Intrinsics.c(r5, PkDefend.INSTANCE) == true) goto L7;
        if (Intrinsics.c(r5, PkDefendFinish.INSTANCE) == true) goto L10;
        if (Intrinsics.c(r5, PkDefendEnd.INSTANCE) == true) goto L10;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        com.yy.base.logger.m.l("PkPoint.View", "onDestroy", new Object[0]);
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private static final void pc(PkPointView r2, Pair r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        PkLuckBag r0 = (PkLuckBag) r3.getFirst();
        if ((r0 instanceof PkLuckBagSurpass) == false) goto L6;
        Object r1 = r3.getFirst();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkLuckBagSurpass");
        r2.wc((PkLuckBagSurpass) r1, (com.yy.hiyo.tools.revenue.point.c) r3.getSecond());
        return;
    L6:
        if ((r0 instanceof PkLuckBagDefend) == false) goto L9;
        Object r4 = r3.getFirst();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkLuckBagDefend");
        r2.qc((PkLuckBagDefend) r4, (com.yy.hiyo.tools.revenue.point.c) r3.getSecond());
        return;
    L9:
        if ((r0 instanceof PkLuckBagSpoil) == false) goto L14;
        Object r5 = r3.getFirst();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkLuckBagSpoil");
        r2.uc((PkLuckBagSpoil) r5, (com.yy.hiyo.tools.revenue.point.c) r3.getSecond());
        return;
    }

    public void Ac(@NotNull PkLuckBagSpoil r8, @NotNull com.yy.hiyo.tools.revenue.point.c r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r9, "collector");
        com.yy.base.logger.m.l("PkPoint.View", "startSpoilVipAnim " + r8, new Object[0]);
        com.yy.hiyo.tools.revenue.point.f r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("viewModel");
        r0 = null;
    L5:
        PkPointSpoilViewModel r1 = (PkPointSpoilViewModel) r0.getViewModel(PkPointSpoilViewModel.class);
        r1.Ye(r8);
        r1.Xe(r9);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        PkPointSpoilView r10 = new PkPointSpoilView(r2, null, 0, 6, null);
        lc(r10);
        Intrinsics.checkNotNullExpressionValue(r1, "spoilViewModel");
        r10.setViewModel(r1);
        r10.Mc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void qc(@NotNull PkLuckBagDefend r10, @NotNull com.yy.hiyo.tools.revenue.point.c r11) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r11, "collector");
        com.yy.base.logger.m.l("PkPoint.View", "startLuckBagDefend " + r10, new Object[0]);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        PkPointLuckBagView r0 = new PkPointLuckBagView(r4, null, 0, 6, null);
        com.yy.hiyo.tools.revenue.point.f r1 = this.a;
        com.yy.hiyo.tools.revenue.point.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("viewModel");
        r1 = null;
    L5:
        r0.setGiftIcon(r1.getGiftIcon());
        r0.setVipUser(r10.getVip());
        lc(r0);
        com.yy.hiyo.tools.revenue.point.f r3 = this.a;
        if (r3 != null) goto L8;
        Intrinsics.x("viewModel");
        r3 = null;
    L8:
        r0.uc(r3, r10.getDuration(), r11);
        com.yy.hiyo.tools.revenue.point.f r12 = this.a;
        if (r12 != null) goto L11;
        Intrinsics.x("viewModel");
    L12:
        com.yy.hiyo.mvp.base.h r13 = r2.getMvpContext();
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkPointContext");
        com.yy.hiyo.tools.revenue.point.a r14 = ((PkPointContext) r13).h();
        ReportTrack.a.r("2", r14.c(), r14.b(), r14.a());
        return;
    L11:
        r2 = r12;
        goto L12
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        setViewModel((com.yy.hiyo.tools.revenue.point.f) r1);
    }

    public void setViewModel(@NotNull final com.yy.hiyo.tools.revenue.point.f r4) {
        Intrinsics.checkNotNullParameter(r4, "viewModel");
        this.a = r4;
        getOwner().getLifecycle().a(this);
        r4.getStatus().j(getOwner(), new r(this, r4));
        r4.X0().j(getOwner(), new s(this));
    }

    public void uc(@NotNull PkLuckBagSpoil r4, @NotNull com.yy.hiyo.tools.revenue.point.c r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "collector");
        com.yy.base.logger.m.l("PkPoint.View", "startLuckBagSpoil " + r4, new Object[0]);
        Ac(r4, r5);
    }

    public void wc(@NotNull PkLuckBagSurpass r10, @NotNull com.yy.hiyo.tools.revenue.point.c r11) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r11, "collector");
        com.yy.base.logger.m.l("PkPoint.View", "startLuckBagSurpass " + r10, new Object[0]);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        PkPointLuckBagView r0 = new PkPointLuckBagView(r4, null, 0, 6, null);
        com.yy.hiyo.tools.revenue.point.f r1 = this.a;
        com.yy.hiyo.tools.revenue.point.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("viewModel");
        r1 = null;
    L5:
        r0.setGiftIcon(r1.getGiftIcon());
        r0.setVipUser(r10.getVip());
        lc(r0);
        com.yy.hiyo.tools.revenue.point.f r3 = this.a;
        if (r3 != null) goto L8;
        Intrinsics.x("viewModel");
        r3 = null;
    L8:
        r0.uc(r3, r10.getDuration(), r11);
        com.yy.hiyo.tools.revenue.point.f r12 = this.a;
        if (r12 != null) goto L11;
        Intrinsics.x("viewModel");
    L12:
        com.yy.hiyo.mvp.base.h r13 = r2.getMvpContext();
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkPointContext");
        com.yy.hiyo.tools.revenue.point.a r14 = ((PkPointContext) r13).h();
        ReportTrack.a.r("1", r14.c(), r14.b(), r14.a());
        return;
    L11:
        r2 = r12;
        goto L12
    }

    public void xc() {
        com.yy.base.logger.m.l("PkPoint.View", "startPkBarAnim", new Object[0]);
        com.yy.hiyo.tools.revenue.point.f r0 = this.a;
        com.yy.hiyo.tools.revenue.point.f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("viewModel");
        r0 = null;
    L5:
        com.yy.hiyo.tools.revenue.point.f r3 = this.a;
        if (r3 != null) goto L8;
        Intrinsics.x("viewModel");
    L9:
        String r2 = r1.a8().f();
        if (r2 != null) goto L12;
        r2 = "";
    L12:
        r0.Bc(r2);
        return;
    L8:
        r1 = r3;
        goto L9
    }
}
