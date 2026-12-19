package com.yy.hiyo.wallet.prop.common.pannel.ui.bottom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hgrouter.HgRouter;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.activity.ui.ActivityIconView;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.b0;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftPanelBottomContainer extends YYConstraintLayout implements com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b {

    @NotNull
    private final b0 d;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.b f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    @Nullable
    private ViewGroup k;

    @Nullable
    private j l;

    @NotNull
    private final kotlin.j m;

    @Nullable
    private BalanceKvoInfo n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    @JvmOverloads
    public GiftPanelBottomContainer(@NotNull final Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r1 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        b0 r11 = b0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…mButtonsBinding::inflate)");
        this.d = r11;
        this.m = k.b(new GiftPanelBottomContainer$binder$2(this));
        this.o = k.b(new GiftPanelBottomContainer$mAnimRotateUp$2(r8));
        this.p = k.b(new GiftPanelBottomContainer$mAnimRotateDown$2(r8));
        this.q = k.b(new GiftPanelBottomContainer$mGiftAmountView$2(r8, this));
        YYTextView r12 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvBalance");
        com.yy.weight.extensions.k.H(r12);
        View.OnClickListener r13 = new b(this);
        r11.h.setOnClickListener(r13);
        r11.n.setOnClickListener(r13);
        r11.d.setOnClickListener(r13);
        r11.b.setOnClickListener(new c(this));
        com.yy.weight.extensions.k.k(r11.m, 0, new AnonymousClass2(this), 1, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r14 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r11 = b0.b(r14, this);
        goto L7
    }

    public static final /* synthetic */ boolean B3(GiftPanelBottomContainer r0) {
        return r0.g;
    }

    private final void C3() {
        Q3();
        this.d.i.setAutoOpenCharge(false);
        this.d.i.setOnClickListener(new d(this));
        this.n = ((m) ServiceManagerProxy.getService(m.class)).Sf();
        getBinder().d(this.n);
        com.yy.base.event.kvo.helper.a r0 = getBinder();
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.f;
        if (r1 == null) goto L5;
        GiftPanelData r2 = r1.getData();
    L6:
        r0.d(r2);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void D3(GiftPanelBottomContainer r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.H3() == false) goto L5;
        c0 r4 = ServiceManagerProxy.d();
        Intrinsics.e(r4);
        ((i0) r4.U(i0.class)).nO(r2.d.i.getData().linkUrl);
    L5:
        ((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.b.class)).LF();
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = r2.f;
        if (r5 == null) goto L10;
        GiftPanelData r6 = r5.getData();
        if (r6 == null) goto L10;
        String r7 = r6.getRoomId();
    L11:
        com.yy.hiyo.wallet.prop.gift.statis.a.E(r7, r2.d.i.getData().id, r2.d.i.getData().linkUrl);
        return;
    L10:
        r7 = null;
        goto L11
    }

    private final boolean H3() {
        ActivityIconView r0 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rechargeActivityEntry");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
    L10:
        return false;
    L8:
        if (this.d.i.getData().isH5BigPage == false) goto L10;
        return true;
    L5:
        r1 = false;
        goto L6
    }

    private final boolean J3() {
        ABConfig<com.yy.appbase.abtest.i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchD() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private final void K3(String r2, com.yy.hiyo.wallet.prop.common.pannel.bean.c r3) {
        if (getGiftLayer() != null) goto L5;
        return;
    L5:
        getMGiftAmountView().setDate(r3.f());
        getMGiftAmountView().setSelectedItem(r2);
        if ((getMGiftAmountView().getParent() instanceof ViewGroup) == false) goto L8;
        ViewParent r4 = getMGiftAmountView().getParent();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r4).removeView(getMGiftAmountView());
    L8:
        ViewGroup r5 = getGiftLayer();
        if (r5 == null) goto L11;
        r5.addView(getMGiftAmountView());
    L11:
        this.j = true;
        com.yy.hiyo.wallet.prop.common.pannel.b r6 = this.f;
        if (r6 == null) goto L16;
        GiftPanelData r7 = r6.getData();
        if (r7 == null) goto L16;
        String r8 = r7.getRoomId();
    L17:
        com.yy.hiyo.wallet.prop.gift.statis.a.t(r8, "1");
        this.d.f.startAnimation(getMAnimRotateUp());
        return;
    L16:
        r8 = null;
        goto L17
    }

    private final String L3(long r2) {
        return s0.a.c(r2);
    }

    private final void M3(long r4) {
        if (r4 >= 0) goto L5;
        this.d.l.setText("--");
        return;
    L5:
        this.d.l.setText(L3(r4));
    }

    private final void N3() {
        Object r0 = this.d.l.getTag(R.id.gift_item_tab);
        com.yy.hiyo.wallet.prop.common.pannel.b r2 = this.f;
        boolean r3 = true;
        if (r2 == null) goto L9;
        GiftPanelData r4 = r2.getData();
        if (r4 == null) goto L9;
        if (r4.isCrystal() != true) goto L9;
        boolean r5 = true;
    L11:
        if (r5 == false) goto L13;
        int r6 = 1826;
    L25:
        if (Intrinsics.c(r0, Integer.valueOf(r6)) == false) goto L27;
        return;
    L27:
        if (r6 == 1805) goto L39;
        if (r6 == 1826) goto L35;
        if (r6 != 1831) goto L44;
        YYTextView r1 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvRechargeGuide");
        com.yy.weight.extensions.k.E(r1);
        BalanceKvoInfo r7 = this.n;
        if (r7 == null) goto L34;
        M3(r7.getAdAmount());
    L34:
        YYImageView r8 = this.d.g;
        int r9 = R.drawable.icon_ad_currency;
    L43:
        r8.setImageResource(r9);
    L44:
        this.d.l.setTag(R.id.gift_item_tab, Integer.valueOf(r6));
        return;
    L35:
        this.d.n.setText(x0.k(R.string.short_tips_crystal_recharge));
        BalanceKvoInfo r10 = this.n;
        if (r10 == null) goto L38;
        M3(r10.getCrystalAmount());
    L38:
        r8 = this.d.g;
        r9 = R.drawable.icon_diamond_3d;
        goto L43
    L39:
        this.d.n.setText(x0.k(R.string.short_tips_gift_recharge));
        BalanceKvoInfo r11 = this.n;
        if (r11 == null) goto L42;
        M3(r11.getDiamondAmount());
    L42:
        r8 = this.d.g;
        r9 = R.drawable.icon_diamond_36;
        goto L43
    L13:
        com.yy.hiyo.wallet.prop.common.pannel.b r12 = this.f;
        if (r12 == null) goto L20;
        GiftPanelData r13 = r12.getData();
        if (r13 == null) goto L20;
        if (r13.isAdTab() != true) goto L20;
    L21:
        if (r3 == false) goto L23;
        r6 = 1831;
        goto L25
    L23:
        r6 = 1805;
    L20:
        r3 = false;
    L9:
        r5 = false;
        goto L11
    }

    private final void O3() {
        i8();
        com.yy.hiyo.wallet.base.expiration.a r0 = (com.yy.hiyo.wallet.base.expiration.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.expiration.a.class);
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.f;
        if (r1 == null) goto L7;
        GiftPanelData r2 = r1.getData();
        if (r2 == null) goto L7;
        int r3 = r2.getSelectCount();
    L8:
        r0.NH(r3);
        YYTextView r4 = this.d.k;
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.f;
        if (r5 == null) goto L13;
        GiftPanelData r6 = r5.getData();
        if (r6 == null) goto L13;
        Integer r7 = Integer.valueOf(r6.getSelectCount());
    L14:
        r4.setText(String.valueOf(r7));
        return;
    L13:
        r7 = null;
    L7:
        r3 = 1;
        goto L8
    }

    private final void P3() {
        ViewGroup.LayoutParams r0 = this.d.i.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        ViewGroup.LayoutParams r2 = this.d.d.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        if (H3() == true) goto L5;
        r1.p = R.id.tv_recharge_guide;
        r1.e = R.id.tv_recharge_guide;
        r3.e = R.id.recharge_activity_entry;
        r3.p = R.id.recharge_activity_entry;
    L6:
        this.d.i.setLayoutParams(r1);
        this.d.d.setLayoutParams(r3);
        return;
    L5:
        r3.p = R.id.tv_recharge_guide;
        r1.p = R.id.gift_arrow;
        r3.e = R.id.tv_recharge_guide;
        r1.e = R.id.gift_arrow;
        goto L6
    }

    private final void Q3() {
        if (this.d.i.getVisibility() == 8) goto L15;
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        boolean r3 = true;
        if (r0 == null) goto L11;
        GiftPanelData r1 = r0.getData();
        if (r1 == null) goto L11;
        if (r1.isCrystal() != true) goto L11;
    L12:
        if (r3 == true) goto L15;
        this.d.n.setVisibility(8);
        YYImageView r2 = this.d.d;
        int r4 = R.drawable.icon_right_arrow;
    L16:
        r2.setBackgroundResource(r4);
        return;
    L11:
        r3 = false;
    L15:
        this.d.n.setVisibility(0);
        r2 = this.d.d;
        r4 = R.drawable.icon_right_yellow_arrow;
        goto L16
    }

    private final void R3() {
        if (this.g == false) goto L5;
        YYTextView r0 = this.d.m;
        int r1 = R.string.diy_gift_panel_button_preview;
    L6:
        r0.setText(x0.k(r1));
        return;
    L5:
        r0 = this.d.m;
        r1 = R.string.btn_gift_panel_send;
        goto L6
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.m.getValue();
    }

    private final Animation getMAnimRotateDown() {
        return (Animation) this.p.getValue();
    }

    private final Animation getMAnimRotateUp() {
        return (Animation) this.o.getValue();
    }

    private final com.yy.hiyo.wallet.prop.common.pannel.ui.c getMGiftAmountView() {
        return (com.yy.hiyo.wallet.prop.common.pannel.ui.c) this.q.getValue();
    }

    private final int getSelectNumber() {
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        if (r0 == null) goto L7;
        GiftPanelData r1 = r0.getData();
        if (r1 == null) goto L7;
        return r1.getSelectCount();
    L7:
        return 1;
    }

    public static /* synthetic */ void r3(GiftPanelBottomContainer r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(GiftPanelBottomContainer r0, View r1) {
        v3(r0, r1);
    }

    private final void setSelectDiyGift(boolean r3) {
        if (this.h == true) goto L5;
    L8:
        boolean r0 = true;
    L9:
        this.h = true;
        this.g = r3;
        if (r0 == false) goto L13;
        R3();
        return;
    L13:
        return;
    L5:
        if (this.g != r3) goto L8;
        r0 = false;
        goto L9
    }

    public static /* synthetic */ void t3(GiftPanelBottomContainer r0, View r1) {
        D3(r0, r1);
    }

    private static final void u3(GiftPanelBottomContainer r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.f != null) goto L5;
        return;
    L5:
        Object r4 = r2.d.l.getTag(R.id.gift_item_tab);
        if ((r4 instanceof Integer) == true) goto L9;
    L15:
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = r2.f;
        Intrinsics.e(r5);
        r5.a();
        com.yy.hiyo.wallet.prop.common.pannel.b r6 = r2.f;
        Intrinsics.e(r6);
        GiftPanelData r7 = r6.getData();
        boolean r0 = true;
        if (r7 != null) goto L18;
    L20:
        r0 = false;
    L21:
        if (r0 == false) goto L26;
        com.yy.hiyo.wallet.prop.common.pannel.b r8 = r2.f;
        Intrinsics.e(r8);
        if (p1.k(r8.getData().getCurrentTabType(), "packet") == false) goto L27;
        com.yy.hiyo.wallet.prop.gift.statis.a.G();
        return;
    L27:
        return;
    L26:
        return;
    L18:
        if (r7.isCrystal() != true) goto L20;
    L9:
        if (1831 != ((Number) r4).intValue()) goto L15;
        i0 r9 = (i0) HgRouter.g(i0.class);
        if (r9 == null) goto L13;
        com.yy.hiyo.wallet.prop.common.pannel.b r10 = r2.f;
        Intrinsics.e(r10);
        r9.nO(r10.getData().getGiftAdData().getGiftAdHistory());
    L13:
        com.yy.hiyo.wallet.prop.gift.statis.a.a();
    }

    private static final void v3(GiftPanelBottomContainer r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.wallet.prop.common.pannel.b r6 = r4.f;
        if (r6 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r6);
        GiftPanelData r7 = r6.getData();
        Integer r0 = null;
        if (r7 == null) goto L8;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r8 = r7.getMSelectedGift();
    L9:
        if (r8 != null) goto L11;
        return;
    L11:
        if (r.f(r8.l()) == true) goto L23;
        Object[] r1 = new Object[2];
        r1[0] = r8;
        ArrayList<GiftItemInfo.Number> r2 = r8.l();
        if (r2 == null) goto L15;
        r0 = Integer.valueOf(r2.size());
    L15:
        int r3 = 1;
        r1[1] = r0;
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanel", "gift amount clicked, selected gift : %s, number list : %d", r1);
        com.yy.hiyo.wallet.prop.common.pannel.b r9 = r4.f;
        if (r9 == null) goto L20;
        GiftPanelData r10 = r9.getData();
        if (r10 == null) goto L20;
        r3 = r10.getSelectCount();
    L20:
        r4.K3(String.valueOf(r3), r8);
        return;
    L23:
        return;
    L8:
        r8 = null;
        goto L9
    }

    public static final /* synthetic */ j w3(GiftPanelBottomContainer r0) {
        return r0.l;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.b y3(GiftPanelBottomContainer r0) {
        return r0.f;
    }

    public static final /* synthetic */ int z3(GiftPanelBottomContainer r0) {
        return r0.getSelectNumber();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    public boolean getActivityViewVisible() {
        if (this.d.i.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    @NotNull
    public View getCurrencyView() {
        YYConstraintLayout r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivIconDiamondLy");
        return r0;
    }

    @Nullable
    public ViewGroup getGiftLayer() {
        return this.k;
    }

    public boolean getMIsConsumeGuideShown() {
        return this.i;
    }

    public final boolean getMIsGiftAmountShow() {
        return this.j;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    @NotNull
    public View getSendView() {
        YYTextView r0 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvBtnSend");
        return r0;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    public void i8() {
        if (getGiftLayer() != null) goto L6;
        return;
    L6:
        if (this.j == false) goto L28;
        this.j = false;
        com.yy.hiyo.wallet.prop.common.pannel.ui.c r0 = getMGiftAmountView();
        if (r0.getParent() != null) goto L10;
    L18:
        this.d.f.startAnimation(getMAnimRotateDown());
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.f;
        if (r1 == null) goto L23;
        GiftPanelData r2 = r1.getData();
        if (r2 == null) goto L23;
        String r3 = r2.getRoomId();
    L24:
        com.yy.hiyo.wallet.prop.gift.statis.a.t(r3, "2");
        return;
    L23:
        r3 = null;
        goto L24
    L10:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r4 = r0.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r4).removeView(r0);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    }

    @KvoMethodAnnotation(name = "selectCount", sourceClass = GiftPanelData.class)
    public final void onSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        O3();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    public void setGiftLayer(@Nullable ViewGroup r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    public void setMIsConsumeGuideShown(boolean r1) {
        this.i = r1;
    }

    public final void setMIsGiftAmountShow(boolean r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b
    public void setOnSendClickInterceptor(@Nullable j r2) {
        this.l = r2;
        if (r2 == null) goto L5;
        this.d.m.setText(x0.k(R.string.btn_gift_panel_send));
        return;
    L5:
        R3();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.a
    public void setPresenter(@NotNull com.yy.hiyo.wallet.prop.common.pannel.b r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.f = r2;
        C3();
    }

    @KvoMethodAnnotation(name = "kvo_gift_action_data", sourceClass = GiftPanelData.class)
    public final void updateActivityEntryData(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "eventIntent");
        com.yy.hiyo.wallet.prop.common.pannel.b r10 = this.f;
        GiftPanelAction r0 = null;
        if (r10 == null) goto L7;
        GiftPanelData r11 = r10.getData();
        if (r11 == null) goto L7;
        GiftPanelAction r12 = r11.getGiftAction();
    L8:
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.f;
        if (r1 == null) goto L13;
        GiftPanelData r2 = r1.getData();
        if (r2 == null) goto L13;
        String r3 = r2.getRoomId();
    L14:
        if (r12 == null) goto L32;
        com.yy.hiyo.wallet.prop.common.pannel.b r4 = this.f;
        if (r4 == null) goto L22;
        GiftPanelData r5 = r4.getData();
        if (r5 == null) goto L22;
        if (r5.isCrystal() == true) goto L22;
        boolean r6 = true;
    L23:
        if (r6 == false) goto L32;
        ActivityAction r7 = this.d.i.getData();
        if ((r7 instanceof GiftPanelAction) == false) goto L27;
        r0 = (GiftPanelAction) r7;
    L27:
        if (r0 != null) goto L29;
    L30:
        com.yy.hiyo.wallet.prop.gift.statis.a.F(r3, r12.id, r12.linkUrl);
    L31:
        this.d.i.setVisibility(0);
        this.d.i.setData(r12);
    L33:
        P3();
        Q3();
        return;
    L29:
        if (r0.id == r12.id) goto L31;
    L22:
        r6 = false;
    L32:
        this.d.i.setVisibility(8);
    L13:
        r3 = null;
    L7:
        r12 = null;
        goto L8
    }

    @KvoMethodAnnotation(name = "kvo_ad_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateAdBalance(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        boolean r1 = true;
        if (r0 == null) goto L9;
        GiftPanelData r2 = r0.getData();
        if (r2 == null) goto L9;
        if (r2.isCurrency() != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L22;
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.f;
        if (r5 == null) goto L18;
        GiftPanelData r6 = r5.getData();
        if (r6 == null) goto L18;
        if (r6.isAdTab() != true) goto L18;
    L19:
        if (r1 == false) goto L23;
        com.yy.base.event.kvo.e r7 = r4.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        M3(((BalanceKvoInfo) r7).getAdAmount());
        return;
    L23:
        return;
    L18:
        r1 = false;
        goto L19
    L22:
        return;
    L9:
        r3 = false;
        goto L10
    }

    @KvoMethodAnnotation(name = "kvo_crystal_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateCrystalBalance(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        boolean r1 = true;
        if (r0 == null) goto L9;
        GiftPanelData r2 = r0.getData();
        if (r2 == null) goto L9;
        if (r2.isCrystal() != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L22;
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.f;
        if (r5 == null) goto L18;
        GiftPanelData r6 = r5.getData();
        if (r6 == null) goto L18;
        if (r6.isAdTab() != true) goto L18;
    L19:
        if (r1 == true) goto L23;
        com.yy.base.event.kvo.e r7 = r4.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        M3(((BalanceKvoInfo) r7).getCrystalAmount());
        return;
    L23:
        return;
    L18:
        r1 = false;
        goto L19
    L22:
        return;
    L9:
        r3 = false;
        goto L10
    }

    @KvoMethodAnnotation(name = "kvo_diamond_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateDiamondBalance(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        boolean r1 = true;
        if (r0 == null) goto L9;
        GiftPanelData r2 = r0.getData();
        if (r2 == null) goto L9;
        if (r2.isCurrency() != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L22;
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.f;
        if (r5 == null) goto L18;
        GiftPanelData r6 = r5.getData();
        if (r6 == null) goto L18;
        if (r6.isAdTab() != true) goto L18;
    L19:
        if (r1 == true) goto L23;
        com.yy.base.event.kvo.e r7 = r4.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        M3(((BalanceKvoInfo) r7).getDiamondAmount());
        return;
    L23:
        return;
    L18:
        r1 = false;
        goto L19
    L22:
        return;
    L9:
        r3 = false;
        goto L10
    }

    @KvoMethodAnnotation(name = "kvo_coupon_list", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateRedPoint(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        if (J3() == false) goto L13;
        Collection r4 = (Collection) r3.o();
        if (r4 != null) goto L7;
    L10:
        boolean r5 = true;
    L11:
        if (r5 == true) goto L13;
        YYView r6 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.redPoint");
        com.yy.weight.extensions.k.Y(r6);
        return;
    L7:
        if (r4.isEmpty() == true) goto L10;
        r5 = false;
    L13:
        YYView r7 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.redPoint");
        com.yy.weight.extensions.k.E(r7);
    }

    @KvoMethodAnnotation(name = "selectItem", sourceClass = GiftPanelData.class, thread = 1)
    public final void updateSelectGift(@Nullable com.yy.base.event.kvo.b r5) {
        com.yy.hiyo.wallet.prop.common.pannel.b r6 = this.f;
        if (r6 == null) goto L23;
        GiftPanelData r7 = r6.getData();
        if (r7 == null) goto L24;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r8 = r7.getMSelectedGift();
        if (r8 == null) goto L25;
        getMGiftAmountView().setDate(r8.f());
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        boolean r1 = true;
        if (r0 == null) goto L15;
        GiftPanelData r2 = r0.getData();
        if (r2 == null) goto L15;
        if (r2.getRoomMode() != 19) goto L15;
        boolean r3 = true;
    L16:
        if (r3 == false) goto L18;
    L20:
        r1 = false;
    L21:
        setSelectDiyGift(r1);
        N3();
        return;
    L18:
        if (r8.t() != 29) goto L20;
    L15:
        r3 = false;
        goto L16
    L25:
        return;
    L24:
        return;
    }
}
