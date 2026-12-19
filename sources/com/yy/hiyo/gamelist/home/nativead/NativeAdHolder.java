package com.yy.hiyo.gamelist.home.nativead;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NativeAdHolder extends com.yy.hiyo.gamelist.home.adapter.item.b<NativeAdItemData> {

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.d f;
    private boolean g;

    public NativeAdHolder(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.gamelist.databinding.d r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.f = r3;
        this.g = true;
    }

    public /* synthetic */ NativeAdHolder(ViewGroup r3, com.yy.hiyo.gamelist.databinding.d r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L9;
        Context r7 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        LayoutInflater r0 = LayoutInflater.from(r7);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L7
        r4 = com.yy.hiyo.gamelist.databinding.d.c(r0, r3, false);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r8 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r4 = com.yy.hiyo.gamelist.databinding.d.c(r8, r3, false);
    L9:
        this(r3, r4);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.databinding.d I(NativeAdHolder r0) {
        return r0.f;
    }

    public static final /* synthetic */ void J(NativeAdHolder r0, NativeAdItemData r1) {
        r0.L(r1);
    }

    public static final /* synthetic */ void K(NativeAdHolder r0, NativeAdItemData r1) {
        r0.O(r1);
    }

    private final void L(NativeAdItemData r5) {
        m.w("HomeGameTab.NativeAdModule", "hideModule: " + r5, new Object[0]);
        AModuleData r0 = r5.moduleData;
        if ((r0 instanceof AdLinearModuleData) == false) goto L5;
        AdLinearModuleData r1 = (AdLinearModuleData) r0;
    L6:
        if (r1 == null) goto L9;
        r1.setHasAdData(false);
        r1.showModule = false;
        r1.itemList = r.m();
        r1.notifyItemDataChange();
    L9:
        if (g.f == false) goto L12;
        ToastUtils.n(g.b, "dev:加载Native广告模块失败 " + r5.getAdId());
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void N(float r4) {
        ViewGroup.LayoutParams r0 = this.f.b.getLayoutParams();
        int r1 = w0.i() - w0.d(20);
        r0.width = r1;
        r0.height = (int) (r1 * r4);
        this.f.b.setLayoutParams(r0);
    }

    private final void O(NativeAdItemData r4) {
        m.l("HomeGameTab.NativeAdModule", "showModule: " + r4, new Object[0]);
        AModuleData r5 = r4.moduleData;
        if ((r5 instanceof AdLinearModuleData) == false) goto L5;
        AdLinearModuleData r6 = (AdLinearModuleData) r5;
    L6:
        if (r6 == null) goto L9;
        r6.setHasAdData(true);
        r6.notifyItemDataChange();
        return;
    L9:
        return;
    L5:
        r6 = null;
        goto L6
    }

    private final void P(final NativeAdItemData r6) {
        NativeAdCache r0 = NativeAdCache.a;
        AModuleData r2 = r6.moduleData;
        if (r2 == null) goto L5;
        long r3 = r2.tabId;
    L6:
        r0.c(new b(r3, r6.getAdId()), new NativeAdHolder$updateAd$1(r6, this));
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        M((NativeAdItemData) r1);
    }

    protected void M(@NotNull NativeAdItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.A(r4);
        m.l("HomeGameTab.NativeAdModule", "onBindView: " + r4, new Object[0]);
        N(r4.getRatio());
        P(r4);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
        super.e();
        this.g = true;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.h();
        if (this.g == false) goto L9;
        this.g = false;
        NativeAdItemData r1 = w();
        if (r1 != null) goto L7;
        return;
    L7:
        m.l("HomeGameTab.NativeAdModule", "onItemShow: updateAd " + r1, new Object[0]);
        P(r1);
        return;
    }
}
