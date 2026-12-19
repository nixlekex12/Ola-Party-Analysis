package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.databinding.a0;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.y;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class m extends k {
    private a0 L;
    private com.yy.hiyo.wallet.activity.ui.b M;

    public m(@NotNull GiftPanelData r2, @NotNull ViewGroup r3, @NotNull y r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "giftLayer");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.k, com.yy.hiyo.wallet.prop.common.pannel.c
    public void H5(@Nullable List<ActivityAction> r3, @Nullable String r4) {
        super.H5(r3, r4);
        if (r.f(r3) == false) goto L13;
        a0 r5 = this.L;
        a0 r6 = null;
        if (r5 != null) goto L7;
        Intrinsics.x("binding");
        r5 = null;
    L7:
        r5.b.Nc(false);
        a0 r7 = this.L;
        if (r7 != null) goto L10;
        Intrinsics.x("binding");
    L11:
        r6.b.pd();
        return;
    L10:
        r6 = r7;
        goto L11
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.k
    public void Y() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        a0 r0 = a0.b(r2, this);     // Catch: Exception -> L5
    L7:
        this.L = r0;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r0 = a0.b(r3, this);
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.k
    protected void g0() {
        a0 r0 = this.L;
        com.yy.hiyo.wallet.activity.ui.b r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.b.Nc(false);
        a0 r1 = this.L;
        if (r1 != null) goto L8;
        Intrinsics.x("binding");
        r1 = null;
    L8:
        r1.b.cd(6000);
        a0 r3 = this.L;
        if (r3 != null) goto L11;
        Intrinsics.x("binding");
        r3 = null;
    L11:
        r3.b.Yc(0);
        this.M = new com.yy.hiyo.wallet.activity.ui.b(getData());
        a0 r4 = this.L;
        if (r4 != null) goto L14;
        Intrinsics.x("binding");
        r4 = null;
    L14:
        Banner r5 = r4.b;
        com.yy.hiyo.wallet.activity.ui.b r6 = this.M;
        if (r6 != null) goto L17;
        Intrinsics.x("giftActivityAdapter");
    L18:
        r5.Vc(r2);
        return;
    L17:
        r2 = r6;
        goto L18
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.k, com.yy.hiyo.wallet.prop.common.pannel.ui.a, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.k
    protected void h0(@Nullable List<? extends ActivityAction> r2) {
        if (r2 == null) goto L8;
        com.yy.hiyo.wallet.activity.ui.b r0 = this.M;
        if (r0 != null) goto L6;
        Intrinsics.x("giftActivityAdapter");
        r0 = null;
    L6:
        r0.l(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.k
    protected void r0() {
        super.r0();
        if (getMShowGifAboveView() == false) goto L35;
        a0 r3 = null;
        if (getMDescViewVisibility() != 0) goto L20;
        com.yy.hiyo.wallet.activity.ui.b r0 = this.M;
        if (r0 != null) goto L9;
        Intrinsics.x("giftActivityAdapter");
        r0 = null;
    L9:
        a0 r1 = this.L;
        if (r1 != null) goto L12;
        Intrinsics.x("binding");
        r1 = null;
    L12:
        r0.m(false, r1.b.getCurItem());
        a0 r2 = this.L;
        if (r2 != null) goto L15;
        Intrinsics.x("binding");
        r2 = null;
    L15:
        r2.b.Nc(false);
        a0 r4 = this.L;
        if (r4 != null) goto L18;
        Intrinsics.x("binding");
    L19:
        r3.b.pd();
        return;
    L18:
        r3 = r4;
        goto L19
    L20:
        com.yy.hiyo.wallet.activity.ui.b r5 = this.M;
        if (r5 != null) goto L23;
        Intrinsics.x("giftActivityAdapter");
        r5 = null;
    L23:
        a0 r6 = this.L;
        if (r6 != null) goto L26;
        Intrinsics.x("binding");
        r6 = null;
    L26:
        r5.m(true, r6.b.getCurItem());
        a0 r7 = this.L;
        if (r7 != null) goto L29;
        Intrinsics.x("binding");
        r7 = null;
    L29:
        r7.b.Nc(true);
        a0 r8 = this.L;
        if (r8 != null) goto L32;
        Intrinsics.x("binding");
    L33:
        r3.b.od();
        return;
    L32:
        r3 = r8;
        goto L33
    }
}
