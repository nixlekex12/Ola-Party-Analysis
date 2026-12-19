package com.yy.hiyo.channel.module.secretcall;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.va;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.secretcall.SecretCallData;
import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.yy.framework.core.k implements o {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.framework.core.m a;

    @Nullable
    private com.yy.hiyo.channel.module.main.game.o b;

    @NotNull
    private com.yy.hiyo.channel.module.secretcall.c c;

    @Nullable
    private SecretCallWindow d;

    @Nullable
    private com.yy.hiyo.channel.module.secretcall.ui.f f;

    @NotNull
    private final com.yy.hiyo.channel.secretcall.a g;

    @NotNull
    private final WebBusinessHandlerCallback h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.secretcall.b$b, reason: collision with other inner class name */
    public static final class C1534b extends WebBusinessHandlerCallback {
        final /* synthetic */ b a;

        C1534b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onInterceptBack(int r3) {
            com.yy.base.logger.m.l("SecretCallController", "onInterceptBack:" + r3, new Object[0]);
            if (b.vO(this.a).XK() == false) goto L5;
            com.yy.hiyo.channel.module.secretcall.d.a.b();
        L5:
            this.a.EO();
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onWebViewDestroy() {
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ b a;
        final /* synthetic */ SecretPageStatus b;
        final /* synthetic */ Message c;

        c(b r1, SecretPageStatus r2, Message r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            b.xO(this.a, this.b, this.c);
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ b b;
        final /* synthetic */ SecretPageStatus c;
        final /* synthetic */ Message d;

        d(com.yy.hiyo.channel.base.service.j r1, b r2, SecretPageStatus r3, Message r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.e());
            b.uO(this.b, this.c, this.d);
        }
    }

    public static final class e implements com.yy.hiyo.channel.module.main.game.o.e {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.game.o.e
        public boolean a(@NotNull FilterRunnable r2) {
            Intrinsics.checkNotNullParameter(r2, "runnable");
            return b.wO(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.module.main.game.o.e
        public void exit() {
        }

        @Override // com.yy.hiyo.channel.module.main.game.o.e
        @Nullable
        public com.yy.hiyo.channel.base.service.j getChannel() {
            return null;
        }
    }

    static {
        i = new a(null);
    }

    public b(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
        this.c = new com.yy.hiyo.channel.module.secretcall.c(this);
        com.hgrouter.service.b r3 = ServiceManagerProxy.getService(com.yy.hiyo.channel.secretcall.a.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(ISecretCallService::class.java)");
        this.g = (com.yy.hiyo.channel.secretcall.a) r3;
        this.h = new C1534b(this);
    }

    private final com.yy.hiyo.channel.module.main.game.o AO() {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.channel.module.main.game.o("SecretCallController", new e(this));
    L6:
        return this.b;
    }

    private final boolean BO(FilterRunnable r2) {
        return CO(this.b, r2);
    }

    private final boolean CO(com.yy.hiyo.channel.module.main.game.o r1, FilterRunnable r2) {
        return com.yy.hiyo.channel.module.main.game.o.k(r1, r2);
    }

    private final void DO(SecretPageStatus r5, Message r6) {
        com.yy.base.logger.m.l("SecretCallController", "showConfirmDialog openMatchPage:" + r5, new Object[0]);
        if (this.g.a().getWebViewOpen() == true) goto L5;
    L9:
        FO(r5, r6);
        this.g.Um(true);
        this.g.Zu(false);
        this.c.f();
        return;
    L5:
        if (this.g.XK() == false) goto L9;
        if (this.d == null) goto L9;
        this.c.i();
    }

    private final void FO(SecretPageStatus r13, Message r14) {
        SecretPageStatus r0 = SecretPageStatus.MATCHING;
        String r2 = null;
        if (r13 != r0) goto L10;
        if (r14 == null) goto L6;
        Bundle r3 = r14.getData();
    L7:
        if (r3 != null) goto L10;
        com.yy.base.logger.m.l("SecretCallController", "open match page with null data", new Object[0]);
        return;
    L6:
        r3 = null;
    L10:
        SecretCallWindow r4 = this.d;
        if (r4 == null) goto L15;
        this.mWindowMgr.p(false, r4);
        SecretCallWindow r1 = this.d;
        if (r1 == null) goto L15;
        r1.Bc();
    L15:
        FragmentActivity r5 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r5, "activity");
        SecretCallWindow r6 = new SecretCallWindow(r5, this);
        this.d = r6;
        if (r13 != r0) goto L61;
        if (r14 == null) goto L21;
        Bundle r15 = r14.getData();
        if (r15 == null) goto L21;
        int r7 = r15.getInt("inviteType", 1);
    L22:
        String r16 = "";
        if (r14 == null) goto L27;
        Bundle r8 = r14.getData();
        if (r8 == null) goto L27;
        String r9 = r8.getString("sid", "");
    L28:
        if (r9 != null) goto L30;
        String r10 = "";
    L31:
        if (r14 == null) goto L35;
        Bundle r11 = r14.getData();
        if (r11 == null) goto L35;
        String r12 = r11.getString("matchId", "");
    L36:
        if (r12 != null) goto L38;
        String r17 = "";
    L39:
        long r18 = 0;
        if (r14 == null) goto L44;
        Bundle r19 = r14.getData();
        if (r19 == null) goto L44;
        long r20 = r19.getLong("otherUid", 0);
    L45:
        if (r14 == null) goto L49;
        Bundle r21 = r14.getData();
        if (r21 == null) goto L49;
        r18 = r21.getLong("heartBeat", 0);
    L49:
        long r110 = r18;
        SecretCallData r22 = this.g.a();
        if (r14 == null) goto L54;
        Bundle r111 = r14.getData();
        if (r111 == null) goto L54;
        r2 = r111.getString("backChannelId", "");
    L54:
        if (r2 == null) goto L57;
        r16 = r2;
    L57:
        r22.setBackChannelId(r16);
        SecretCallWindow r112 = this.d;
        if (r112 == null) goto L71;
        String r113 = UriProvider.y0(r7, r17, r10, r20, r110);
        Intrinsics.checkNotNullExpressionValue(r113, "getMatchSecretCallUrl(in…sid, otherUid, heartBeat)");
        r112.setData(r113);
    L71:
        this.mWindowMgr.r(this.d, true);
        SecretCallWindow r114 = this.d;
        if (r114 == null) goto L75;
        r114.Ac(this.h);
        return;
    L75:
        return;
    L44:
        r20 = 0;
        goto L45
    L38:
        r17 = r12;
    L35:
        r12 = null;
        goto L36
    L30:
        r10 = r9;
    L27:
        r9 = null;
    L21:
        r7 = 1;
        goto L22
    L61:
        if (r13 != SecretPageStatus.START_MATCH) goto L70;
        if (r14 == null) goto L66;
        Bundle r115 = r14.getData();
        if (r115 == null) goto L66;
        int r116 = r115.getInt("inviteType", 1);
    L67:
        SecretCallWindow r117 = this.d;
        if (r117 == null) goto L71;
        String r118 = UriProvider.j1(r116);
        Intrinsics.checkNotNullExpressionValue(r118, "getStartMatchSecretCallUrl(inviteType)");
        r117.setData(r118);
    L66:
        r116 = 1;
        goto L67
    L70:
        String r119 = UriProvider.U0();
        Intrinsics.checkNotNullExpressionValue(r119, "getSecretCallUrl()");
        r6.setData(r119);
        goto L71
    }

    private final void GO() {
        if (TextUtils.isEmpty(this.g.a().getBackChannelId()) == false) goto L5;
        return;
    L5:
        EntryInfo r0 = new EntryInfo(FirstEntType.CREATE_CHANNEL, null, null, 6, null);
        EnterParam r1 = EnterParam.of(this.g.a().getBackChannelId()).Z(23).a0(r0).V();
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        r2.obj = r1;
        v.r().v(r2);
    }

    private final void IO(Message r6) {
        c0 r0 = ServiceManagerProxy.c();
        Bundle r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L7;
        final com.yy.hiyo.channel.base.service.j r3 = r2.T0();
    L9:
        if (r3 != null) goto L12;
        com.yy.base.logger.m.l("SecretCallController", "showSecretNotifyDialog 没在房间内 不该触发弹窗", new Object[0]);
        return;
    L12:
        if (r6 == null) goto L14;
        r1 = r6.getData();
    L14:
        if (r1 != null) goto L17;
        com.yy.base.logger.m.l("SecretCallController", "邀请弹窗 data 为 null", new Object[0]);
        return;
    L17:
        final com.yy.hiyo.channel.secretcall.b r4 = new com.yy.hiyo.channel.secretcall.b();
        r4.f(r6.getData().getInt("inviteType", -1));
        String r5 = r6.getData().getString("inviteMatchId", "");
        Intrinsics.checkNotNullExpressionValue(r5, "msg.data.getString(\"inviteMatchId\", \"\")");
        r4.e(r5);
        String r7 = r6.getData().getString("matchId", "");
        Intrinsics.checkNotNullExpressionValue(r7, "msg.data.getString(Appba…Contant.KEY_MATCH_ID, \"\")");
        r4.g(r7);
        r4.h(r6.getData().getLong("otherUid", 0));
        if (this.f != null) goto L20;
        this.f = new com.yy.hiyo.channel.module.secretcall.ui.f(r3);
    L20:
        com.yy.framework.core.ui.dialog.frame.h r8 = getDialogLinkManager();
        if (r8 == null) goto L23;
        r8.a();
    L23:
        com.yy.framework.core.ui.dialog.frame.h r9 = getDialogLinkManager();
        if (r9 == null) goto L26;
        r9.x(this.f);
    L26:
        com.yy.hiyo.channel.module.secretcall.ui.f r10 = this.f;
        if (r10 == null) goto L29;
        r10.v();
    L29:
        com.yy.hiyo.channel.module.secretcall.ui.f r11 = this.f;
        if (r11 == null) goto L32;
        r11.C(r4);
    L32:
        com.yy.framework.core.ui.dialog.frame.h r12 = getDialogLinkManager();
        if (r12 == null) goto L35;
        r12.r(new com.yy.hiyo.channel.module.secretcall.a(this, r4, r3));
    L35:
        com.yy.hiyo.channel.module.secretcall.d.a.k(r4.d(), "2", r3.e());
        return;
    L7:
        r3 = null;
        goto L9
    }

    private static final void JO(b r2, com.yy.hiyo.channel.secretcall.b r3, com.yy.hiyo.channel.base.service.j r4, DialogInterface r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$inviteInfo");
        com.yy.hiyo.channel.module.secretcall.ui.f r6 = r2.f;
        boolean r0 = false;
        if (r6 != null) goto L5;
    L7:
        if (r0 == false) goto L14;
        com.yy.hiyo.channel.secretcall.a r7 = r2.g;
        com.yy.hiyo.channel.module.secretcall.ui.f r1 = r2.f;
        if (r1 == null) goto L12;
        String r8 = r1.j();
        if (r8 == null) goto L12;
    L13:
        r7.lh(r8);
        com.yy.hiyo.channel.module.secretcall.d.a.j(r3.d(), "2", r4.e());
    L12:
        r8 = "";
    L14:
        com.yy.hiyo.channel.module.secretcall.ui.f r9 = r2.f;
        if (r9 == null) goto L18;
        r9.h();
        return;
    L18:
        return;
    L5:
        if (r6.i() == true) goto L7;
        r0 = true;
        goto L7
    }

    private final boolean KO() {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        if ((r0.flatBit & 2) == 2) goto L5;
        int r1 = r0.sex;
    L6:
        com.yy.base.logger.m.l("SecretCallController", "visibleSecretEntranceView gender:" + r1, new Object[0]);
        if (va.b.a() == true) goto L11;
        com.yy.base.logger.m.l("SecretCallController", "visibleSecretEntranceView SecretCallEntranceConfig false", new Object[0]);
        return false;
    L11:
        if (com.yy.base.utils.m.e(r0.birthday) >= 18) goto L14;
        com.yy.base.logger.m.l("SecretCallController", "visibleSecretEntranceView age:" + com.yy.base.utils.m.e(r0.birthday), new Object[0]);
        return false;
    L14:
        int r2 = d1.l("key_bbs_secret_call_visible" + com.yy.appbase.account.b.n(), 0);
        if (r2 == 1) goto L18;
        if (r2 == 2) goto L20;
        com.yy.base.logger.m.l("SecretCallController", "visibleSecretEntranceView visibleType:1", new Object[0]);
        d1.w("key_bbs_secret_call_visible" + com.yy.appbase.account.b.n(), 1);
        goto L18
    L20:
        return false;
    L18:
        this.g.ND();
        return true;
    L5:
        r1 = 2;
        goto L6
    }

    public static /* synthetic */ void tO(b r0, com.yy.hiyo.channel.secretcall.b r1, com.yy.hiyo.channel.base.service.j r2, DialogInterface r3) {
        JO(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void uO(b r0, SecretPageStatus r1, Message r2) {
        r0.yO(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.secretcall.a vO(b r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean wO(b r0, FilterRunnable r1) {
        return r0.BO(r1);
    }

    public static final /* synthetic */ void xO(b r0, SecretPageStatus r1, Message r2) {
        r0.DO(r1, r2);
    }

    private final void yO(SecretPageStatus r3, Message r4) {
        Context r0 = this.a.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        if (com.yy.appbase.permission.helper.e.z((Activity) r0) == true) goto L5;
        Context r1 = this.a.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.J((Activity) r1, new c(this, r3, r4));
        return;
    L5:
        DO(r3, r4);
    }

    private final void zO(boolean r5, SecretPageStatus r6, Message r7) {
        com.yy.base.logger.m.l("SecretCallController", "checkExistChannel inChannelMatch:" + r5 + " openMatchPage:" + r6, new Object[0]);
        c0 r0 = ServiceManagerProxy.c();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r2 = r1.T0();
    L8:
        if (r5 == true) goto L11;
        if (r2 == null) goto L11;
        HO(r2, new d(r2, this, r6, r7));
        return;
    L11:
        if (r5 == false) goto L14;
        if (r2 != null) goto L14;
        com.yy.base.logger.m.l("SecretCallController", "没在房间内 不该触发弹窗", new Object[0]);
        return;
    L14:
        if (r5 == false) goto L16;
        IO(r7);
        return;
    L16:
        yO(r6, r7);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void EO() {
        if (this.g.XK() == true) goto L5;
        xt();
        return;
    L5:
        SecretCallWindow r0 = this.d;
        if (r0 == null) goto L10;
        this.mWindowMgr.p(true, r0);
        return;
    }

    public final void HO(@NotNull com.yy.hiyo.channel.base.service.j r8, @NotNull h0 r9) {
        Intrinsics.checkNotNullParameter(r8, "channel");
        Intrinsics.checkNotNullParameter(r9, "listener");
        com.yy.base.logger.m.l("SecretCallController", "showConfirmDialog", new Object[0]);
        if (Intrinsics.c(com.yy.base.env.l.n(), "radio") == false) goto L6;
        String r10 = x0.k(R.string.tips_radio_close);
    L28:
        getDialogLinkManager().x(new f0(r10, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, r9));
        return;
    L6:
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        String r2 = null;
        if (r1 == null) goto L9;
        GameInfo r3 = r1.getGameInfoByGid(com.yy.base.env.l.n());
    L10:
        Object[] r4 = new Object[1];
        if (r3 == null) goto L14;
        String r5 = r3.getGname();
        if (r5 == null) goto L14;
    L15:
        r4[0] = r5;
        x0.l(R.string.tips_other_game_close, r4);
        if (r3 != null) goto L18;
    L20:
        Object[] r6 = new Object[1];
        y r11 = r8.x();
        if (r11 == null) goto L27;
        ChannelDetailInfo r12 = r11.a1();
        if (r12 == null) goto L27;
        ChannelInfo r13 = r12.baseInfo;
        if (r13 == null) goto L27;
        r2 = r13.name;
    L27:
        r6[0] = r2;
        r10 = x0.l(R.string.tips_exit_confirm_in_room, r6);
        goto L28
    L18:
        if (p1.G(r3.getGname()) == false) goto L20;
        r10 = x0.l(R.string.tips_other_game_close, new Object[]{r3.getGname()});
    L14:
        r5 = x0.k(R.string.default_chat_room_name);
        goto L15
    L9:
        r3 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.module.secretcall.o
    @NotNull
    public Context getContext() {
        Context r0 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "env.context");
        return r0;
    }

    @Override // com.yy.hiyo.channel.module.secretcall.o
    @Nullable
    public View getWebView() {
        SecretCallWindow r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getWebView();
    }

    @Override // com.yy.hiyo.channel.module.secretcall.o
    @Nullable
    public com.yy.framework.core.ui.dialog.frame.h hI() {
        return getDialogLinkManager();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        SecretPageStatus r1 = SecretPageStatus.NORMAL;
    L10:
        zO(false, r1, r6);
        return;
    L11:
        if (r6 != null) goto L13;
    L15:
        boolean r3 = false;
    L16:
        if (r3 == false) goto L18;
        r1 = SecretPageStatus.START_MATCH;
        goto L10
    L18:
        if (r6 != null) goto L20;
    L22:
        boolean r4 = false;
    L23:
        if (r4 == false) goto L25;
        r1 = SecretPageStatus.MATCHING;
        goto L10
    L25:
        if (r6 != null) goto L27;
    L29:
        boolean r5 = false;
    L30:
        if (r5 == false) goto L32;
        zO(true, SecretPageStatus.NONE, r6);
        return;
    L32:
        if (r6 != null) goto L34;
    L36:
        boolean r7 = false;
    L37:
        if (r7 == false) goto L39;
        xt();
        return;
    L39:
        if (r6 != null) goto L41;
    L43:
        boolean r8 = false;
    L45:
        if (r8 == true) goto L47;
        if (r6 != null) goto L64;
    L66:
        boolean r9 = false;
    L67:
        if (r9 == true) goto L69;
        if (r6 != null) goto L75;
    L77:
        boolean r10 = false;
    L78:
        if (r10 == true) goto L80;
        if (r6 != null) goto L86;
    L88:
        r0 = false;
    L89:
        if (r0 == true) goto L91;
        return;
    L91:
        if (r6.getData() != null) goto L93;
        return;
    L93:
        if (r6.getData().getBoolean("open", false) == false) goto L95;
        this.c.g();
        return;
    L95:
        this.c.b();
        return;
    L86:
        if (r6.what != com.yy.appbase.a.d.S0) goto L88;
    L80:
        if (r6.getData() != null) goto L82;
        return;
    L82:
        if (this.g.a().getWebViewOpen() == false) goto L112;
        boolean r11 = r6.getData().getBoolean("open", false);
        this.c.l(r11);
        return;
    L112:
        return;
    L75:
        if (r6.what != com.yy.appbase.a.d.R0) goto L77;
        r10 = true;
        goto L78
    L69:
        if (r6.getData() != null) goto L71;
        return;
    L71:
        if (this.g.a().getWebViewOpen() == false) goto L109;
        String r12 = r6.getData().getString("soundType", "match");
        com.yy.hiyo.channel.module.secretcall.c r13 = this.c;
        Intrinsics.checkNotNullExpressionValue(r12, "type");
        r13.h(r12);
        return;
    L109:
        return;
    L64:
        if (r6.what != com.yy.appbase.a.d.T0) goto L66;
        r9 = true;
        goto L67
    L47:
        if (r6.getData() != null) goto L49;
        return;
    L49:
        if (this.g.a().getWebViewOpen() == false) goto L101;
        boolean r14 = r6.getData().getBoolean("open", false);
        long r15 = r6.getData().getLong("targetUid", 0);
        String r16 = r6.getData().getString("sid", "");
        com.yy.hiyo.channel.secretcall.a r17 = this.g;
        Intrinsics.checkNotNullExpressionValue(r16, "sid");
        r17.KA(r14, r15, r16);
        if (r14 == false) goto L57;
        this.c.j();
        FragmentActivity r18 = getActivity();
        if (r18 == null) goto L102;
        Window r19 = r18.getWindow();
        if (r19 == null) goto L103;
        r19.addFlags(Segment.SIZE);
        return;
    L103:
        return;
    L102:
        return;
    L57:
        this.c.k();
        FragmentActivity r20 = getActivity();
        if (r20 == null) goto L105;
        Window r21 = r20.getWindow();
        if (r21 == null) goto L106;
        r21.clearFlags(Segment.SIZE);
        return;
    L106:
        return;
    L105:
        return;
    L101:
        return;
    L41:
        if (r6.what != com.yy.appbase.a.d.Q0) goto L43;
        r8 = true;
        goto L45
    L34:
        if (r6.what != com.yy.appbase.a.p.f) goto L36;
        r7 = true;
        goto L37
    L27:
        if (r6.what != com.yy.appbase.a.p.d) goto L29;
        r5 = true;
        goto L30
    L20:
        if (r6.what != com.yy.appbase.a.p.c) goto L22;
        r4 = true;
        goto L23
    L13:
        if (r6.what != com.yy.appbase.a.p.b) goto L15;
        r3 = true;
        goto L16
    L5:
        if (r6.what != com.yy.appbase.a.p.a) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.g.qN(0);
        return Boolean.valueOf(KO());
    L10:
        return null;
    L5:
        if (r3.what != com.yy.appbase.a.p.e) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.secretcall.o
    @NotNull
    public com.yy.framework.core.ui.f k2() {
        com.yy.framework.core.ui.f r0 = this.a.k2();
        Intrinsics.checkNotNullExpressionValue(r0, "env.windowManager");
        return r0;
    }

    @Override // com.yy.framework.core.b
    public boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("SecretCallController", "onWindowBackKeyEvent", new Object[0]);
        EO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r2) {
        super.onWindowHidden(r2);
        if (this.g.XK() == false) goto L6;
        this.g.Zu(true);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r2, @Nullable KeyEvent r3) {
        if (r2 != 24) goto L11;
        Intrinsics.e(r3);
        if (r3.getAction() != 0) goto L11;
        if (this.g.XK() == false) goto L11;
        this.c.g();
        return false;
    L11:
        return super.onWindowKeyEvent(r2, r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r2) {
        super.onWindowShown(r2);
        this.g.Zu(false);
        if (this.g.XK() == false) goto L7;
        SecretCallWindow r3 = this.d;
        if (r3 == null) goto L7;
        r3.Cc();
    L7:
        com.yy.hiyo.channel.module.main.game.o r4 = AO();
        if (r4 == null) goto L11;
        r4.n();
        return;
    }

    @Override // com.yy.hiyo.channel.module.secretcall.o
    public void wc() {
        SecretCallWindow r0 = this.d;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        SecretCallWindow r1 = this.d;
        if (r1 == null) goto L8;
        r1.Cc();
    L8:
        this.mWindowMgr.r(this.d, true);
    }

    @Override // com.yy.hiyo.channel.module.secretcall.o
    public void xt() {
        this.c.c();
        if (this.g.XK() == false) goto L5;
        this.g.xr();
    L5:
        SecretCallWindow r0 = this.d;
        if (r0 == null) goto L8;
        this.mWindowMgr.p(true, r0);
    L8:
        SecretCallWindow r1 = this.d;
        if (r1 == null) goto L11;
        r1.Bc();
    L11:
        this.d = null;
        FragmentActivity r2 = getActivity();
        if (r2 == null) goto L16;
        Window r3 = r2.getWindow();
        if (r3 == null) goto L16;
        r3.clearFlags(Segment.SIZE);
    L16:
        GO();
        this.g.resetData();
        com.yy.hiyo.channel.module.main.game.o r4 = this.b;
        if (r4 == null) goto L20;
        r4.o();
        return;
    }
}
