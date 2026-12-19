package com.yy.hiyo.wallet.module.recharge.page;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import java.util.List;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;

/* JADX INFO: loaded from: classes9.dex */
public class RechargeWindow extends DefaultWindow {
    private final com.yy.hiyo.wallet.recharge.page.b a;

    public RechargeWindow(Context r8, com.yy.hiyo.wallet.module.recharge.d r9, com.yy.hiyo.wallet.base.pay.bean.e r10, int r11, String r12, boolean r13, String r14) {
        super(r8, r9, "recharge");
        setWindowType(113);
        if (r13 == false) goto L5;
        this.a = new d(r8, r9);
    L6:
        getBaseLayer().addView(this.a.getPage());
        return;
    L5:
        this.a = new h(r8, r9, r10, r11, r12, r14);
        goto L6
    }

    public void M7(String r2, int r3) {
        if (r2 == null) goto L5;
        this.a.M7(r2, r3);
        return;
    }

    public void U2(int r2) {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.U2(r2);
        return;
    }

    public boolean c9(int r2) {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.c9(r2);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.a.getTopBar();
    }

    public List<ProductItemInfo> getProductData() {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.j9(1805);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public void oa(GetGuideInfoRsp r2, int r3) {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.oa(r2, r3);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(18);
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.onShown();
        return;
    }

    public void setRechargeGuide(com.yy.hiyo.wallet.module.recharge.bean.a r3) {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.B9(r3, 1805);
        return;
    }

    public void uc(String r2, boolean r3, int r4) {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.R5(r2, Boolean.valueOf(r3), r4);
        return;
    }

    public void v6(List<ProductItemInfo> r2, int r3) {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.v6(r2, r3);
        return;
    }

    public void wc(int r2) {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.a2(r2);
        return;
    }
}
