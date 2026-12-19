package com.yy.hiyo.wallet.module.recharge.page;

import android.content.Context;
import android.view.View;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.module.recharge.page.tab.RechargeCrystalTab;
import com.yy.hiyo.wallet.module.recharge.page.tab.RechargeDiamondTab;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends b {

    @Nullable
    private final com.yy.hiyo.wallet.module.recharge.d i;

    @NotNull
    private final com.yy.hiyo.wallet.recharge.page.b j;

    @NotNull
    private final com.yy.hiyo.wallet.recharge.page.b k;
    private boolean l;

    public d(@NotNull Context r4, @Nullable com.yy.hiyo.wallet.module.recharge.d r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        this.i = r5;
        RechargeDiamondTab r0 = new RechargeDiamondTab(r4, r5, 4);
        this.j = r0;
        this.k = new RechargeCrystalTab(r4, r5, 4);
        this.l = true;
        YYTextView r6 = getMTitleTv();
        if (r6 != null) goto L5;
    L7:
        SlidingTabLayout r7 = getMTabStrip();
        if (r7 != null) goto L10;
    L12:
        View r8 = r0.getPage();
        Intrinsics.checkNotNullExpressionValue(r8, "mWalletPage.page");
        jc(r8);
        R9(new c(this), 1805);
        return;
    L10:
        if (r7.getVisibility() == 8) goto L12;
        r7.setVisibility(8);
        goto L12
    L5:
        if (r6.getVisibility() == 0) goto L7;
        r6.setVisibility(0);
        goto L7
    }

    public static /* synthetic */ void mc(d r0, ActivityAction r1) {
        pc(r0, r1);
    }

    private static final void pc(d r1, ActivityAction r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Fa(r2, 1805);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    public void B9(@Nullable com.yy.hiyo.wallet.module.recharge.bean.a r2, int r3) {
        this.j.B9(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    @Nullable
    public View getTopBar() {
        return getHeaderContainer();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b
    @Nullable
    protected com.yy.hiyo.wallet.recharge.page.b lc(int r1) {
        return this.j;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    public void oa(@Nullable GetGuideInfoRsp r2, int r3) {
        this.j.oa(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    public void onShown() {
        if (this.l == false) goto L5;
        this.l = false;
        return;
    L5:
        com.yy.hiyo.wallet.module.recharge.d r0 = this.i;
        if (r0 == null) goto L10;
        r0.Ab();
        return;
    }
}
