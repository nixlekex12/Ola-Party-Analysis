package com.yy.hiyo.wallet.module.recharge.page.tab;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.module.recharge.page.tab.widget.WalletBroadcastView;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RechargeCrystalTab extends BaseRechargeTab implements View.OnClickListener {

    @NotNull
    private final j A;

    @NotNull
    private final j B;

    @NotNull
    private final j x;

    @NotNull
    private final j y;

    @NotNull
    private final j z;

    public RechargeCrystalTab(@NotNull Context r2, @Nullable com.yy.hiyo.wallet.module.recharge.d r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, 1826);
        this.x = k.b(new RechargeCrystalTab$mTvCouponName$2(this));
        this.y = k.b(new RechargeCrystalTab$peroidBalance$2(this));
        this.z = k.b(new RechargeCrystalTab$actBallanceImg$2(this));
        this.A = k.b(new RechargeCrystalTab$headerContainer$2(this));
        this.B = k.b(new RechargeCrystalTab$mBroadcastView$2(this));
        getRecyclerView().setLayoutManager(new LinearLayoutManager(r2));
        getRechargeAdapter().w(r4);
        getMTvCouponName().setOnClickListener(this);
        getPeroidBalance().setOnClickListener(this);
        getActBallanceImg().setOnClickListener(this);
        getIconDiamond().setImageResource(R.drawable.icon_crystal);
        getDiamondTv().setText(x0.k(R.string.short_tips_tittle_crystal));
        YYTextView r5 = getMBill();
        if (r5 == null) goto L5;
        r5.setOnClickListener(new g(this));
    L5:
        getRecyclerView().setBackgroundResource(R.drawable.shape_recharge_recy_bg);
        RecyclerView r6 = getRecyclerView();
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        if (r7 == null) goto L10;
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
        int r9 = com.yy.appbase.f.a;
        r8.setMarginEnd(r9);
        r8.setMarginStart(r9);
        r6.setLayoutParams(r8);
        getBalanceTv().setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        getKvoBinder().d(((m) ServiceManagerProxy.getService(m.class)).Sf());
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* synthetic */ void Mc(RechargeCrystalTab r0, View r1) {
        Nc(r0, r1);
    }

    private static final void Nc(RechargeCrystalTab r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.wallet.module.recharge.d r2 = r0.getMUICallbacks();
        if (r2 == null) goto L6;
        r2.Ql(UriProvider.H());
        return;
    }

    private final void Oc(boolean r5) {
        YYImageView r0 = getBgView();
        Intrinsics.checkNotNullExpressionValue(r0, "bgView");
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L27;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (r5 == false) goto L7;
        String r3 = "66:29";
    L8:
        r2.B = r3;
        r0.setLayoutParams(r2);
        YYTextView r4 = getDiamondTv();
        Intrinsics.checkNotNullExpressionValue(r4, "diamondTv");
        ViewGroup.LayoutParams r6 = r4.getLayoutParams();
        if (r6 == null) goto L25;
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) r6;
        if (r5 == false) goto L13;
        float r8 = 0.1f;
    L14:
        r7.A = r8;
        r4.setLayoutParams(r7);
        YYImageView r9 = getIconDiamond();
        Intrinsics.checkNotNullExpressionValue(r9, "iconDiamond");
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        if (r10 == null) goto L23;
        ConstraintLayout.LayoutParams r11 = (ConstraintLayout.LayoutParams) r10;
        if (r5 == false) goto L19;
        float r12 = 0.4f;
    L20:
        r11.A = r12;
        r9.setLayoutParams(r11);
        return;
    L19:
        r12 = 0.75f;
        goto L20
    L23:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L13:
        r8 = 0.25f;
        goto L14
    L25:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L7:
        r3 = "33:10";
        goto L8
    L27:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    private final YYImageView getActBallanceImg() {
        return (YYImageView) this.z.getValue();
    }

    private final View getHeaderContainer() {
        Object r0 = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-headerContainer>(...)");
        return (View) r0;
    }

    private final WalletBroadcastView getMBroadcastView() {
        Object r0 = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mBroadcastView>(...)");
        return (WalletBroadcastView) r0;
    }

    private final TextView getMTvCouponName() {
        return (TextView) this.x.getValue();
    }

    private final TextView getPeroidBalance() {
        return (TextView) this.y.getValue();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.tab.BaseRechargeTab, com.yy.hiyo.wallet.recharge.page.b
    public void B9(@Nullable com.yy.hiyo.wallet.module.recharge.bean.a r1, int r2) {
        if (r1 == null) goto L4;
        boolean r3 = r1.d();
    L5:
        Oc(r3);
        getWalletTaskView().setData(r1);
        return;
    L4:
        r3 = false;
        goto L5
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void R5(@Nullable String r2, @Nullable Boolean r3, int r4) {
        TextView r5 = getMTvCouponName();
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L5;
        int r6 = 0;
    L6:
        r5.setVisibility(r6);
        getMTvCouponName().setText(r2);
        return;
    L5:
        r6 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.tab.BaseRechargeTab
    public int getLayoutId() {
        return R.layout.layout_recharge_tab_new;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.tab.BaseRechargeTab, com.yy.hiyo.wallet.recharge.page.b
    @Nullable
    public View getTopBar() {
        return getHeaderContainer();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.tab.BaseRechargeTab, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.tab.BaseRechargeTab, com.yy.hiyo.wallet.recharge.page.b
    public void oa(@Nullable GetGuideInfoRsp r3, int r4) {
        if (r3 == null) goto L5;
        getMBroadcastView().r3(r3.icon, r3.tips, r3.jump_url);
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r4) {
        if (r4 == null) goto L4;
        Integer r5 = Integer.valueOf(r4.getId());
    L6:
        if (r5 != null) goto L9;
    L13:
        boolean r1 = true;
        if (r5 == null) goto L20;
        if (r5.intValue() != R.id.icon_act_balance) goto L20;
    L26:
        if (r1 == false) goto L33;
        com.yy.hiyo.wallet.module.recharge.d r6 = getMUICallbacks();
        if (r6 == null) goto L34;
        r6.Tk();
        return;
    L34:
        return;
    L33:
        return;
    L20:
        if (r5 != null) goto L23;
    L25:
        r1 = false;
        goto L26
    L23:
        if (r5.intValue() != R.id.tv_act_balance_num) goto L25;
    L9:
        if (r5.intValue() != R.id.tv_coupon_name) goto L13;
        com.yy.hiyo.wallet.module.recharge.d r7 = getMUICallbacks();
        if (r7 == null) goto L31;
        r7.Gk();
        return;
    L31:
        return;
    L4:
        r5 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_crystal_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateDiamondBalance(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        long r0 = ((BalanceKvoInfo) r7).getCrystalAmount();
        YYTextView r8 = getBalanceTv();
        if (r0 >= 0) goto L5;
        String r1 = "--";
    L6:
        r8.setText(r1);
        return;
    L5:
        r1 = Kc(r0);
        goto L6
    }
}
