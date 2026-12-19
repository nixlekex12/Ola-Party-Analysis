package com.yy.hiyo.wallet.recharge.page.tab;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.recharge.ThirdWebViewTab;
import com.yy.webservice.webwindow.webview.WebViewController;
import java.util.List;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;

/* JADX INFO: loaded from: classes9.dex */
public class c extends ThirdWebViewTab implements com.yy.hiyo.wallet.recharge.page.b {
    private String h;
    private boolean i;

    public c(Context r1, String r2) {
        super(r1);
        this.h = r2;
    }

    private void createView(Context r2) {
        if (this.i == false) goto L5;
        return;
    L5:
        this.i = true;
        lc("", this.h);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void B9(com.yy.hiyo.wallet.module.recharge.bean.a r1, int r2) {
        com.yy.hiyo.wallet.recharge.page.a.e(this, r1, r2);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void Fa(ActivityAction r1, int r2) {
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void M7(String r1, int r2) {
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void R5(String r1, Boolean r2, int r3) {
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void R9(@Nullable com.yy.base.callback.a<ActivityAction> r1, int r2) {
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void U2(int r1) {
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void a2(int r1) {
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public boolean c9(int r1) {
        WebView r2 = this.c;
        if (r2 == null) goto L7;
        r2.goBack();
        return false;
    L7:
        return false;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public View getPage() {
        return this;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    @javax.annotation.Nullable
    public View getTopBar() {
        return null;
    }

    @Override // com.yy.hiyo.wallet.recharge.ThirdWebViewTab, com.yy.appbase.ui.webview.WebViewPage, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public List<ProductItemInfo> j9(int r1) {
        return null;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void oa(GetGuideInfoRsp r1, int r2) {
        com.yy.hiyo.wallet.recharge.page.a.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void onDestroy() {
        destroy();
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void onShown() {
        com.yy.hiyo.wallet.recharge.page.a.c(this);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void v6(List<ProductItemInfo> r1, int r2) {
    }

    public boolean wc() {
        WebView r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (WebViewController.canGoBack(r0) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void xc() {
        createView(getContext());
    }
}
