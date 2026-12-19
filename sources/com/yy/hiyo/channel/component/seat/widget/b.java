package com.yy.hiyo.channel.component.seat.widget;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.yy.hiyo.channel.cbase.tools.c {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final YYPlaceHolderView b;
    private int c;

    @Nullable
    private com.yy.hiyo.channel.cbase.tools.c d;

    @Nullable
    private String f;
    private boolean g;

    @Nullable
    private com.yy.hiyo.channel.base.callback.b h;
    private boolean i;

    public b(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placeView");
        this.a = r2;
        this.b = r3;
        this.c = 1;
    }

    public static /* synthetic */ void a(b r0, l0 r1) {
        b(r0, r1);
    }

    private static final void b(b r2, l0 r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        if (r2.a.isDestroy() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.tools.c r0 = r2.d;
        if (r0 == null) goto L10;
        if (r0 == null) goto L28;
        r0.c(r3);
        return;
    L28:
        return;
    L10:
        if (r2.d(r3) == false) goto L30;
        com.yy.hiyo.channel.cbase.tools.c r1 = ((IRevenueToolsModulePresenter) r2.a.getPresenter(IRevenueToolsModulePresenter.class)).Ff(r2.b);
        r2.d = r1;
        if (r2.i == false) goto L15;
        if (r1 == null) goto L15;
        r1.C0();
    L15:
        com.yy.hiyo.channel.cbase.tools.c r4 = r2.d;
        if (r4 == null) goto L18;
        r4.setHatOpen(r2.g);
    L18:
        com.yy.hiyo.channel.cbase.tools.c r5 = r2.d;
        if (r5 == null) goto L21;
        r5.setOnSeatItemListener(r2.h);
    L21:
        com.yy.hiyo.channel.cbase.tools.c r6 = r2.d;
        if (r6 == null) goto L24;
        r6.c(r3);
    L24:
        com.yy.hiyo.channel.cbase.tools.c r7 = r2.d;
        if (r7 == null) goto L31;
        r7.setRoomId(r2.f);
        return;
    L31:
        return;
    }

    private final boolean d(l0 r8) {
        if ((r8 instanceof SeatItem) == false) goto L22;
        SeatItem r9 = (SeatItem) r8;
        if (r9.mCalculatorData.b() != 8) goto L7;
    L14:
        int r2 = 1;
    L15:
        this.c = r2;
        if (r2 == 1) goto L19;
        if (r2 == 0) goto L19;
        return false;
    L19:
        if (r9.mCalculatorData.b() == 1) goto L24;
        return true;
    L24:
        return false;
    L7:
        if (r9.mCalculatorData.b() == 4) goto L14;
        if (r9.mCalculatorData.h() == false) goto L14;
        if (this.g == true) goto L14;
        r2 = 0;
        goto L15
    L22:
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    @Nullable
    public String A(int r3) {
        return ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).qf(r3);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void C0() {
        com.yy.hiyo.channel.cbase.tools.c r0 = this.d;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.C0();
        return;
    L8:
        return;
    L6:
        this.i = true;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void c(@NotNull final l0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        u.W(new a(this, r2));
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void destroy() {
        com.yy.hiyo.channel.cbase.tools.c r0 = this.d;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.d = null;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void setHatOpen(boolean r2) {
        com.yy.hiyo.channel.cbase.tools.c r0 = this.d;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.setHatOpen(r2);
        return;
    L8:
        return;
    L6:
        this.g = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void setOnSeatItemListener(@Nullable com.yy.hiyo.channel.base.callback.b r2) {
        com.yy.hiyo.channel.cbase.tools.c r0 = this.d;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.setOnSeatItemListener(r2);
        return;
    L8:
        return;
    L6:
        this.h = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void setRoomId(@Nullable String r2) {
        com.yy.hiyo.channel.cbase.tools.c r0 = this.d;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.setRoomId(r2);
        return;
    L8:
        return;
    L6:
        this.f = r2;
    }
}
