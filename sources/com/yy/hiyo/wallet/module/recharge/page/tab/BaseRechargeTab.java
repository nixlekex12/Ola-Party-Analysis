package com.yy.hiyo.wallet.module.recharge.page.tab;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.y9;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.activity.ui.ActivityIconView;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.module.recharge.page.tab.widget.WalletTaskView;
import com.yy.weight.span.ChainSpan;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class BaseRechargeTab extends YYFrameLayout implements com.yy.hiyo.wallet.recharge.page.b, com.yy.hiyo.wallet.recharge.page.tab.a {

    @NotNull
    public static final a w = null;
    private final int a;

    @NotNull
    private final Context b;

    @Nullable
    private final com.yy.hiyo.wallet.module.recharge.d c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    @NotNull
    private final j n;

    @NotNull
    private final j o;

    @NotNull
    private final j p;

    @NotNull
    private final j q;
    private int r;
    private boolean s;

    @NotNull
    private final j t;

    @NotNull
    private final com.yy.base.event.kvo.helper.a u;

    @NotNull
    private final Runnable v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        w = new a(null);
    }

    public BaseRechargeTab(@NotNull Context r2, @Nullable final com.yy.hiyo.wallet.module.recharge.d r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = r4;
        this.b = r2;
        this.c = r3;
        this.d = k.b(new BaseRechargeTab$mStatusLayout$2(this));
        this.f = k.b(new BaseRechargeTab$recyclerView$2(this));
        this.g = k.b(new BaseRechargeTab$rechargeAdapter$2(r3, this));
        this.h = k.b(new BaseRechargeTab$mActivityIconView$2(this));
        this.i = k.b(new BaseRechargeTab$privacy$2(this));
        this.j = k.b(new BaseRechargeTab$balanceTv$2(this));
        this.k = k.b(new BaseRechargeTab$llProblem$2(this));
        this.l = k.b(new BaseRechargeTab$tvMoneyTips$2(this));
        this.m = k.b(new BaseRechargeTab$mBill$2(this));
        this.n = k.b(new BaseRechargeTab$walletTaskView$2(this));
        this.o = k.b(new BaseRechargeTab$bgView$2(this));
        this.p = k.b(new BaseRechargeTab$diamondTv$2(this));
        this.q = k.b(new BaseRechargeTab$iconDiamond$2(this));
        this.t = k.b(BaseRechargeTab$bannerMargin$2.INSTANCE);
        this.u = new com.yy.base.event.kvo.helper.a(this);
        this.v = new com.yy.hiyo.wallet.module.recharge.page.tab.a(this);
        this.r = w0.j(r2);
        LayoutInflater.from(r2).inflate(getLayoutId(), this);
        initView();
    }

    private static final void Ac(ActivityIconView r2, ActivityAction r3) {
        com.yy.hiyo.wallet.pay.stats.a.E(r3.id, r3.linkUrl);
    }

    private static final void Bc(BaseRechargeTab r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.wallet.module.recharge.d r2 = r0.c;
        if (r2 == null) goto L6;
        r2.x3();
        return;
    }

    private static final void Cc(BaseRechargeTab r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L5:
        com.yy.hiyo.wallet.module.recharge.d r3 = r1.c;
        if (r3 == null) goto L8;
        r3.HA(r1.a);
    L8:
        r1.showLoading();
    }

    private static final void Ec(BaseRechargeTab r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.wallet.module.recharge.d r2 = r0.c;
        if (r2 == null) goto L6;
        r2.HA(r0.a);
        return;
    }

    private static final void Fc(BaseRechargeTab r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.Jc();
        ToastUtils.q(r2.b, x0.k(R.string.tips_refresh_again), 0);
    }

    private final void Ic() {
        View r0 = getTvMoneyTips();
        if (uc() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        return;
    L5:
        r1 = 8;
        goto L6
    }

    private final void Jc() {
        com.yy.hiyo.wallet.module.recharge.d r0 = this.c;
        if (r0 == null) goto L5;
        r0.Z0();
    L5:
        getMStatusLayout().showError(0, x0.k(R.string.tips_error_status_touch));
    }

    public static /* synthetic */ void gc(ActivityIconView r0, ActivityAction r1) {
        Ac(r0, r1);
    }

    private final int getBannerMargin() {
        return ((Number) this.t.getValue()).intValue();
    }

    private final View getLlProblem() {
        return (View) this.k.getValue();
    }

    private final ActivityIconView getMActivityIconView() {
        return (ActivityIconView) this.h.getValue();
    }

    private final CommonStatusLayout getMStatusLayout() {
        return (CommonStatusLayout) this.d.getValue();
    }

    private final YYTextView getPrivacy() {
        return (YYTextView) this.i.getValue();
    }

    private final View getTvMoneyTips() {
        return (View) this.l.getValue();
    }

    public static /* synthetic */ void hc(com.yy.base.callback.a r0, ActivityActionList r1) {
        wc(r0, r1);
    }

    private final void initView() {
        getMActivityIconView().setOnActionClickListener(new b());
        xc();
        getLlProblem().setOnClickListener(new c(this));
        getMBill().setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
        getMStatusLayout().setRequestCallback(new d(this));
        getMStatusLayout().setOnStatusClickListener(new e(this));
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        getMStatusLayout().showNetworkError();
        com.yy.hiyo.wallet.module.recharge.d r0 = this.c;
        if (r0 == null) goto L11;
        r0.D1();
    L11:
        getRecyclerView().setAdapter(getRechargeAdapter());
        Ic();
        return;
    L7:
        com.yy.hiyo.wallet.module.recharge.d r1 = this.c;
        if (r1 == null) goto L10;
        r1.HA(this.a);
    L10:
        showLoading();
        goto L11
    }

    public static /* synthetic */ void jc(BaseRechargeTab r0) {
        Fc(r0);
    }

    public static /* synthetic */ void lc(BaseRechargeTab r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void mc(BaseRechargeTab r0, int r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void pc(BaseRechargeTab r0, View r1) {
        Bc(r0, r1);
    }

    public static final /* synthetic */ YYTextView qc(BaseRechargeTab r0) {
        return r0.getPrivacy();
    }

    private final void setBannerSize(Float r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.floatValue() <= 0.0f) goto L9;
        float r0 = (this.r - getBannerMargin()) / r3.floatValue();
        ActivityIconView r4 = getMActivityIconView();
        r4.getLayoutParams().height = (int) r0;
        r4.requestLayout();
        return;
    }

    private final boolean uc() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RECHARGE_TIPS_SWITCH);
        if ((r0 instanceof y9) == false) goto L6;
        String r1 = com.yy.appbase.account.b.v();
        Intrinsics.checkNotNullExpressionValue(r1, "realCountry()");
        return ((y9) r0).a(r1);
    L6:
        return false;
    }

    private static final void wc(com.yy.base.callback.a r1, ActivityActionList r2) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L5;
        List<ActivityAction> r3 = r2.list;
    L6:
        if (r3 != null) goto L8;
        r3 = r.m();
    L8:
        r1.onResponse(r.k0(r3, 0));
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void xc() {
        getPrivacy().setMovementMethod(LinkMovementMethod.getInstance());
        ChainSpan.b.c(ChainSpan.h, null, 1, null).e().append(x0.k(R.string.short_tips_terms_of_service)).u(true, x0.b(R.color.color_2bb1ff), new BaseRechargeTab$initPrivacyView$1(this)).g().append(" & ").e().append(x0.k(R.string.short_tips_privacy_policy)).u(true, x0.b(R.color.color_2bb1ff), new BaseRechargeTab$initPrivacyView$2(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().append(x0.k(R.string.short_tips_platform_rule)).u(true, x0.b(R.color.color_2bb1ff), new BaseRechargeTab$initPrivacyView$3(this)).g().a(new BaseRechargeTab$initPrivacyView$4(this)).build();
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void B9(com.yy.hiyo.wallet.module.recharge.bean.a r1, int r2) {
        com.yy.hiyo.wallet.recharge.page.a.e(this, r1, r2);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.tab.a
    public void D7(boolean r4, int r5) {
        m.l("BaseRechargeTab", "onSelectChanged isSelected %b, position %d", new Object[]{Boolean.valueOf(this.s), Integer.valueOf(r5)});
        this.s = r4;
        if (r4 == true) goto L5;
        return;
    L5:
        if (getMActivityIconView().getVisibility() == 0) goto L7;
        return;
    L7:
        if (getMActivityIconView().getData() == null) goto L12;
        com.yy.hiyo.wallet.pay.stats.a.F(getMActivityIconView().getData().id, getMActivityIconView().getData().linkUrl);
        return;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void Fa(@Nullable ActivityAction r5, int r6) {
        m.l("BaseRechargeTab", "updateActivityAction %s", new Object[]{r5});
        ActivityAction r7 = getMActivityIconView().getData();
        getMActivityIconView().setData(r5);
        if (this.s == false) goto L9;
        if (r5 == null) goto L9;
        if (r7 != null) goto L7;
    L8:
        com.yy.hiyo.wallet.pay.stats.a.F(r5.id, r5.linkUrl);
        goto L9
    L7:
        if (r7.id != r5.id) goto L8;
    L9:
        ActivityIconView r8 = getMActivityIconView();
        Intrinsics.checkNotNullExpressionValue(r8, "mActivityIconView");
        ViewGroup.LayoutParams r0 = r8.getLayoutParams();
        if (r0 == null) goto L25;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        Float r2 = null;
        if (r5 == null) goto L14;
        ActivityAction.PictureType r3 = r5.pictureType;
    L16:
        if (r3 != ActivityAction.PictureType.H5) goto L18;
        float r4 = 1.0f;
    L19:
        r1.O = r4;
        r8.setLayoutParams(r1);
        if (r5 == null) goto L22;
        r2 = Float.valueOf(r5.windowScale);
    L22:
        setBannerSize(r2);
        return;
    L18:
        r4 = 0.917f;
        goto L19
    L14:
        r3 = null;
        goto L16
    L25:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @NotNull
    public final String Kc(long r2) {
        return s0.a.c(r2);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void M7(@Nullable String r1, int r2) {
        getRechargeAdapter().x(r1);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void R9(@Nullable final com.yy.base.callback.a<ActivityAction> r2, int r3) {
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).Dr(new f(r2));
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void U2(int r1) {
        if (getRechargeAdapter().getItemCount() > 0) goto L5;
        Jc();
    L6:
        u.Z(this.v);
        return;
    L5:
        getMStatusLayout().hideAllStatus();
        goto L6
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void a2(int r1) {
        getRechargeAdapter().notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ boolean c9(int r1) {
        return com.yy.hiyo.wallet.recharge.page.a.a(this, r1);
    }

    protected final YYTextView getBalanceTv() {
        return (YYTextView) this.j.getValue();
    }

    protected final YYImageView getBgView() {
        return (YYImageView) this.o.getValue();
    }

    public final int getCurrencyType() {
        return this.a;
    }

    protected final YYTextView getDiamondTv() {
        return (YYTextView) this.p.getValue();
    }

    protected final YYImageView getIconDiamond() {
        return (YYImageView) this.q.getValue();
    }

    @NotNull
    protected final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return this.u;
    }

    public abstract int getLayoutId();

    protected final YYTextView getMBill() {
        return (YYTextView) this.m.getValue();
    }

    @NotNull
    protected final Context getMContext() {
        return this.b;
    }

    @Nullable
    protected final com.yy.hiyo.wallet.module.recharge.d getMUICallbacks() {
        return this.c;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    @NotNull
    public View getPage() {
        return this;
    }

    @NotNull
    protected final com.yy.hiyo.wallet.module.recharge.page.f getRechargeAdapter() {
        return (com.yy.hiyo.wallet.module.recharge.page.f) this.g.getValue();
    }

    @NotNull
    protected final RecyclerView getRecyclerView() {
        Object r0 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-recyclerView>(...)");
        return (RecyclerView) r0;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    @javax.annotation.Nullable
    public abstract /* synthetic */ View getTopBar();

    protected final WalletTaskView getWalletTaskView() {
        return (WalletTaskView) this.n.getValue();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    @NotNull
    public List<ProductItemInfo> j9(int r2) {
        List<ProductItemInfo> r3 = getRechargeAdapter().s();
        Intrinsics.checkNotNullExpressionValue(r3, "rechargeAdapter.productData");
        return r3;
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void oa(GetGuideInfoRsp r1, int r2) {
        com.yy.hiyo.wallet.recharge.page.a.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void onDestroy() {
        this.u.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        com.yy.hiyo.wallet.module.recharge.page.g.a.b();
        super.onDetachedFromWindow();
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public /* synthetic */ void onShown() {
        com.yy.hiyo.wallet.recharge.page.a.c(this);
    }

    public final void showLoading() {
        getMStatusLayout().showLoading();
        u.Z(this.v);
        u.X(this.v, 10000);
    }

    @Override // com.yy.hiyo.wallet.recharge.page.b
    public void v6(@Nullable List<ProductItemInfo> r2, int r3) {
        if (com.yy.base.utils.r.f(r2) == true) goto L5;
        u.Z(this.v);
        getMStatusLayout().hideAllStatus();
        getRechargeAdapter().setData(r2);
        return;
    L5:
        U2(r3);
    }
}
