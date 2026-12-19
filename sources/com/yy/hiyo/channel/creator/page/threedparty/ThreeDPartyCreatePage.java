package com.yy.hiyo.channel.creator.page.threedparty;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.r0;
import com.yy.hiyo.channel.base.u;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.p;
import com.yy.hiyo.channel.creator.page.AbsCommonControlPage;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.bubble.BubbleRelativeLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowPageTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThreeDPartyCreatePage extends AbsCommonControlPage {

    @NotNull
    private final FragmentActivity O;

    @NotNull
    private final p P;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.g Q;

    @NotNull
    private final String R;

    @NotNull
    private final kotlin.j S;

    @Nullable
    private r0 T;

    @Nullable
    private com.yy.hiyo.channel.creator.bean.d U;

    @Nullable
    private GameInfo V;

    @NotNull
    private String W;

    @NotNull
    private final kotlin.j a0;

    @NotNull
    private final kotlin.j b0;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c0;

    @NotNull
    private final me.drakeet.multitype.f d0;

    @NotNull
    private final c e0;

    @Nullable
    private String f0;
    private boolean g0;
    private boolean h0;

    @NotNull
    private final b i0;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.channel.creator.page.threedparty.a {
        final /* synthetic */ ThreeDPartyCreatePage a;

        a(ThreeDPartyCreatePage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.page.threedparty.a
        public void a(@NotNull VirtualSceneListViewItemInfo r7) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            List<VirtualSceneListViewItemInfo> r0 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getPageList();
            ThreeDPartyCreatePage r1 = this.a;
            Iterator<T> r2 = r0.iterator();
            int r3 = 0;
        L4:
            if (r2.hasNext() == false) goto L9;
            Object r4 = r2.next();
            int r5 = r3 + 1;
            if (r3 >= 0) goto L8;
            r.v();
        L8:
            VirtualSceneListViewItemInfo r6 = (VirtualSceneListViewItemInfo) r4;
            r6.setValue("kvo_selected", Boolean.valueOf(Intrinsics.c(r6.getItemInfo().getThemeInfo().getTheme_id(), r7.getItemInfo().getThemeInfo().getTheme_id())));
            ThreeDPartyCreatePage.Je(r1, r7.getItemInfo());
            r3 = r5;
            goto L4
        L9:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_page_click").p("game_id ", r7.getItemInfo().getThemeInfo().getTheme_id()));
        }
    }

    public static final class b implements com.yy.hiyo.channel.creator.service.b.a {
        final /* synthetic */ ThreeDPartyCreatePage a;

        b(ThreeDPartyCreatePage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.service.b.a
        public void a(@Nullable VirtualSceneListItemInfo r2, boolean r3) {
            ThreeDPartyCreatePage.ze(this.a).a().setHadShowExpireDialog(r3);
            if (r2 == null) goto L6;
            ThreeDPartyCreatePage r4 = this.a;
            ThreeDPartyCreatePage.Je(r4, r2);
            r4.cf();
            return;
        }
    }

    public ThreeDPartyCreatePage(@NotNull FragmentActivity r5, @NotNull p r6) {
        Intrinsics.checkNotNullParameter(r5, "mContext");
        Intrinsics.checkNotNullParameter(r6, "uiCallback");
        super(r5, r6);
        this.O = r5;
        this.P = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.g r8 = com.yy.hiyo.channel.creator.databinding.g.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…eatePageBinding::inflate)");
        this.Q = r8;
        this.R = "ThreeDPartyCreatePage";
        this.S = kotlin.k.b(ThreeDPartyCreatePage$historyService$2.INSTANCE);
        this.W = "";
        this.a0 = kotlin.k.b(ThreeDPartyCreatePage$createService$2.INSTANCE);
        this.b0 = kotlin.k.b(new ThreeDPartyCreatePage$recommendSceneHandler$2(this));
        this.c0 = new com.yy.base.event.kvo.helper.a(this);
        this.d0 = new me.drakeet.multitype.f();
        YYRecyclerView r9 = r8.w;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.sceneList");
        this.e0 = new c(r9);
        ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).oa("", false);
        Oe();
        View r10 = findViewById(R.id.bg_image_view);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.bg_image_view)");
        new d((ImageView) r10, this.T, this.V).a();
        ed();
        dd();
        Re();
        bd();
        initView();
        Iterator<T> r11 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getPageList().iterator();
    L9:
        if (r11.hasNext() == false) goto L11;
        ((VirtualSceneListViewItemInfo) r11.next()).setSelected(false);
        goto L9
    L11:
        StatusBarManager r12 = StatusBarManager.INSTANCE;
        Context r13 = getContext();
        Intrinsics.f(r13, "null cannot be cast to non-null type android.app.Activity");
        r12.offsetView((Activity) r13, getSecretIv());
        if (getCreateService().w8() == true) goto L14;
        kd();
    L14:
        this.i0 = new b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r14 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r8 = com.yy.hiyo.channel.creator.databinding.g.c(r14, this, true);
        goto L7
    }

    public static final /* synthetic */ ThreeDPartyRecommendSceneHandler Ae(ThreeDPartyCreatePage r0) {
        return r0.getRecommendSceneHandler();
    }

    public static final /* synthetic */ boolean Be(ThreeDPartyCreatePage r0) {
        return r0.g0;
    }

    public static final /* synthetic */ p De(ThreeDPartyCreatePage r0) {
        return r0.P;
    }

    public static final /* synthetic */ boolean Ee(ThreeDPartyCreatePage r0) {
        return r0.h0;
    }

    public static final /* synthetic */ void Fe(ThreeDPartyCreatePage r0, String r1) {
        r0.f0 = r1;
    }

    public static final /* synthetic */ void Ie(ThreeDPartyCreatePage r0, boolean r1) {
        r0.g0 = r1;
    }

    public static final /* synthetic */ void Je(ThreeDPartyCreatePage r0, VirtualSceneListItemInfo r1) {
        r0.bf(r1);
    }

    private final void Ke() {
        if (d1.l("key_show_ktv_3d_create_guide", 0) != 1) goto L6;
        this.h0 = true;
        BubbleRelativeLayout r1 = this.Q.r;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ktv3dGuideV");
        com.yy.weight.extensions.k.Y(r1);
        d1.w("key_show_ktv_3d_create_guide", 2);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "2dktv_to_3dktv_expose");
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID… \"2dktv_to_3dktv_expose\")");
        com.yy.appbase.extensions.e.b(r0);
        return;
    }

    private final void Le() {
        BubbleRelativeLayout r0 = this.Q.r;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ktv3dGuideV");
        com.yy.weight.extensions.k.E(r0);
        this.h0 = false;
    }

    private final void Oe() {
        Pe();
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0 == null) goto L6;
        com.yy.base.imageloader.g.C((ImageView) findViewById(R.id.my_seat_iv), r0.avatar, 50, 50);
        return;
    }

    private final void Pe() {
    }

    private final void Re() {
        YYView r0 = this.Q.c;
        if (this.V == null) goto L5;
        boolean r1 = true;
    L6:
        r0.setEnabled(r1);
        this.Q.c.setOnClickListener(new f(this));
        this.Q.l.setOnClickListener(new g(this));
        this.Q.d.setOnClickListener(new h(this));
        this.Q.x.setOnClickListener(new i(this));
        return;
    L5:
        r1 = false;
        goto L6
    }

    private static final void Se(ThreeDPartyCreatePage r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r6.Pd();
        r6.Le();
        if (TextUtils.isEmpty(p1.d(r6.Q.k.getText().toString())) == false) goto L7;
        Context r8 = com.yy.base.g.b;
        int r0 = R.string.create_room_not_input_tip;
    L5:
        ToastUtils.l(r8, r0);
    L26:
        if (r6.V == null) goto L29;
        r6.getHistoryService().tu(r6.getMCurrentPid());
        return;
    L29:
        return;
    L7:
        if (r6.V != null) goto L10;
        r8 = com.yy.base.g.b;
        r0 = R.string.get_scene_fail_tips;
        goto L5
    L10:
        if (TextUtils.isEmpty(r6.getMSelectPicPath()) == false) goto L24;
        com.yy.hiyo.channel.creator.bean.g r2 = r6.getRoomType();
        r2.i(r6.W);
        com.yy.hiyo.channel.creator.bean.i r9 = new com.yy.hiyo.channel.creator.bean.i(r6.getInputRoomName(), r2, 1, r6.getMLockEnterMode(), r6.getRoomPassword());
        com.yy.hiyo.channel.creator.bean.d r1 = r6.U;
        if (r1 == null) goto L14;
        String r3 = r1.a();
    L16:
        if (TextUtils.isEmpty(r3) == true) goto L21;
        com.yy.hiyo.channel.creator.bean.d r4 = r6.U;
        Intrinsics.e(r4);
        String r5 = r4.a();
        if (r5 != null) goto L20;
        r5 = "";
    L20:
        r9.n(r5);
    L21:
        r6.P.c4(r9);
        if (Intrinsics.c(Boolean.valueOf(r6.getEnableSecureScreen()), r6.getInitialEnableSecureScreen()) == true) goto L26;
        ((u) ServiceManagerProxy.getService(u.class)).Z8(r6.getEnableSecureScreen());
        goto L26
    L14:
        r3 = null;
        goto L16
    L24:
        r6.showLoading();
        r6.he();
        goto L26
    }

    private static final void Te(ThreeDPartyCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.onBack();
    }

    private static final void Ue(ThreeDPartyCreatePage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a0.b(r1.getContext(), r1.Q.k);
        r1.Wd();
    }

    private static final void Ve(ThreeDPartyCreatePage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r1 = "1";
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60131070").p("function_id", "scene_choose_click").p("source", "1");
        YYTextView r0 = r3.Q.B;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvPromotingTips");
        if (r0.getVisibility() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L9;
        r1 = "0";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("if_new_bubble", r1));
        ((com.yy.hiyo.channel.creator.service.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.creator.service.b.class)).jq(r3.getMCurrentPid(), r3.i0);
        return;
    L5:
        r2 = false;
        goto L6
    }

    private final void Xe(String r3) {
        com.yy.base.imageloader.g.C(this.Q.p, r3, 86, 86);
        Group r0 = this.Q.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.groupSelectFinishStatus");
        com.yy.weight.extensions.k.Y(r0);
        Group r1 = this.Q.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.groupSelectCoverStatus");
        com.yy.weight.extensions.k.E(r1);
        Ye(r3);
    }

    private final void Ye(String r5) {
        String r1 = d1.o("key_last_create_3d_fill_in_info");
        com.yy.hiyo.channel.creator.bean.d r3 = (com.yy.hiyo.channel.creator.bean.d) com.yy.base.utils.json.a.j(r1, com.yy.hiyo.channel.creator.bean.d.class);     // Catch: Exception -> L8
        if (r3 != null) goto L6;
        com.yy.base.logger.m.d(this.R, "lastFillInfoStr parse error: " + r1, new Object[0]);     // Catch: Exception -> L8
    L11:
        return;
    L6:
        r3.d(r5);     // Catch: Exception -> L8
        d1.y("key_last_create_3d_fill_in_info", com.yy.base.utils.json.a.o(r3));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.d(this.R, "fill create error: " + Log.getStackTraceString(e), new Object[0]);
    }

    private static final void Ze(ThreeDPartyCreatePage r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isAttachToWindow() == true) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_page_show");
        GameInfo r4 = r3.V;
        if (r4 == null) goto L8;
        String r5 = r4.gid;
    L9:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("gid", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "buildHiidoEvent(EVENT_ID…urrentSceneGameInfo?.gid)");
        com.yy.appbase.extensions.e.b(r6);
        return;
    L8:
        r5 = null;
        goto L9
    }

    private final void af(VirtualSceneListItemInfo r2) {
        GameInfo r0 = r2.getGameInfo();
        if (r0 == null) goto L5;
        this.V = r0;
    L5:
        ThemeInfo r3 = r2.getThemeInfo();
        if (r3 == null) goto L8;
        setMCurrentPid(r3.getTheme_id());
    L8:
        YYView r4 = this.Q.c;
        if (this.V == null) goto L11;
        boolean r1 = true;
    L12:
        r4.setEnabled(r1);
        return;
    L11:
        r1 = false;
        goto L12
    }

    private final void bf(VirtualSceneListItemInfo r5) {
        GameInfo r0 = r5.getGameInfo();
        GameInfo r1 = this.V;
        Unit r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getGname();
    L7:
        if (Intrinsics.c(r3, r0.getGname()) == true) goto L16;
        af(r5);
        String r6 = CommonExtensionsKt.h(r0.getBgPicUrl());
        if (r6 == null) goto L12;
        com.yy.base.imageloader.g.s0(this.Q.b, r6).w(true).y(com.yy.base.imageloader.o.i(), com.yy.base.imageloader.o.h()).t(true).m();
        r2 = Unit.a;
    L12:
        if (r2 != null) goto L15;
        this.Q.b.setImageResource(R.drawable.bg_3d_party);
        return;
    L15:
        return;
    L16:
        return;
    L5:
        r3 = null;
        goto L7
    }

    private final com.yy.hiyo.channel.creator.service.c getCreateService() {
        return (com.yy.hiyo.channel.creator.service.c) this.a0.getValue();
    }

    private final com.yy.hiyo.channel.base.service.r getHistoryService() {
        return (com.yy.hiyo.channel.base.service.r) this.S.getValue();
    }

    private final String getInputRoomName() {
        String r0 = p1.d(this.Q.k.getText().toString());
        Intrinsics.checkNotNullExpressionValue(r0, "clearWhiteNoTips(binding…omCreate.text.toString())");
        return r0;
    }

    private final ThreeDPartyRecommendSceneHandler getRecommendSceneHandler() {
        return (ThreeDPartyRecommendSceneHandler) this.b0.getValue();
    }

    public static /* synthetic */ void ie(ThreeDPartyCreatePage r0) {
        Ze(r0);
    }

    private final void initView() {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, this.Q.l);
        this.d0.w(VirtualSceneListViewItemInfo.class, ThreeDSceneItemVH.i.a(new a(this)));
        this.Q.w.addItemDecoration(new com.yy.appbase.ui.widget.recycler.b(CommonExtensionsKt.d(Double.valueOf(10.0d)).intValue()));
        this.Q.w.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.Q.w.setAdapter(this.d0);
    }

    public static /* synthetic */ void oe(ThreeDPartyCreatePage r0, View r1) {
        Se(r0, r1);
    }

    public static /* synthetic */ void pe(ThreeDPartyCreatePage r0, View r1) {
        Ve(r0, r1);
    }

    public static /* synthetic */ void re(ThreeDPartyCreatePage r0, View r1) {
        Ue(r0, r1);
    }

    public static /* synthetic */ void se(ThreeDPartyCreatePage r0, View r1) {
        Te(r0, r1);
    }

    public static final /* synthetic */ me.drakeet.multitype.f ue(ThreeDPartyCreatePage r0) {
        return r0.d0;
    }

    public static final /* synthetic */ String we(ThreeDPartyCreatePage r0) {
        return r0.f0;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.databinding.g xe(ThreeDPartyCreatePage r0) {
        return r0.Q;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.service.c ze(ThreeDPartyCreatePage r0) {
        return r0.getCreateService();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Dd(@Nullable String r2) {
        if (CommonExtensionsKt.k(r2) == false) goto L6;
        Intrinsics.e(r2);
        Xe(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        super.K4();
        Le();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Sc(boolean r7, @Nullable String r8) {
        hideLoading();
        if (r7 == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.creator.bean.g r2 = getRoomType();
        r2.i(this.W);
        com.yy.hiyo.channel.creator.bean.i r9 = new com.yy.hiyo.channel.creator.bean.i(getInputRoomName(), r2, 1, getMLockEnterMode(), getRoomPassword());
        if (r8 != null) goto L8;
        r8 = "";
    L8:
        r9.n(r8);
        this.P.c4(r9);
        if (Intrinsics.c(Boolean.valueOf(getEnableSecureScreen()), getInitialEnableSecureScreen()) == true) goto L12;
        ((u) ServiceManagerProxy.getService(u.class)).Z8(getEnableSecureScreen());
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        super.T5();
        com.yy.base.taskexecutor.u.X(new e(this), 700);
        Ke();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Uc() {
    }

    public final void cf() {
        com.yy.weight.extensions.k.w(this, new ThreeDPartyCreatePage$updateSceneList$1(this));
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void ge(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        this.W = r2;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYTextView getChannelItem() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public String getCurrentInput() {
        return getInput();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public RecycleImageView getGroupCover() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public YYEditText getInputEt() {
        View r0 = findViewById(R.id.input_et_room_create);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.input_et_room_create)");
        return (YYEditText) r0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public RecycleImageView getPermissionIv() {
        return (RecycleImageView) findViewById(R.id.ivLockRoom);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYTextView getPermissionTextView() {
        return (YYTextView) findViewById(R.id.tvPermission);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public View getRedDotSecureView() {
        return findViewById(R.id.red_dot_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public com.yy.hiyo.channel.creator.bean.g getRoomType() {
        return new com.yy.hiyo.channel.creator.bean.g(getMCurrentPid(), 19, "", ShowPageTab.SPT_3D_PARTY.getValue());
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYImageView getSecretIv() {
        return (YYImageView) findViewById(R.id.icon_set_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public SharePlatformView getShareView() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public int getType() {
        return 1;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c0.d(((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu());
        getRecommendSceneHandler().f();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((com.yy.hiyo.channel.creator.service.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.creator.service.b.class)).Fu(this.i0);
        this.c0.a();
        getRecommendSceneHandler().h();
    }

    @KvoMethodAnnotation(name = "kvo_itemPageList", sourceClass = VirtualSceneListData.class, thread = 1)
    public final void onSceneListChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        cf();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        this.Q.k.clearFocus();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void setCover(@Nullable ChannelCoverData r3) {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (CommonExtensionsKt.k(r3.getCover3dUrl()) == false) goto L9;
        setMStaticCover(r3.getCover3dUrl());
        Xe(getMStaticCover());
        setMCoverIsEmpty(false);
        YYTextView r4 = this.Q.I;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvUploadCoverTips");
        com.yy.weight.extensions.k.E(r4);
        return;
    L9:
        YYTextView r5 = this.Q.I;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvUploadCoverTips");
        com.yy.weight.extensions.k.Y(r5);
    }
}
