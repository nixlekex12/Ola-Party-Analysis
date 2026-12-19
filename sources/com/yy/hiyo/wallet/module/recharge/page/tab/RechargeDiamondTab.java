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
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.PeriodBalanceInfo;
import com.yy.hiyo.wallet.base.pay.bean.SuperBeanInfo;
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
public final class RechargeDiamondTab extends BaseRechargeTab implements View.OnClickListener {

    @NotNull
    private final j A;

    @NotNull
    private final j B;

    @NotNull
    private final j C;

    @NotNull
    private final j x;

    @NotNull
    private final j y;

    @NotNull
    private final j z;

    public RechargeDiamondTab(@NotNull Context r2, @Nullable com.yy.hiyo.wallet.module.recharge.d r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, 1805);
        this.x = k.b(new RechargeDiamondTab$mTvCouponName$2(this));
        this.y = k.b(new RechargeDiamondTab$peroidBalance$2(this));
        this.z = k.b(new RechargeDiamondTab$actBallanceImg$2(this));
        this.A = k.b(new RechargeDiamondTab$headerContainer$2(this));
        this.B = k.b(new RechargeDiamondTab$topBg$2(this));
        this.C = k.b(new RechargeDiamondTab$mBroadcastView$2(this));
        getRecyclerView().setLayoutManager(new LinearLayoutManager(r2));
        getRechargeAdapter().w(r4);
        getMTvCouponName().setOnClickListener(this);
        getPeroidBalance().setOnClickListener(this);
        getActBallanceImg().setOnClickListener(this);
        YYTextView r5 = getMBill();
        if (r5 == null) goto L5;
        r5.setOnClickListener(new h(this));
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

    public static /* synthetic */ void Mc(RechargeDiamondTab r0, View r1) {
        Nc(r0, r1);
    }

    private static final void Nc(RechargeDiamondTab r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.wallet.module.recharge.d r2 = r0.getMUICallbacks();
        if (r2 == null) goto L6;
        r2.Ql(UriProvider.N0());
        return;
    }

    private final void Sc(boolean r5) {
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
        Object r0 = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mBroadcastView>(...)");
        return (WalletBroadcastView) r0;
    }

    private final TextView getMTvCouponName() {
        return (TextView) this.x.getValue();
    }

    private final TextView getPeroidBalance() {
        return (TextView) this.y.getValue();
    }

    private final View getTopBg() {
        Object r0 = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-topBg>(...)");
        return (View) r0;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.tab.BaseRechargeTab, com.yy.hiyo.wallet.recharge.page.b
    public void B9(@Nullable com.yy.hiyo.wallet.module.recharge.bean.a r1, int r2) {
        if (r1 == null) goto L4;
        boolean r3 = r1.d();
    L5:
        Sc(r3);
        getWalletTaskView().setData(r1);
        return;
    L4:
        r3 = false;
        goto L5
    }

    public void Oc(@Nullable String r1, boolean r2, int r3) {
        TextView r4 = getMTvCouponName();
        if (r2 == false) goto L5;
        int r5 = 0;
    L6:
        r4.setVisibility(r5);
        getMTvCouponName().setText(r1);
        return;
    L5:
        r5 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* bridge */ /* synthetic */ void R5(String r1, Boolean r2, int r3) {
        Oc(r1, r2.booleanValue(), r3);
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

    @KvoMethodAnnotation(name = "kvo_super_bean_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void superBeansUpdate(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        SuperBeanInfo r5 = (SuperBeanInfo) r4.o();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isShowSuperBean() == false) goto L11;
        View r6 = getTopBg();
        ViewGroup.LayoutParams r2 = r6.getLayoutParams();
        if (r2 == null) goto L10;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        r3.h = -1;
        ((ViewGroup.MarginLayoutParams) r3).topMargin = w0.d(0);
        r3.i = R.id.beansView;
    L14:
        r6.setLayoutParams(r3);
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L11:
        r6 = getTopBg();
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        if (r7 == null) goto L16;
        r3 = (ConstraintLayout.LayoutParams) r7;
        r3.h = R.id.goldBean;
        ((ViewGroup.MarginLayoutParams) r3).topMargin = w0.d(40);
        r3.i = -1;
        goto L14
    L16:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @KvoMethodAnnotation(name = "kvo_diamond_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateDiamondBalance(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        long r0 = ((BalanceKvoInfo) r7).getDiamondAmount();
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

    @KvoMethodAnnotation(name = "kvo_period_diamond_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updatePeriodBalance(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        com.yy.base.event.kvo.e r8 = r7.t();
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        PeriodBalanceInfo r9 = ((BalanceKvoInfo) r8).getDiamondPeriodInfo();
        boolean r0 = false;
        if (r9 != null) goto L5;
    L12:
        if (r0 == true) goto L15;
        getActBallanceImg().setVisibility(8);
        getPeroidBalance().setVisibility(8);
        return;
    L15:
        return;
    L5:
        if (((int) ((r9.endTime - System.currentTimeMillis()) / ((long) 86400000))) <= 0) goto L12;
        if (r9.amount <= 0) goto L12;
        if (getPeroidBalance() == null) goto L11;
        getActBallanceImg().setVisibility(0);
        getPeroidBalance().setVisibility(0);
        String r10 = Kc(r9.amount);
        getPeroidBalance().setText('+' + r10);
    L11:
        r0 = true;
        goto L12
    }
}
