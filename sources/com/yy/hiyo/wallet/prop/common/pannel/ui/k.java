package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.activity.ui.ExtendActivityIconView;
import com.yy.hiyo.wallet.activity.ui.GiftWeekCardEntranceView;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelHelper;
import com.yy.hiyo.wallet.prop.common.pannel.adapter.GiftItemViewType;
import com.yy.hiyo.wallet.prop.common.pannel.expiration.ui.UserGiftExpirationView;
import com.yy.hiyo.wallet.prop.common.pannel.w;
import com.yy.hiyo.wallet.prop.common.pannel.x;
import com.yy.hiyo.wallet.prop.common.pannel.y;
import com.yy.weight.bubble.BubbleStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class k extends com.yy.hiyo.wallet.prop.common.pannel.ui.a implements com.yy.hiyo.wallet.prop.common.pannel.c {

    @NotNull
    public static final a K = null;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c A;

    @Nullable
    private UserGiftExpirationView B;

    @Nullable
    private y C;

    @Nullable
    private GiftWeekCardEntranceView D;

    @Nullable
    private YYLinearLayout E;

    @NotNull
    private final RecyclerView.r F;

    @NotNull
    private final com.yy.base.event.kvo.helper.a G;

    @Nullable
    private YYFrameLayout H;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private Runnable f1005J;

    @Nullable
    private Context m;

    @Nullable
    private LoadingStatusLayout n;

    @Nullable
    private View o;

    @Nullable
    private YYTextView p;

    @Nullable
    private YYView q;

    @Nullable
    private ConstraintLayout r;
    private boolean s;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.ui.callback.d t;

    @Nullable
    private YYLinearLayout u;

    @Nullable
    private ExtendActivityIconView v;

    @Nullable
    private YYTextView w;

    @Nullable
    private com.yy.weight.bubble.g x;
    private boolean y;
    private int z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        K = new a(null);
    }

    public k(@NotNull GiftPanelData r4, @NotNull ViewGroup r5, @NotNull y r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "giftLayer");
        Intrinsics.checkNotNullParameter(r6, "callback");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "giftLayer.context");
        super(r4, r0);
        this.F = new RecyclerView.r();
        com.yy.base.event.kvo.helper.a r1 = new com.yy.base.event.kvo.helper.a(this);
        this.G = r1;
        this.f1005J = new d(this);
        Context r2 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "giftLayer.context");
        b0(r2, r5, r6);
        r1.d(r4);
    }

    public static /* synthetic */ void N(k r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void O(k r0) {
        m0(r0);
    }

    public static /* synthetic */ void P(k r0, View r1) {
        j0(r0, r1);
    }

    public static /* synthetic */ void T(View r0) {
        d0(r0);
    }

    public static /* synthetic */ void U(k r0, View r1) {
        e0(r0, r1);
    }

    public static /* synthetic */ void V(k r0, View r1) {
        f0(r0, r1);
    }

    public static /* synthetic */ void X(k r0, View r1) {
        c0(r0, r1);
    }

    private final void b0(Context r1, ViewGroup r2, y r3) {
        this.m = r1;
        this.C = r3;
        setOrientation(1);
        Y();
        C(r2);
        this.B = (UserGiftExpirationView) findViewById(R.id.user_gift_expiration);
        this.H = (YYFrameLayout) findViewById(R.id.gift_panel_bottom_buttons_ly);
        this.I = (com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b) findViewById(R.id.gift_panel_bottom_buttons);
        this.A = (com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c) findViewById(R.id.gift_decs_view);
        this.q = (YYView) findViewById(R.id.tv_click_cancel);
        this.r = (ConstraintLayout) findViewById(R.id.cl_panel);
        this.n = (LoadingStatusLayout) findViewById(R.id.lsl_loading);
        this.t = (com.yy.hiyo.wallet.prop.common.pannel.ui.callback.d) findViewById(R.id.gift_panel_container);
        this.u = (YYLinearLayout) findViewById(R.id.ll_above_panel_container);
        g0();
        this.o = findViewById(R.id.refreshView);
        this.p = (YYTextView) findViewById(R.id.refreshTv);
        B();
        YYView r4 = this.q;
        if (r4 == null) goto L5;
        r4.setOnClickListener(new e(this));
    L5:
        ConstraintLayout r5 = this.r;
        if (r5 == null) goto L8;
        r5.setOnClickListener(new f());
    L8:
        YYTextView r6 = (YYTextView) findViewById(R.id.tv_hide_panel);
        this.w = r6;
        if (r6 == null) goto L11;
        r6.setOnClickListener(new g(this));
    L11:
        YYTextView r7 = this.p;
        if (r7 == null) goto L15;
        r7.setOnClickListener(new h(this));
        return;
    }

    private static final void c0(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide();
    }

    private static final void d0(View r0) {
    }

    private static final void e0(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide();
    }

    private static final void f0(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.C == null) goto L6;
        r0.showLoading();
        y r2 = r0.C;
        Intrinsics.e(r2);
        r2.G();
        return;
    }

    private static final void j0(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        GiftWeekCardEntranceView r4 = r2.D;
        Intrinsics.e(r4);
        if (r4.getData() == null) goto L6;
        com.yy.hiyo.wallet.base.b r5 = (com.yy.hiyo.wallet.base.b) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.b.class);
        GiftWeekCardEntranceView r0 = r2.D;
        Intrinsics.e(r0);
        ActivityAction r1 = r0.getData();
        Intrinsics.checkNotNullExpressionValue(r1, "mGiftWeekCardEntranceView!!.data");
        r5.gD(r1);
        String r6 = r2.getData().getRoomId();
        GiftWeekCardEntranceView r7 = r2.D;
        Intrinsics.e(r7);
        long r8 = r7.getData().id;
        GiftWeekCardEntranceView r9 = r2.D;
        Intrinsics.e(r9);
        com.yy.hiyo.wallet.prop.gift.statis.a.C(r6, r8, r9.getData().linkUrl);
        return;
    }

    private static final void k0(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ExtendActivityIconView r4 = r2.v;
        Intrinsics.e(r4);
        if (r4.getData() == null) goto L6;
        com.yy.hiyo.wallet.base.b r5 = (com.yy.hiyo.wallet.base.b) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.b.class);
        ExtendActivityIconView r0 = r2.v;
        Intrinsics.e(r0);
        ActivityAction r1 = r0.getData();
        Intrinsics.checkNotNullExpressionValue(r1, "mCommonActivityView!!.data");
        r5.gD(r1);
        String r6 = r2.getData().getRoomId();
        ExtendActivityIconView r7 = r2.v;
        Intrinsics.e(r7);
        long r8 = r7.getData().id;
        ExtendActivityIconView r9 = r2.v;
        Intrinsics.e(r9);
        com.yy.hiyo.wallet.prop.gift.statis.a.C(r6, r8, r9.getData().linkUrl);
        return;
    }

    private final void l0() {
        if (this.b != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<GiftExpandInfo.GiftPanelTabInfo> r1 = getData().getALlGiftTabList().iterator();
        boolean r3 = false;
    L6:
        boolean r6 = true;
        if (r1.hasNext() == false) goto L27;
        String r4 = r1.next().getTabId();
        if (Intrinsics.c("3", r4) == false) goto L18;
        y r8 = this.C;
        if (r8 == null) goto L6;
        Intrinsics.e(r8);
        if (r8.h() == null) goto L6;
        y r9 = this.C;
        Intrinsics.e(r9);
        if (r.e(r9.h().a()) == true) goto L6;
    L18:
        if (TextUtils.isEmpty(r4) == true) goto L6;
        if (Intrinsics.c("packet", r4) == true) goto L6;
        if (getData().getMCacheAllGiftByTabMap().containsKey(r4) == false) goto L6;
        if (Intrinsics.c("0", r4) == false) goto L26;
        r3 = true;
    L26:
        GiftPanelHelper r5 = getGiftPanelHelper();
        Context r7 = this.m;
        Intrinsics.e(r7);
        Intrinsics.e(r4);
        r0.add(r5.d(r7, r4, this, this.F));
        goto L6
    L27:
        if (r3 == false) goto L29;
    L31:
        GiftPanelHelper r2 = getGiftPanelHelper();
        Context r10 = this.m;
        Intrinsics.e(r10);
        r0.add(r2.d(r10, "packet", this, this.F));
        if (getData().isTabChange(r0) == false) goto L34;
        com.yy.base.logger.m.l("_GiftPanel", "refreshGiftPanel tabChange setPageEntityList", new Object[0]);
        getGiftPanelHelper().e();
        this.F.k(GiftItemViewType.GIFT_ITEM.getType(), ((r0.size() + 1) * 2) * 8);
        getData().setTypePageList(r0);
    L41:
        if (getData().getJumpTabType().length() == 0) goto L44;
        r6 = false;
    L44:
        if (r6 == true) goto L46;
        com.yy.base.logger.m.l("_GiftPanel", "refreshGiftPanel jumpToTab", new Object[0]);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.d r11 = this.t;
        Intrinsics.e(r11);
        r11.q8(getData().getJumpTabType());
    L46:
        getData().refreshSelectGift();
        com.yy.hiyo.wallet.prop.common.pannel.b r12 = this.b;
        if (r12 == null) goto L71;
        r12.v9();
        return;
    L71:
        return;
    L34:
        Iterator<? extends o> r13 = r0.iterator();
    L36:
        if (r13.hasNext() == false) goto L41;
        o r14 = r13.next();
        w r15 = getData().getGiftItemPanelList().get(r14.a());
        if (r15 == null) goto L36;
        r15.t1();
        goto L36
    L29:
        if (getData().getMCacheAllGiftByTabMap().containsKey("0") == false) goto L31;
        GiftPanelHelper r16 = getGiftPanelHelper();
        Context r17 = this.m;
        Intrinsics.e(r17);
        r0.add(0, r16.d(r17, "0", this, this.F));
        goto L31
    }

    private static final void m0(k r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l0();
    }

    private final void o0(ActivityAction r5, ActivityAction r6) {
        if (r6 == null) goto L8;
        if (r5 != null) goto L5;
    L6:
        com.yy.hiyo.wallet.prop.gift.statis.a.D(getData().getRoomId(), r6.id, r6.linkUrl);
        return;
    L5:
        if (r5.id != r6.id) goto L6;
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void C1() {
        if (Intrinsics.c("--", getData().getJumpTabType()) == false) goto L5;
        return;
    L5:
        u.Z(this.f1005J);
        if (this.i == false) goto L8;
        l0();
        return;
    L8:
        u.X(this.f1005J, 1000);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void H5(@Nullable List<ActivityAction> r5, @Nullable String r6) {
        com.yy.base.logger.m.l("_GiftPanel", "setGifAboveActivityData %s", new Object[]{r5});
        if (r.f(r5) == true) goto L5;
        h0(r5);
        this.y = true;
        r0();
        return;
    L5:
        YYLinearLayout r7 = this.u;
        Intrinsics.e(r7);
        r7.setVisibility(8);
        this.y = false;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void Ha(int r1) {
        this.z = r1;
        r0();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void I0(@NotNull com.yy.hiyo.wallet.prop.gift.data.bean.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (this.x != null) goto L5;
        View r0 = LayoutInflater.from(this.m).inflate(R.layout.layout_consume_guide_pop, null);
        KeyEvent.Callback r1 = r0.findViewById(R.id.bfl_root);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.bfl_root)");
        BubbleStyle r2 = (BubbleStyle) r1;
        r2.setFillColor(-1);
        r2.setCornerRadius(w0.d(6.0f));
        this.x = new com.yy.weight.bubble.g(r0, r2);
        RecycleImageView r3 = (RecycleImageView) r0.findViewById(R.id.rivReward);
        YYTextView r5 = (YYTextView) r0.findViewById(R.id.tvContent);
        com.yy.base.imageloader.g.Q(r3, r4.b());
        r5.setText(r4.a());
    L5:
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r6 = this.I;
        Intrinsics.e(r6);
        r6.setMIsConsumeGuideShown(true);
        com.yy.weight.bubble.g r7 = this.x;
        Intrinsics.e(r7);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r8 = this.I;
        Intrinsics.e(r8);
        r7.r(r8.getSendView(), BubbleStyle.ArrowDirection.Down, w0.d(10.4f));
        com.yy.hiyo.wallet.prop.gift.statis.a.m();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public boolean Q1() {
        return getMIsShowWithoutAnim();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public boolean V0() {
        return this.g;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void X7(@NotNull String r3, @NotNull String r4, @NotNull ShowGiftPanelParam r5) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("_GiftPanel", "show gid %s, roomId %s, mIsAnimating %b", new Object[]{r3, r4, Boolean.valueOf(this.f)});
        if (this.f == false) goto L5;
        return;
    L5:
        this.i = false;
        E();
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c r6 = this.A;
        if (r6 == null) goto L8;
        Intrinsics.e(r6);
        r6.Rb(r5);
    L8:
        com.yy.hiyo.wallet.prop.common.pannel.b r7 = this.b;
        if (r7 == null) goto L11;
        r7.start();
    L11:
        UserGiftExpirationView r8 = this.B;
        if (r8 == null) goto L15;
        Intrinsics.e(r8);
        r8.onShow();
        return;
    }

    public void Y() {
        LayoutInflater.from(this.m).inflate(R.layout.layout_gift_panel, this);
    }

    protected void g0() {
        this.E = (YYLinearLayout) findViewById(R.id.ll_activity_container);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    @NotNull
    public View getCurrencyView() {
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r0 = this.I;
        Intrinsics.e(r0);
        return r0.getCurrencyView();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    @NotNull
    public Context getDialogContext() {
        Context r0 = this.m;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    @Nullable
    public View getFirstReceiverView() {
        return v9(getData().getRoomMode()).getFirstReceiverView();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    @NotNull
    public ViewGroup getGiftPanelButtonContainer() {
        YYFrameLayout r0 = this.H;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.a, com.yy.hiyo.wallet.prop.common.pannel.c
    @Nullable
    public com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b getGiftPanelButtonView() {
        return this.I;
    }

    protected final int getMDescViewVisibility() {
        return this.z;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.a
    public boolean getMIsShowWithoutAnim() {
        return this.s;
    }

    protected final boolean getMShowGifAboveView() {
        return this.y;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    @Nullable
    public ViewGroup getPanelContainer() {
        if (getParent() == null) goto L5;
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) r0;
    L5:
        return null;
    }

    @NotNull
    public final Runnable getRefreshRunnable() {
        return this.f1005J;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    @Nullable
    public View getSendPropView() {
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r0 = this.I;
        Intrinsics.e(r0);
        return r0.getSendView();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.a, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void h0(@Nullable List<? extends ActivityAction> r7) {
        YYLinearLayout r0 = this.E;
        if (r0 == null) goto L20;
        Intrinsics.e(r0);
        r0.removeAllViews();
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-2, -2);
        Intrinsics.e(r7);
        Iterator<? extends ActivityAction> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L24;
        ActivityAction r2 = r8.next();
        ActivityAction r4 = null;
        if (p1.k(r2.actExtraInfos.get("style"), "weekcard") == false) goto L14;
        GiftWeekCardEntranceView r3 = this.D;
        if (r3 == null) goto L13;
        Intrinsics.e(r3);
        r4 = r3.getData();
    L13:
        o0(r4, r2);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        GiftWeekCardEntranceView r6 = new GiftWeekCardEntranceView(r5);
        this.D = r6;
        Intrinsics.e(r6);
        r6.setData(r2);
        YYLinearLayout r9 = this.E;
        Intrinsics.e(r9);
        r9.addView(this.D, r1);
        GiftWeekCardEntranceView r10 = this.D;
        Intrinsics.e(r10);
        r10.setAutoOpenCharge(false);
        View r11 = this.D;
        Intrinsics.e(r11);
        View.OnClickListener r12 = new i(this);
    L19:
        r11.setOnClickListener(r12);
        goto L6
    L14:
        ExtendActivityIconView r13 = this.v;
        if (r13 == null) goto L18;
        Intrinsics.e(r13);
        r4 = r13.getData();
    L18:
        o0(r4, r2);
        ExtendActivityIconView r14 = new ExtendActivityIconView(getContext());
        this.v = r14;
        Intrinsics.e(r14);
        r14.setData(r2);
        YYLinearLayout r15 = this.E;
        Intrinsics.e(r15);
        r15.addView(this.v, r1);
        ExtendActivityIconView r16 = this.v;
        Intrinsics.e(r16);
        r16.setAutoOpenCharge(false);
        r11 = this.v;
        Intrinsics.e(r11);
        r12 = new j(this);
        goto L19
    L24:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void h1() {
        LoadingStatusLayout r0 = this.n;
        Intrinsics.e(r0);
        r0.setVisibility(8);
        View r1 = this.o;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r2 = this.I;
        Intrinsics.e(r2);
        r2.getSendView().setEnabled(false);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void hide() {
        com.yy.base.logger.m.l("_GiftPanel", "hide", new Object[0]);
        u.Z(this.f1005J);
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.b;
        if (r1 == null) goto L6;
        r1.D4();
    L6:
        if (this.f == false) goto L8;
        return;
    L8:
        setMIsShowWithoutAnim(false);
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((com.yy.hiyo.wallet.base.expiration.a) r0.U(com.yy.hiyo.wallet.base.expiration.a.class)).g();
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c r2 = this.A;
        if (r2 == null) goto L11;
        Intrinsics.e(r2);
        r2.onHide();
    L11:
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r3 = this.I;
        Intrinsics.e(r3);
        r3.i8();
        L();
        UserGiftExpirationView r4 = this.B;
        if (r4 == null) goto L15;
        Intrinsics.e(r4);
        r4.onHide();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void hideLoading() {
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanel", "hideLoading", new Object[0]);
        LoadingStatusLayout r0 = this.n;
        Intrinsics.e(r0);
        r0.setVisibility(8);
        View r1 = this.o;
        Intrinsics.e(r1);
        r1.setVisibility(8);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r2 = this.I;
        Intrinsics.e(r2);
        r2.getSendView().setEnabled(true);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public boolean isAnimating() {
        return this.f;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "ev");
        if (this.f == false) goto L6;
        return true;
    L6:
        return super.onInterceptTouchEvent(r2);
    }

    protected void r0() {
        if (this.y == false) goto L10;
        YYLinearLayout r0 = this.u;
        Intrinsics.e(r0);
        if (this.z != 0) goto L7;
        int r1 = 8;
    L8:
        r0.setVisibility(r1);
        return;
    L7:
        r1 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void setGiftDecsCallback(@NotNull x r2) {
        Intrinsics.checkNotNullParameter(r2, "giftDecsCallback");
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c r0 = this.A;
        Intrinsics.e(r0);
        r0.setMGiftDecsCallback(r2);
    }

    protected final void setMDescViewVisibility(int r1) {
        this.z = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.a
    public void setMIsShowWithoutAnim(boolean r1) {
        this.s = r1;
    }

    protected final void setMShowGifAboveView(boolean r1) {
        this.y = r1;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.a
    public void setPresenter(@Nullable com.yy.hiyo.wallet.prop.common.pannel.b r3) {
        super.setPresenter(r3);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r0 = this.I;
        Intrinsics.e(r0);
        r0.setGiftLayer(this.d);
        if (r3 == null) goto L6;
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r1 = this.I;
        Intrinsics.e(r1);
        r1.setPresenter(r3);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.d r2 = this.t;
        Intrinsics.e(r2);
        r2.setPresenter(r3);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c r4 = this.A;
        Intrinsics.e(r4);
        r4.setPresenter(r3);
        return;
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.wallet.prop.common.pannel.b r1) {
        setPresenter(r1);
    }

    public final void setRefreshRunnable(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f1005J = r2;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void showLoading() {
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanel", "showLoading", new Object[0]);
        LoadingStatusLayout r1 = this.n;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        View r2 = this.o;
        Intrinsics.e(r2);
        r2.setVisibility(8);
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r3 = this.I;
        Intrinsics.e(r3);
        r3.getSendView().setEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    @NotNull
    public com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e v9(int r5) {
        if (r5 != 17) goto L5;
        findViewById(R.id.gift_receiver_header_view).setVisibility(8);
        View r6 = findViewById(R.id.gift_pk_receiver_header_view);
    L6:
        GiftHandlerParam r0 = getData().getMHandlerParam();
        if (r0 != null) goto L9;
    L11:
        r6.setVisibility(0);
    L12:
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.IGiftReceiverHeaderView");
        return (com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e) r6;
    L9:
        if (r0.scene != GiftHandlerParam.SCENE_IM) goto L11;
        r6.setVisibility(8);
        goto L12
    L5:
        findViewById(R.id.gift_pk_receiver_header_view).setVisibility(8);
        r6 = findViewById(R.id.gift_receiver_header_view);
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.c
    public void x8(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "jumpTabType");
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L11;
        com.yy.base.logger.m.l("_GiftPanel", "refreshPropId jumpToTab %s", new Object[]{r4});
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.d r1 = this.t;
        Intrinsics.e(r1);
        r1.q8(r4);
        w r5 = getData().getGiftItemPanelList().get(r4);
        if (r5 == null) goto L12;
        r5.t1();
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r0 = false;
        goto L6
    }
}
