package com.yy.hiyo.wallet.module.recharge.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b extends YYFrameLayout implements com.yy.hiyo.wallet.recharge.page.b {

    @NotNull
    private final String a;

    @Nullable
    private LinearLayout b;

    @Nullable
    private LinearLayout c;

    @Nullable
    private View d;

    @Nullable
    private YYTextView f;

    @Nullable
    private SlidingTabLayout g;

    @Nullable
    private com.yy.hiyo.wallet.module.recharge.d h;

    public b(@NotNull Context r2, @Nullable com.yy.hiyo.wallet.module.recharge.d r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = "WalletPage";
        this.h = r3;
        LayoutInflater.from(r2).inflate(R.layout.layout_wallet_page, this);
        this.b = (LinearLayout) findViewById(R.id.rootView);
        this.c = (LinearLayout) findViewById(R.id.headerContainer);
        this.d = findViewById(R.id.wallet_back);
        this.f = (YYTextView) findViewById(R.id.simple_title_left_text);
        this.g = (SlidingTabLayout) findViewById(R.id.wallet_tab);
        View r4 = this.d;
        Intrinsics.e(r4);
        r4.setOnClickListener(new a(this));
    }

    public static /* synthetic */ void gc(b r0, View r1) {
        hc(r0, r1);
    }

    private static final void hc(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.wallet.module.recharge.d r2 = r0.h;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void B9(com.yy.hiyo.wallet.module.recharge.bean.a r1, int r2) {
        com.yy.hiyo.wallet.recharge.page.a.e(this, r1, r2);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void Fa(@Nullable ActivityAction r2, int r3) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r3);
        if (r0 == null) goto L6;
        r0.Fa(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void M7(@Nullable String r2, int r3) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r3);
        if (r0 == null) goto L6;
        r0.M7(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void R5(@Nullable String r2, @Nullable Boolean r3, int r4) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r4);
        if (r0 == null) goto L6;
        r0.R5(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void R9(@Nullable com.yy.base.callback.a<ActivityAction> r2, int r3) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r3);
        if (r0 == null) goto L6;
        r0.R9(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void U2(int r2) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r2);
        if (r0 == null) goto L6;
        r0.U2(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void a2(int r2) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r2);
        if (r0 == null) goto L6;
        r0.a2(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public boolean c9(int r1) {
        return false;
    }

    @Nullable
    protected final LinearLayout getHeaderContainer() {
        return this.c;
    }

    @Nullable
    protected final com.yy.hiyo.wallet.module.recharge.d getMRechargeCallBacks() {
        return this.h;
    }

    @Nullable
    protected final SlidingTabLayout getMTabStrip() {
        return this.g;
    }

    @Nullable
    protected final YYTextView getMTitleTv() {
        return this.f;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    @Nullable
    public View getPage() {
        return this;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    @javax.annotation.Nullable
    public abstract /* synthetic */ View getTopBar();

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    @NotNull
    public List<ProductItemInfo> j9(int r2) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r2);
        Intrinsics.e(r0);
        List<ProductItemInfo> r3 = r0.j9(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "getRechargeView(currency…ProductData(currencyType)");
        return r3;
    }

    protected final void jc(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        LinearLayout r0 = this.b;
        if (r0 == null) goto L6;
        r0.addView(r2);
        return;
    }

    @Nullable
    protected abstract com.yy.hiyo.wallet.recharge.page.b lc(int r1);

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void oa(GetGuideInfoRsp r1, int r2) {
        com.yy.hiyo.wallet.recharge.page.a.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void onDestroy() {
        com.yy.hiyo.wallet.recharge.page.a.b(this);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void onShown() {
        com.yy.hiyo.wallet.recharge.page.a.c(this);
    }

    protected final void setHeaderContainer(@Nullable LinearLayout r1) {
        this.c = r1;
    }

    protected final void setMRechargeCallBacks(@Nullable com.yy.hiyo.wallet.module.recharge.d r1) {
        this.h = r1;
    }

    protected final void setMTabStrip(@Nullable SlidingTabLayout r1) {
        this.g = r1;
    }

    protected final void setMTitleTv(@Nullable YYTextView r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void v6(@Nullable List<ProductItemInfo> r2, int r3) {
        com.yy.hiyo.wallet.recharge.page.b r0 = lc(r3);
        if (r0 == null) goto L6;
        r0.v6(r2, r3);
        return;
    }
}
