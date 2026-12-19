package com.yy.im.chatim.ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.banned.BannedDialog;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import com.yy.hiyo.im.q;
import com.yy.hiyo.mvp.base.r;
import com.yy.im.chatim.IMContext;
import com.yy.im.controller.ImOufOfLineManager;
import com.yy.im.module.room.refactor.ImClickEventHandler;
import com.yy.im.module.room.refactor.game.IMGameVM;
import com.yy.im.module.room.refactor.viewmodel.ImGiftVM;
import com.yy.im.module.room.refactor.viewmodel.ImGuideVM;
import com.yy.im.module.room.refactor.viewmodel.ImInputVM;
import com.yy.im.module.room.refactor.viewmodel.top.ImTopBarVM;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImPageController extends r implements com.yy.im.chatim.ui.c {

    @NotNull
    public static final a k = null;

    @Nullable
    private IMContext b;

    @Nullable
    private com.yy.im.chatim.b c;

    @NotNull
    private final j d;
    private long f;

    @Nullable
    private MsgWindow g;

    @NotNull
    private final j h;
    private boolean i;

    @Nullable
    private MsgWindow j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.im.chatim.ui.c {
        final /* synthetic */ ImPageController a;
        final /* synthetic */ com.yy.appbase.ui.panel.b b;

        b(ImPageController r1, com.yy.appbase.ui.panel.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.im.chatim.ui.c
        public boolean Nz() {
            return false;
        }

        @Override // com.yy.im.chatim.ui.c
        public void k1(int r2) {
            this.b.k1(r2);
        }

        @Override // com.yy.im.chatim.ui.c
        public void lq(boolean r1) {
            MsgWindow r2 = ImPageController.BO(this.a);
            if (r2 == null) goto L5;
            Boolean r3 = Boolean.valueOf(r2.Y6());
        L7:
            if (com.yy.appbase.extension.a.a(r3) == true) goto L10;
            this.b.a8();
            return;
        L10:
            return;
        L5:
            r3 = null;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Function0 a;

        public c(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    static {
        k = new a(null);
    }

    public ImPageController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "ev");
        super(r2);
        this.d = k.b(ImPageController$mImLifeEventDispatcher$2.INSTANCE);
        this.h = k.b(new ImPageController$mDialogLinkManager$2(this));
        EmojiManager.INSTANCE.init();
        com.yy.im.module.room.f.a.k();
        z r3 = z.i();
        r3.p(com.yy.framework.core.e.r, this);
        r3.p(com.yy.framework.core.e.e, this);
        registerMessage(com.yy.hiyo.im.m.r);
        registerMessage(com.yy.im.msg.a.N);
        registerMessage(com.yy.framework.core.d.IM_FAST_INPUT_SHOW_FROM_MORE_GAME);
        registerMessage(com.yy.framework.core.d.OPEN_IM_GIFT_PANEL);
        registerMessage(com.yy.im.msg.a.H);
        registerMessage(com.yy.im.msg.a.I);
        registerMessage(com.yy.framework.core.d.ENTER_VOICE_ROOM_CLOSE_IM_MIC);
    }

    public static final /* synthetic */ com.yy.im.chatim.b AO(ImPageController r0) {
        return r0.c;
    }

    public static final /* synthetic */ MsgWindow BO(ImPageController r0) {
        return r0.j;
    }

    public static final /* synthetic */ MsgWindow CO(ImPageController r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f DO(ImPageController r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ void EO(ImPageController r0, MsgWindow r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void FO(ImPageController r0, MsgWindow r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void GO(ImPageController r0, Bundle r1) {
        r0.RO(r1);
    }

    private final IPanelView HO(Bundle r8, com.yy.appbase.ui.panel.b r9) {
        b r3 = new b(this, r9);
        com.yy.im.module.room.lifecycle.a r4 = IO();
        h r5 = getDialogLinkManager();
        Intrinsics.checkNotNullExpressionValue(r5, "dialogLinkManager");
        IMContext r10 = new com.yy.im.chatim.b(this, r8, r3, r4, r5).a();
        long r0 = r10.Q().p();
        if (this.g != null) goto L5;
    L8:
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).kr(r0);
        MsgWindow r1 = new MsgWindow(r10, this);
        r1.setController(r9);
        this.j = r1;
        r1.setOnDetach(new ImPageController$getImPanelView$1$1(this));
        return r1;
    L5:
        if (this.f != r0) goto L8;
        return null;
    }

    private final com.yy.im.module.room.lifecycle.a IO() {
        return (com.yy.im.module.room.lifecycle.a) this.d.getValue();
    }

    private final void JO(boolean r3) {
        if (this.g != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(this.mWindowMgr.f(), this.g) == false) goto L15;
        if (r3 == false) goto L10;
        com.yy.im.chatim.b r4 = this.c;
        if (r4 == null) goto L16;
        r4.h();
        return;
    L16:
        return;
    L10:
        com.yy.im.chatim.b r5 = this.c;
        if (r5 == null) goto L18;
        r5.g();
        return;
    L18:
        return;
    }

    private static final void KO(ImPageController r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$msg");
        r1.LO(r2);
    }

    private final void LO(Message r3) {
        boolean r0 = g.a;
        int r1 = r3.what;
        if (r1 != com.yy.framework.core.d.IM_ROOM_SHOW) goto L6;
        PO(r3.getData());
        return;
    L6:
        if (r1 != com.yy.im.msg.a.H) goto L13;
        IMContext r2 = this.b;
        if (r2 == null) goto L28;
        IMGameVM r4 = r2.p();
        if (r4 == null) goto L29;
        r4.Qf(r3);
        return;
    L29:
        return;
    L28:
        return;
    L13:
        if (r1 != com.yy.im.msg.a.I) goto L20;
        IMContext r5 = this.b;
        if (r5 == null) goto L31;
        IMGameVM r6 = r5.p();
        if (r6 == null) goto L32;
        r6.Bf(r3);
        return;
    L32:
        return;
    L31:
        return;
    L20:
        if (r1 != com.yy.framework.core.d.ENTER_VOICE_ROOM_CLOSE_IM_MIC) goto L34;
        IMContext r7 = this.b;
        if (r7 == null) goto L35;
        ImTopBarVM r8 = r7.G();
        if (r8 == null) goto L36;
        r8.Wf();
        return;
    L36:
        return;
    L35:
        return;
    }

    private final void MO(Function0<Unit> r4) {
        MsgWindow r0 = this.j;
        if (r0 == null) goto L9;
        if (r0 == null) goto L8;
        com.yy.appbase.ui.panel.b r1 = r0.getController();
        if (r1 == null) goto L8;
        r1.j();
    L8:
        u.X(new c(r4), 300);
        return;
    L9:
        r4.invoke();
    }

    private final boolean NO() {
        IMContext r0 = this.b;
        boolean r1 = false;
        if (r0 == null) goto L9;
        ImInputVM r2 = r0.y();
        if (r2 == null) goto L9;
        if (r2.vf() != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L12;
        return true;
    L12:
        IMContext r4 = this.b;
        if (r4 == null) goto L19;
        ImGiftVM r5 = r4.v();
        if (r5 == null) goto L19;
        if (r5.Cf() != true) goto L19;
        r1 = true;
    L19:
        if (r1 == false) goto L21;
        return true;
    L21:
        IMContext r6 = this.b;
        if (r6 == null) goto L26;
        ImClickEventHandler r7 = r6.u();
        if (r7 == null) goto L26;
        r7.G0();
    L26:
        IMContext r8 = this.b;
        if (r8 == null) goto L31;
        ImTopBarVM r9 = r8.G();
        if (r9 == null) goto L31;
        r9.tf();
    L31:
        return true;
    L9:
        r3 = false;
        goto L10
    }

    private static final void OO(AbstractWindow r1, ImPageController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L6;
        r2.mWindowMgr.p(false, r1);
        return;
    }

    private final void PO(final Bundle r7) {
        if (this.g == null) goto L15;
        IMContext r0 = this.b;
        if (r0 == null) goto L11;
        com.yy.im.chatim.data.a r1 = r0.Q();
        if (r1 == null) goto L11;
        if (r1.p() != com.yy.im.chatim.data.a.f1010J.a(r7).p()) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L15;
        com.yy.base.logger.m.w("IMPageController", "openImPage curPage showing return", new Object[0]);
        this.mWindowMgr.r(this.g, false);
        return;
    L11:
        r2 = false;
    L15:
        MO(new ImPageController$openImPage$1(this, r7));
    }

    private final void QO(String r15) {
        if (r15 != null) goto L12;
        return;
    L12:
        JSONObject r1 = new JSONObject(r15);     // Catch: Exception -> L9
        if (r1.has(CrashHianalyticsData.TIME) == false) goto L14;
        long r7 = r1.optInt(CrashHianalyticsData.TIME);     // Catch: Exception -> L9
        Context r2 = this.mContext;     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");     // Catch: Exception -> L9
        String r3 = x0.k(R.string.tips_im_baned);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_im_baned)");     // Catch: Exception -> L9
        String r4 = x0.k(R.string.tips_im_baned_tittle);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_im_baned_tittle)");     // Catch: Exception -> L9
        BannedDialog r16 = new BannedDialog(r2, r3, r4, "", 0, r7, 2, false, null, 384, null);     // Catch: Exception -> L9
        r16.W(8);     // Catch: Exception -> L9
        r16.show();     // Catch: Exception -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.d("AbsSendMsgAdapter", "reason :%s", new Object[]{e.toString()});
    }

    private final void RO(Bundle r8) {
        com.yy.im.module.room.lifecycle.a r4 = IO();
        h r5 = getDialogLinkManager();
        Intrinsics.checkNotNullExpressionValue(r5, "dialogLinkManager");
        com.yy.im.chatim.b r6 = new com.yy.im.chatim.b(this, r8, this, r4, r5);
        this.c = r6;
        IMContext r9 = r6.a();
        this.b = r9;
        if (r9 == null) goto L7;
        com.yy.im.chatim.data.a r10 = r9.Q();
        if (r10 == null) goto L7;
        long r0 = r10.p();
    L8:
        this.f = r0;
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).kr(this.f);
        return;
    L7:
        r0 = 0;
        goto L8
    }

    public static /* synthetic */ void xO(ImPageController r0, Message r1) {
        KO(r0, r1);
    }

    public static /* synthetic */ void yO(AbstractWindow r0, ImPageController r1) {
        OO(r0, r1);
    }

    public static final /* synthetic */ IMContext zO(ImPageController r0) {
        return r0.b;
    }

    @Override // com.yy.im.chatim.ui.c
    public boolean Nz() {
        View r0 = onGetViewBehind(this.g);
        if ((r0 instanceof AbstractWindow) == true) goto L5;
        return false;
    L5:
        return com.yy.appbase.constant.b.c(((AbstractWindow) r0).getName());
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void beforeWindowHide(@Nullable AbstractWindow r1) {
        super.beforeWindowHide(r1);
        com.yy.im.chatim.b r2 = this.c;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        int r0 = r3.what;
        if (r0 != com.yy.im.msg.a.N) goto L13;
        IMContext r4 = this.b;
        if (r4 == null) goto L39;
        ImGuideVM r5 = r4.w();
        if (r5 == null) goto L40;
        r5.pf();
        return;
    L40:
        return;
    L39:
        return;
    L13:
        if (r0 != com.yy.framework.core.d.IM_ROOM_HIDE) goto L18;
        MsgWindow r6 = this.g;
        if (r6 == null) goto L42;
        this.mWindowMgr.p(true, r6);
        return;
    L42:
        return;
    L18:
        if (r0 != com.yy.hiyo.im.m.r) goto L25;
        IMContext r1 = this.b;
        if (r1 == null) goto L44;
        IMGameVM r2 = r1.p();
        if (r2 == null) goto L45;
        r2.Wf(r3);
        return;
    L45:
        return;
    L44:
        return;
    L25:
        if (r0 != com.yy.framework.core.d.SHOW_BANNED_DIALOG) goto L30;
        Object r7 = r3.obj;
        if ((r7 instanceof String) == false) goto L47;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");
        QO((String) r7);
        return;
    L47:
        return;
    L30:
        if (r0 != com.yy.framework.core.d.OPEN_IM_GIFT_PANEL) goto L49;
        com.yy.im.chatim.b r8 = this.c;
        if (r8 == null) goto L50;
        IMContext r9 = r8.a();
        if (r9 == null) goto L51;
        ImGiftVM r10 = r9.v();
        if (r10 == null) goto L52;
        r10.j0();
        return;
    L52:
        return;
    L51:
        return;
    L50:
        return;
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@NotNull final Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        boolean r0 = g.a;
        if (r3.what != com.yy.im.msg.a.P) goto L7;
        Bundle r1 = r3.getData();
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.ui.panel.IPanelController");
        return HO(r1, (com.yy.appbase.ui.panel.b) r4);
    L7:
        if (u.O() == false) goto L9;
        LO(r3);
    L11:
        return super.handleMessageSync(r3);
    L9:
        u.W(new d(this, r3));
        goto L11
    }

    @Override // com.yy.im.chatim.ui.c
    public void k1(int r1) {
        com.yy.im.chatim.ui.c.a.b(this, r1);
    }

    @Override // com.yy.im.chatim.ui.c
    public void lq(boolean r3) {
        com.yy.im.chatim.b r0 = this.c;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        ImOufOfLineManager.INSTANCE.onRoomExit();
        if (this.g == null) goto L10;
        if (r3 == false) goto L11;
        z.i().l(y.a(com.yy.appbase.notify.a.D0));
        this.mWindowMgr.p(true, this.g);
        this.g = null;
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        super.notify(r5);
        if (r5 != null) goto L5;
        return;
    L5:
        int r0 = r5.a;
        if (r0 != q.j) goto L14;
        Object r6 = r5.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.appbase.im.GameMessageModel");
        GameMessageModel r7 = (GameMessageModel) r6;
        if (((i) getServiceManager().U(i.class)).getGameInfoByGid(r7.getGameId()) != null) goto L10;
        return;
    L10:
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r7.getFromUserId());
        r1.putSerializable("bundle_im_join_game", r7);
        Message r8 = Message.obtain();
        r8.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r8.setData(r1);
        v.r().n(r8);
        if (this.i == true) goto L28;
        ((com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class)).tn();
        this.i = true;
        return;
    L28:
        return;
    L14:
        if (r0 != com.yy.framework.core.e.r) goto L25;
        IMContext r9 = this.b;
        if (r9 == null) goto L20;
        ImTopBarVM r10 = r9.G();
        if (r10 == null) goto L20;
        r10.sf();
    L20:
        MsgWindow r11 = this.g;
        if (r11 == null) goto L23;
        this.mWindowMgr.p(false, r11);
        this.g = null;
    L23:
        this.i = false;
        ImRecommendGameInfoManager.INSTANCE.clearImTargetUidRecommendGameData();
        return;
    L25:
        if (r0 != com.yy.framework.core.e.e) goto L31;
        Object r12 = r5.b;
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.Boolean");
        JO(((Boolean) r12).booleanValue());
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r1) {
        super.onWindowAttach(r1);
        com.yy.im.chatim.b r2 = this.c;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        return NO();
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        super.onWindowDetach(r4);
        com.yy.im.chatim.b r0 = this.c;
        if (r0 == null) goto L6;
        r0.f();
    L6:
        if (r4 != this.g) goto L8;
        this.g = null;
    L8:
        this.b = null;
        this.c = null;
        this.f = 0;
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).kr(0);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r4) {
        super.onWindowHidden(r4);
        com.yy.im.chatim.b r5 = this.c;
        if (r5 == null) goto L5;
        r5.g();
    L5:
        IMContext r6 = this.b;
        boolean r0 = true;
        if (r6 == null) goto L12;
        IMGameVM r7 = r6.p();
        if (r7 == null) goto L12;
        if (r7.yf() != true) goto L12;
    L13:
        if (r0 == false) goto L21;
        final MsgWindow r8 = this.g;
        IMGameVM r1 = null;
        this.g = null;
        u.W(new e(r8, this));
        IMContext r9 = this.b;
        if (r9 == null) goto L17;
        r1 = r9.p();
    L17:
        if (r1 == null) goto L22;
        r1.pg(false);
        return;
    L22:
        return;
    L21:
        return;
    L12:
        r0 = false;
        goto L13
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        com.yy.im.chatim.b r2 = this.c;
        if (r2 == null) goto L6;
        r2.h();
        return;
    }
}
