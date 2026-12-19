package com.yy.hiyo.channel.creator.page.party;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.r0;
import com.yy.hiyo.channel.base.u;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.bean.RoomCreateData;
import com.yy.hiyo.channel.creator.p;
import com.yy.hiyo.channel.creator.page.AbsCommonControlPage;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import net.ihago.channel.srv.mgr.ShowPageTab;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyCreatePage extends AbsCommonControlPage {

    @NotNull
    private final FragmentActivity O;

    @NotNull
    private final p P;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.p Q;

    @NotNull
    private final String R;

    @NotNull
    private final j S;

    @NotNull
    private final com.yy.base.event.kvo.helper.a T;

    @NotNull
    private String U;
    private int V;

    @Nullable
    private r0 W;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.channel.creator.service.d {
        final /* synthetic */ PartyCreatePage a;

        a(PartyCreatePage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.service.d
        public void vd(int r2) {
            PartyCreatePage.ze(this.a, r2);
            PartyCreatePage.Ae(this.a);
            ((com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class)).j();
            PartyCreatePage.we(this.a);
        }
    }

    public PartyCreatePage(@NotNull FragmentActivity r4, @NotNull p r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4, r5);
        this.O = r4;
        this.P = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.p r7 = com.yy.hiyo.channel.creator.databinding.p.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eatePageBinding::inflate)");
        this.Q = r7;
        this.R = "PartyCreatePage";
        this.S = k.b(PartyCreatePage$createService$2.INSTANCE);
        this.T = new com.yy.base.event.kvo.helper.a(this);
        this.U = "";
        Ee();
        YYView r0 = r7.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bgFixedColorView");
        YYView r8 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.bgGradientColorView");
        View r2 = findViewById(R.id.bg_image_view);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.bg_image_view)");
        new com.yy.hiyo.channel.creator.page.party.a(r0, r8, (ImageView) r2, this.W).i();
        ed();
        dd();
        hd();
        Je();
        bd();
        initView();
        Pe();
        StatusBarManager r9 = StatusBarManager.INSTANCE;
        Context r10 = getContext();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.app.Activity");
        r9.offsetView((Activity) r10, getSecretIv());
        if (getCreateService().w8() == true) goto L13;
        kd();
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = com.yy.hiyo.channel.creator.databinding.p.c(r11, this, true);
        goto L7
    }

    public static final /* synthetic */ void Ae(PartyCreatePage r0) {
        r0.af();
    }

    private final void Be() {
        m.l(this.R, "bindObserver", new Object[0]);
        this.T.d(getCreateService().a());
    }

    private final boolean De() {
        int r0 = this.V;
        if (r0 != 2) goto L5;
    L7:
        return true;
    L5:
        if (r0 == 4) goto L7;
        return false;
    }

    private final void Ee() {
        Fe();
        Ie();
        Be();
    }

    private final void Fe() {
        String r0 = d1.o("key_last_create_party_channel_info");
        this.W = (r0) com.yy.base.utils.json.a.j(r0, r0.class);
        Uri r1 = DeepLinkService.a.o();
        if (r1 == null) goto L20;
        String r3 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "uri.toString()");
        if (h.U(r3, "channel/teamUpList", false, 2, null) == false) goto L20;
        final String r2 = r1.getQueryParameter("gid");
        if (TextUtils.isEmpty(r2) == true) goto L20;
        List<GameInfo> r4 = ((i) ServiceManagerProxy.getService(i.class)).getCreateRoomGameList();
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IGameInfoServ….java).createRoomGameList");
        if ((r4 instanceof Collection) == true) goto L11;
    L13:
        Iterator<T> r5 = r4.iterator();
    L15:
        if (r5.hasNext() == false) goto L12;
        if (Intrinsics.c(((GameInfo) r5.next()).gid, r2) == false) goto L15;
        boolean r6 = true;
    L19:
        CommonExtensionsKt.m(Boolean.valueOf(r6), new PartyCreatePage$initLastChannelInfo$2(this, r2));
    L12:
        r6 = false;
        goto L19
    L11:
        if (r4.isEmpty() == false) goto L13;
    L20:
        r0 r7 = this.W;
        if (r7 == null) goto L24;
        String r8 = r7.a();
        if (r8 == null) goto L24;
    L25:
        setMCurrentPid(r8);
        m.l(this.R, "last t room " + r0, new Object[0]);
        return;
    L24:
        r8 = "";
        goto L25
    }

    private final void Ie() {
    }

    private final void Je() {
        this.Q.f.setOnClickListener(new c(this));
        this.Q.n.setOnClickListener(new d(this));
        this.Q.g.setOnClickListener(new e(this));
    }

    private static final void Ke(PartyCreatePage r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r6.Pd();
        if (TextUtils.isEmpty(p1.d(r6.Q.l.getText().toString())) == false) goto L6;
        ToastUtils.l(g.b, R.string.create_room_not_input_tip);
        return;
    L6:
        if (TextUtils.isEmpty(r6.getMSelectPicPath()) == false) goto L14;
        com.yy.hiyo.channel.creator.bean.g r2 = r6.getRoomType();
        r2.i(r6.U);
        com.yy.hiyo.channel.creator.bean.i r8 = new com.yy.hiyo.channel.creator.bean.i(r6.getInputContent(), r2, r6.getEnterMode(), r6.getMLockEnterMode(), r6.getRoomPassword());
        r8.o(r6.V);
        if (TextUtils.isEmpty(r6.getMStaticCover()) == true) goto L10;
        r8.n(r6.getMStaticCover());
    L10:
        r6.P.c4(r8);
        if (Intrinsics.c(Boolean.valueOf(r6.getEnableSecureScreen()), r6.getInitialEnableSecureScreen()) == true) goto L13;
        ((u) ServiceManagerProxy.getService(u.class)).Z8(r6.getEnableSecureScreen());
    L13:
        r6.P.c4(r8);
        return;
    L14:
        r6.showLoading();
        r6.he();
    }

    private static final void Le(PartyCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.onBack();
    }

    private static final void Oe(PartyCreatePage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        a0.b(r2.getContext(), r2.Q.l);
        r2.Wd();
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_COVER});
    }

    private final void Pe() {
        this.Q.z.setOnClickListener(new b(this));
    }

    private static final void Re(PartyCreatePage r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ArrayList r6 = new ArrayList();
        Iterator<com.yy.hiyo.channel.creator.bean.e> r0 = r4.getCreateService().a().getSupportSeatPatternList().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.creator.bean.e r1 = r0.next();
        if (Intrinsics.c(r1.b(), "chat") == false) goto L4;
        r6.addAll(r1.a());
        goto L4
    L8:
        com.yy.hiyo.channel.creator.service.a r2 = (com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class);
        Context r3 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        r2.pE(r3, r6, r4.V, new a(r4));
        r4.Te();
    }

    private final void Se(String r3) {
        com.yy.base.imageloader.g.C(this.Q.q, r3, 90, 90);
        Group r4 = this.Q.j;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.groupSelectFinishStatus");
        com.yy.weight.extensions.k.Y(r4);
        Group r5 = this.Q.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.groupSelectCoverStatus");
        com.yy.weight.extensions.k.E(r5);
    }

    private final void Te() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "broadcast_room_seat_enter_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", getCreateService().a().getLastCid());
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID…teService.data().lastCid)");
        com.yy.appbase.extensions.e.b(r0);
    }

    private final void Ue() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "broadcast_room_seat_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", getCreateService().a().getLastCid()).p("seat_num", String.valueOf(getSeatNum()));
        if (De() == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("host_statu", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "buildHiidoEvent(EVENT_ID…(hasHost()) \"1\" else \"2\")");
        com.yy.appbase.extensions.e.b(r2);
        return;
    L5:
        r1 = "2";
        goto L6
    }

    private final void Ve() {
        if (Intrinsics.c(getMCurrentPid(), "chat") == true) goto L7;
        if (TextUtils.isEmpty(getMCurrentPid()) == true) goto L7;
        return;
    L7:
        if (getCreateService().a().supportMoreChatPattern() == false) goto L15;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "broadcast_room_seat_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", getCreateService().a().getLastCid()).p("seat_num", String.valueOf(getSeatNum()));
        if (De() == false) goto L11;
        String r1 = "1";
    L12:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("host_statu", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "buildHiidoEvent(EVENT_ID…(hasHost()) \"1\" else \"2\")");
        com.yy.appbase.extensions.e.b(r2);
        return;
    L11:
        r1 = "2";
        goto L12
    }

    private final void Xe(int r3, float r4) {
        View r5 = findViewById(r3);
        ViewGroup.LayoutParams r0 = r5.getLayoutParams();
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L5;
        int r6 = w0.d(r4);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r0)).topMargin = r6;
    L5:
        r5.setLayoutParams(r0);
    }

    private static final void Ye(PartyCreatePage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isAttachToWindow() == true) goto L5;
        return;
    L5:
        r0 r0 = r4.W;
        String r1 = null;
        if (r0 == null) goto L8;
        String r2 = r0.a();
    L10:
        if (TextUtils.isEmpty(r2) == false) goto L12;
        r1 = "chat";
    L15:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_page_show").p("gid", r1);
        Intrinsics.checkNotNullExpressionValue(r3, "buildHiidoEvent(EVENT_ID…         .put(\"gid\", gid)");
        com.yy.appbase.extensions.e.b(r3);
        r4.Ud();
        return;
    L12:
        r0 r5 = r4.W;
        if (r5 == null) goto L15;
        r1 = r5.a();
        goto L15
    L8:
        r2 = null;
        goto L10
    }

    private final void Ze() {
        m.l(this.R, "updateCurSeatPattern curPid:" + getMCurrentPid(), new Object[0]);
        Iterator<com.yy.hiyo.channel.creator.bean.e> r0 = getCreateService().a().getCurSeatPatternList().iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        com.yy.hiyo.channel.creator.bean.e r1 = r0.next();
        if (Intrinsics.c(r1.b(), getMCurrentPid()) == false) goto L11;
        if ((!r1.a().isEmpty()) == false) goto L11;
        this.V = r1.a().get(0).intValue();
    L11:
        if (TextUtils.isEmpty(getMCurrentPid()) == false) goto L4;
        if (Intrinsics.c(r1.b(), "chat") == false) goto L4;
        if ((!r1.a().isEmpty()) == false) goto L4;
        this.V = r1.a().get(0).intValue();
        goto L4
    L17:
        af();
    }

    private final void af() {
        this.Q.z.setText(x0.l(R.string.tv_change_seat_btn_tip, new Object[]{Integer.valueOf(getSeatNum())}));
        if (Intrinsics.c(getMCurrentPid(), "chat") == false) goto L5;
    L11:
        this.Q.v.setMode(this.V);
        Ve();
        return;
    L5:
        if (TextUtils.isEmpty(getMCurrentPid()) == true) goto L11;
        if (Intrinsics.c(getMCurrentPid(), "celebrate") == false) goto L10;
        this.Q.v.setMode(6);
        return;
    L10:
        this.Q.v.setMode(0);
    }

    private final com.yy.hiyo.channel.creator.service.c getCreateService() {
        return (com.yy.hiyo.channel.creator.service.c) this.S.getValue();
    }

    private final String getInputRoomName() {
        String r0 = p1.d(this.Q.l.getText().toString());
        Intrinsics.checkNotNullExpressionValue(r0, "clearWhiteNoTips(binding…omCreate.text.toString())");
        return r0;
    }

    private final int getSeatNum() {
        int r0 = this.V;
        if (r0 != 2) goto L5;
    L12:
        return 10;
    L5:
        if (r0 != 3) goto L7;
    L11:
        return 12;
    L7:
        if (r0 == 4) goto L12;
        if (r0 == 5) goto L11;
        return 8;
    }

    public static /* synthetic */ void ie(PartyCreatePage r0) {
        Ye(r0);
    }

    private final void initView() {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, this.Q.n);
        if (w0.f() > 780) goto L6;
        Xe(R.id.tvPermission, 18.0f);
        Xe(R.id.input_et_room_create, 64.0f);
        return;
    }

    public static /* synthetic */ void oe(PartyCreatePage r0, View r1) {
        Le(r0, r1);
    }

    public static /* synthetic */ void pe(PartyCreatePage r0, View r1) {
        Ke(r0, r1);
    }

    public static /* synthetic */ void re(PartyCreatePage r0, View r1) {
        Oe(r0, r1);
    }

    public static /* synthetic */ void se(PartyCreatePage r0, View r1) {
        Re(r0, r1);
    }

    public static final /* synthetic */ String ue(PartyCreatePage r0) {
        return r0.R;
    }

    public static final /* synthetic */ void we(PartyCreatePage r0) {
        r0.Ue();
    }

    public static final /* synthetic */ void xe(PartyCreatePage r0, r0 r1) {
        r0.W = r1;
    }

    public static final /* synthetic */ void ze(PartyCreatePage r0, int r1) {
        r0.V = r1;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Dd(@Nullable String r2) {
        if (CommonExtensionsKt.k(r2) == false) goto L6;
        Intrinsics.e(r2);
        Se(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        super.K4();
        ((com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class)).j();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Sc(boolean r7, @Nullable String r8) {
        hideLoading();
        if (r7 == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.creator.bean.g r2 = getRoomType();
        r2.i(this.U);
        com.yy.hiyo.channel.creator.bean.i r9 = new com.yy.hiyo.channel.creator.bean.i(getInputRoomName(), r2, getEnterMode(), getMLockEnterMode(), getRoomPassword());
        if (r8 != null) goto L8;
        r8 = "";
    L8:
        r9.n(r8);
        r9.o(this.V);
        this.P.c4(r9);
        if (Intrinsics.c(Boolean.valueOf(getEnableSecureScreen()), getInitialEnableSecureScreen()) == true) goto L12;
        ((u) ServiceManagerProxy.getService(u.class)).Z8(getEnableSecureScreen());
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        super.T5();
        com.yy.base.taskexecutor.u.X(new f(this), 700);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Uc() {
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void ge(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        this.U = r2;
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
        r0 r0 = this.W;
        if (r0 == null) goto L11;
        Intrinsics.e(r0);
        if (TextUtils.isEmpty(r0.a()) == true) goto L11;
        r0 r1 = this.W;
        Intrinsics.e(r1);
        String r2 = r1.a();
        r0 r3 = this.W;
        Intrinsics.e(r3);
        com.yy.hiyo.channel.creator.bean.g r4 = new com.yy.hiyo.channel.creator.bean.g(r2, r3.b(), "", ShowPageTab.SPT_VOICE.getValue());
        r0 r5 = this.W;
        Intrinsics.e(r5);
        if (com.yy.hiyo.channel.creator.bean.g.h.a(r5.b()) == false) goto L10;
        r4.j(((i) ServiceManagerProxy.getService(i.class)).getGameInfoByIdWithType(r5.a(), GameInfoSource.IN_VOICE_ROOM));
    L10:
        return r4;
    L11:
        String r6 = x0.k(R.string.room_type_chat);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.room_type_chat)");
        return new com.yy.hiyo.channel.creator.bean.g("chat", 10, r6, ShowPageTab.SPT_VOICE.getValue());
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

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void setCover(@Nullable ChannelCoverData r3) {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (CommonExtensionsKt.k(r3.getUrl()) == false) goto L9;
        setMStaticCover(r3.getUrl());
        Se(getMStaticCover());
        setMCoverIsEmpty(false);
        YYTextView r4 = this.Q.B;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvUploadCoverTips");
        com.yy.weight.extensions.k.E(r4);
        return;
    L9:
        YYTextView r5 = this.Q.B;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvUploadCoverTips");
        com.yy.weight.extensions.k.Y(r5);
    }

    @KvoMethodAnnotation(name = "kvo_channel_cur_seat_pattern_list", sourceClass = RoomCreateData.class)
    public final void updateCurSeat(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Ze();
    }

    @KvoMethodAnnotation(name = "kvo_channel_support_seat_pattern_list", sourceClass = RoomCreateData.class)
    public final void updateSupportSeat(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        if (getCreateService().a().supportMoreChatPattern() == true) goto L5;
    L9:
        boolean r7 = false;
    L10:
        YYTextView r2 = this.Q.z;
        int r3 = 8;
        if (r7 == false) goto L13;
        int r4 = 0;
    L14:
        r2.setVisibility(r4);
        RecycleImageView r5 = this.Q.m;
        if (r7 == false) goto L17;
        r3 = 0;
    L17:
        r5.setVisibility(r3);
        this.Q.z.setText(x0.l(R.string.tv_change_seat_btn_tip, new Object[]{Integer.valueOf(getSeatNum())}));
        return;
    L13:
        r4 = 8;
        goto L14
    L5:
        if (Intrinsics.c(getMCurrentPid(), "chat") == false) goto L7;
    L8:
        r7 = true;
        goto L10
    L7:
        if (TextUtils.isEmpty(getMCurrentPid()) == false) goto L9;
        goto L8
    }
}
