package com.yy.hiyo.im.session.oas;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.oas.OfficialAccountsDb;
import com.yy.appbase.data.oas.OfficialAccountsMsgDb;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.base.p;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.oas.data.OasDataManager;
import com.yy.hiyo.im.session.oas.ui.OasWindow;
import com.yy.hiyo.im.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class OfficialAccountController extends com.yy.framework.core.k implements com.yy.hiyo.im.session.oas.ui.b {

    @NotNull
    public static final a i = null;

    @Nullable
    private OasDataManager a;

    @Nullable
    private List<Runnable> b;

    @Nullable
    private OasWindow c;

    @NotNull
    private final d d;

    @Nullable
    private String f;

    @Nullable
    private t<List<ChatSession<?>>> g;

    @NotNull
    private final kotlin.j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<OfficialAccountsDb> {
        final /* synthetic */ String a;
        final /* synthetic */ OfficialAccountController b;

        b(String r1, OfficialAccountController r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(OfficialAccountController r0, OfficialAccountsDb r1, List r2) {
            c(r0, r1, r2);
        }

        private static final void c(OfficialAccountController r1, OfficialAccountsDb r2, List r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullExpressionValue(r3, "msgList");
            OfficialAccountController.BO(r1, r2, r3, false);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(OfficialAccountsDb r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.d("OfficialAccountController", "fetchData onFail said: %s, errCode: %d, msg: %s", new Object[]{this.a, Integer.valueOf(r3), r4});
        }

        public void b(@Nullable final OfficialAccountsDb r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 != null) goto L5;
            com.yy.base.logger.m.d("OfficialAccountController", "fetchData onSuccess is empty said: %s", new Object[]{this.a});
            return;
        L5:
            final List<OfficialAccountsMsgDb> r5 = r3.h();
            final OfficialAccountController r0 = this.b;
            u.q(new l(r0, r3, r5));
        }
    }

    static {
        i = new a(null);
    }

    public OfficialAccountController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.d = new d();
        this.h = kotlin.k.b(new OfficialAccountController$gameOasObserver$2(this));
        if (com.yy.base.g.o == true) goto L5;
        z.i().p(com.yy.framework.core.e.h, this);
    L6:
        z.i().p(com.yy.framework.core.e.s, this);
        return;
    L5:
        FO();
        goto L6
    }

    public static final /* synthetic */ void AO(OfficialAccountController r0, List r1) {
        r0.OO(r1);
    }

    public static final /* synthetic */ void BO(OfficialAccountController r0, OfficialAccountsDb r1, List r2, boolean r3) {
        r0.UO(r1, r2, r3);
    }

    private final void CO(final com.yy.hiyo.im.session.base.data.b r4) {
        if (this.c == null) goto L5;
        u.q(new j(this, r4));
    L5:
        IO().d(r4.b());
        if (this.c == null) goto L9;
        u.X(new k(r4), 1000);
        return;
    }

    private static final void DO(com.yy.hiyo.im.session.base.data.b r3) {
        Intrinsics.checkNotNullParameter(r3, "$bean");
        z.i().l(y.b(q.i, v.a(r3.f(), r3.b().g())));
    }

    private static final void EO(OfficialAccountController r2, com.yy.hiyo.im.session.base.data.b r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$bean");
        OfficialAccountsDb r0 = r3.b();
        List<OfficialAccountsMsgDb> r4 = r3.b().h();
        Intrinsics.checkNotNullExpressionValue(r4, "bean.oasDb.readOnlyMsgs()");
        r2.UO(r0, r4, true);
    }

    private final void FO() {
        List<Runnable> r0 = this.b;
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ((Runnable) r1.next()).run();
        goto L6
    L10:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void GO(String r2) {
        this.f = r2;
        t<List<ChatSession<?>>> r3 = this.g;
        if (r3 != null) goto L9;
        t r4 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).u();
        boolean r0 = r4 instanceof t;
        t r5 = r4;
        if (r0 == true) goto L8;
        r5 = null;
    L8:
        this.g = r5;
        Intrinsics.e(r5);
        r5.k(KO());
        return;
    L9:
        Intrinsics.e(r3);
        OO(r3.f());
    }

    private final void HO(String r3) {
        IO().g(r3, new b(r3, this));
    }

    private final OasDataManager IO() {
        if (this.a != null) goto L5;
        this.a = new OasDataManager();
    L5:
        OasDataManager r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    }

    private final GameInfo JO(OfficialAccountsMsgDb r5) {
        GameInfo r1 = null;
        if (r5.h() != 1) goto L11;
        String r6 = r5.e();
        c0 r0 = this.mServiceManager;
        if (r0 == null) goto L9;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L9;
        r1 = r2.getGameInfoByGid(r6);
    L9:
        if (r1 != null) goto L11;
        com.yy.base.logger.m.d("OfficialAccountController", "getGameInfo gid: %s", new Object[]{r6});
    L11:
        return r1;
    }

    private final androidx.lifecycle.u<List<ChatSession<?>>> KO() {
        return (androidx.lifecycle.u) this.h.getValue();
    }

    private final List<Runnable> LO() {
        if (this.b != null) goto L5;
        this.b = new ArrayList();
    L5:
        List<Runnable> r0 = this.b;
        Intrinsics.e(r0);
        return r0;
    }

    private final void MO(com.yy.hiyo.im.session.oas.data.msg.a r3) {
        if ((r3 instanceof com.yy.hiyo.im.session.oas.data.msg.c) == false) goto L6;
        String r4 = ((com.yy.hiyo.im.session.oas.data.msg.c) r3).p();
    L10:
        if (TextUtils.isEmpty(r4) == false) goto L12;
        com.yy.base.logger.m.d("OfficialAccountController", "onItemClick url is empty", new Object[0]);
        return;
    L12:
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((i0) r0.U(i0.class)).nO(r4);
        return;
    L6:
        if ((r3 instanceof com.yy.hiyo.im.session.oas.data.msg.b) == false) goto L8;
        r4 = ((com.yy.hiyo.im.session.oas.data.msg.b) r3).p();
        goto L10
    L8:
        r4 = "";
        goto L10
    }

    private final void NO(String r5, com.yy.hiyo.im.session.oas.data.msg.a r6) {
        String r7 = r6.d();
        if (p1.E(r5) == false) goto L6;
        com.yy.base.logger.m.d("OfficialAccountController", "handleGame gameId is empty", new Object[0]);
        return;
    L6:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L11;
        GameInfo r2 = r1.getGameInfoByGid(r5);
    L12:
        if (r2 != null) goto L16;
        com.yy.base.logger.m.d("OfficialAccountController", "handleGame gameInfo is null, gameId: %s", new Object[]{r5});
        return;
    L16:
        if (r2.downloadInfo.isDownloading() == false) goto L18;
        r2.downloadInfo.pause();
        return;
    L18:
        Message r3 = Message.obtain();
        Bundle r4 = new Bundle();
        if (TextUtils.isEmpty(r7) == true) goto L21;
        r4.putString("extend", r7);
    L21:
        r4.putBoolean("jumpHome", false);
        r3.setData(r4);
        r3.obj = r5;
        com.yy.hiyo.gamelist.base.service.a r8 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r8 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.MessageBody.MSG);
        r8.vL(r3);
        return;
    L26:
        return;
    L11:
        r2 = null;
        goto L12
    }

    private final void OO(List<? extends ChatSession<?>> r7) {
        String r0 = this.f;
        if (TextUtils.isEmpty(r0) == true) goto L32;
        if (r7 == null) goto L55;
        Iterator<T> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L56;
        ChatSession r1 = (ChatSession) r8.next();
        if ((r1 instanceof com.yy.hiyo.im.session.model.q) == true) goto L11;
        if ((r1 instanceof com.yy.hiyo.im.session.model.v) == false) goto L8;
        ImMessageDBBean r2 = ((com.yy.hiyo.im.session.model.v) r1).q();
        if (r2 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r2, "lastMessage");
        if (r2.getJumpType() != 2) goto L8;
        if (p1.k(r2.getReserve1(), r0) == false) goto L8;
        com.yy.hiyo.im.session.oas.a r3 = com.yy.hiyo.im.session.oas.a.g.a(r2);
        if (r3 == null) goto L8;
    L19:
        TO(r3);
        this.f = null;
        return;
    L11:
        ImMessageDBBean r4 = ((com.yy.hiyo.im.session.model.q) r1).q();
        if (r4 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r4, "lastMessage");
        if (r4.getJumpType() != 2) goto L8;
        if (p1.k(r4.getReserve1(), r0) == false) goto L8;
        r3 = com.yy.hiyo.im.session.oas.a.g.b(r4);
        if (r3 == null) goto L8;
    L56:
        return;
    L55:
        return;
    }

    private final void PO(com.yy.hiyo.im.session.oas.data.msg.a r6) {
        String r0 = r6.d();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r1.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByGid(r6.c());
    L9:
        if ((r6 instanceof com.yy.hiyo.im.session.oas.data.msg.c) == false) goto L12;
        String r7 = ((com.yy.hiyo.im.session.oas.data.msg.c) r6).p();
    L15:
        boolean r4 = true;
        if (r3 == null) goto L22;
        GameDownloadInfo r5 = r3.downloadInfo;
        if (r5 == null) goto L22;
        if (r5.isDownloading() != true) goto L22;
    L23:
        if (r4 == false) goto L29;
        if (r3 == null) goto L35;
        GameDownloadInfo r8 = r3.downloadInfo;
        if (r8 == null) goto L36;
        r8.pause();
        return;
    L36:
        return;
    L35:
        return;
    L29:
        if (TextUtils.isEmpty(r7) == false) goto L31;
    L33:
        c0 r9 = ServiceManagerProxy.d();
        Intrinsics.e(r9);
        ((i0) r9.U(i0.class)).nO(r7);
        return;
    L31:
        if (TextUtils.isEmpty(r0) == true) goto L33;
        r7 = r7 + "&extend=" + r0;
    L22:
        r4 = false;
        goto L23
    L12:
        if ((r6 instanceof com.yy.hiyo.im.session.oas.data.msg.b) == false) goto L14;
        r7 = ((com.yy.hiyo.im.session.oas.data.msg.b) r6).p();
        goto L15
    L14:
        r7 = "";
    L7:
        r3 = null;
        goto L9
    }

    private static final void QO(OfficialAccountController r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Object r3 = r2.obj;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        r1.XO((String) r3);
    }

    private static final void RO(OfficialAccountController r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Object r3 = r2.obj;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        r1.GO((String) r3);
    }

    private static final void SO(OfficialAccountController r1, com.yy.hiyo.im.session.base.data.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$bean");
        r1.CO(r2);
    }

    private final void TO(com.yy.hiyo.im.session.oas.a r4) {
        if (this.c == null) goto L5;
        return;
    L5:
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        OasWindow r0 = new OasWindow(r1, r4, this.d, this);
        this.c = r0;
        this.mWindowMgr.r(r0, true);
        HO(r4.h());
    }

    private final void UO(OfficialAccountsDb r8, List<? extends OfficialAccountsMsgDb> r9, boolean r10) {
        final ArrayList r11 = new ArrayList();
        Iterator r12 = new CopyOnWriteArrayList(r9).iterator();
        com.yy.hiyo.im.session.oas.data.msg.a r0 = null;
    L3:
        boolean r2 = true;
        if (r12.hasNext() == false) goto L15;
        OfficialAccountsMsgDb r1 = (OfficialAccountsMsgDb) r12.next();
        d r3 = this.d;
        int r4 = r1.d();
        String r5 = r1.g();
        Intrinsics.checkNotNullExpressionValue(r5, "msg.payload");
        com.yy.hiyo.im.session.oas.data.msg.a r6 = r3.b(r4, r5);
        if (r6 == null) goto L3;
        String r7 = r1.c();
        Intrinsics.checkNotNullExpressionValue(r7, "msg.msgId");
        r6.i(r7);
        String r13 = r1.e();
        Intrinsics.checkNotNullExpressionValue(r13, "msg.ownerId");
        r6.j(r13);
        r6.l(r1.h());
        r6.n(r1.j());
        String r14 = r1.f();
        Intrinsics.checkNotNullExpressionValue(r14, "msg.param");
        r6.k(r14);
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.MessageBody.MSG);
        r6.h(JO(r1));
        if (r0 != null) goto L10;
    L13:
        r6.m(r2);
        r11.add(r6);
        r0 = r6;
        goto L3
    L10:
        if ((r6.g() - r0.g()) > 60000) goto L13;
        r2 = false;
        goto L13
    L15:
        if ((!r11.isEmpty()) == false) goto L25;
        if (r10 == false) goto L18;
        u.W(new h(this, r11));
        return;
    L18:
        u.U(new i(this, r11));
        return;
    }

    private static final void VO(OfficialAccountController r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$dataList");
        OasWindow r3 = r1.c;
        if (r3 == null) goto L6;
        r3.xc(r2);
        return;
    }

    private static final void WO(OfficialAccountController r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$dataList");
        OasWindow r3 = r1.c;
        if (r3 == null) goto L6;
        r3.setData(r2);
        return;
    }

    private final void XO(String r2) {
        IO().j(r2);
    }

    public static /* synthetic */ void tO(com.yy.hiyo.im.session.base.data.b r0) {
        DO(r0);
    }

    public static /* synthetic */ void uO(OfficialAccountController r0, Message r1) {
        QO(r0, r1);
    }

    public static /* synthetic */ void vO(OfficialAccountController r0, List r1) {
        WO(r0, r1);
    }

    public static /* synthetic */ void wO(OfficialAccountController r0, Message r1) {
        RO(r0, r1);
    }

    public static /* synthetic */ void xO(OfficialAccountController r0, com.yy.hiyo.im.session.base.data.b r1) {
        EO(r0, r1);
    }

    public static /* synthetic */ void yO(OfficialAccountController r0, com.yy.hiyo.im.session.base.data.b r1) {
        SO(r0, r1);
    }

    public static /* synthetic */ void zO(OfficialAccountController r0, List r1) {
        VO(r0, r1);
    }

    @Override // com.yy.hiyo.im.session.oas.ui.b
    public void EI(@NotNull com.yy.hiyo.im.session.oas.a r14, @NotNull com.yy.hiyo.im.session.oas.data.msg.a r15) {
        Intrinsics.checkNotNullParameter(r14, "config");
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.MessageBody.MSG);
        int r0 = r15.e();
        if (r0 == 1) goto L9;
        if (r0 == 2) goto L8;
        if (r0 == 3) goto L7;
        com.yy.base.logger.m.d("OfficialAccountController", "onItemClick unknown type: %d", new Object[]{Integer.valueOf(r14.g())});
    L10:
        p r5 = p.a;
        if (r15.e() != 3) goto L13;
        String r1 = r14.h();
    L14:
        String r6 = r1;
        String r7 = r15.b();
        String r8 = "" + r15.e();
        if (r14.c() != 2) goto L17;
        boolean r9 = true;
    L18:
        r5.d(r6, r7, r8, r9, 3, 1, 0);
        return;
    L17:
        r9 = false;
        goto L18
    L13:
        r1 = r14.f();
        goto L14
    L7:
        PO(r15);
        goto L10
    L8:
        MO(r15);
        goto L10
    L9:
        NO(r15.c(), r15);
        goto L10
    }

    @Override // com.yy.hiyo.im.session.oas.ui.b
    public void Sk(@NotNull com.yy.hiyo.im.session.oas.a r10, @NotNull com.yy.hiyo.im.session.oas.data.msg.a r11) {
        Intrinsics.checkNotNullParameter(r10, "config");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
        p r1 = p.a;
        if (r11.e() != 3) goto L5;
        String r0 = r10.h();
    L6:
        String r2 = r0;
        String r3 = r11.b();
        String r4 = "" + r11.e();
        if (r10.c() != 2) goto L9;
        boolean r5 = true;
    L10:
        r1.e(r2, r3, r4, r5, 3, 1, 0);
        return;
    L9:
        r5 = false;
        goto L10
    L5:
        r0 = r10.f();
        goto L6
    }

    @Override // com.yy.hiyo.im.session.oas.ui.b
    public void f() {
        OasWindow r0 = this.c;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.hiyo.im.session.oas.ui.b
    public boolean gd(@NotNull com.yy.hiyo.im.session.oas.a r2, @NotNull com.yy.hiyo.im.session.oas.data.msg.a r3) {
        Intrinsics.checkNotNullParameter(r2, "config");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        return false;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable final Message r4) {
        super.handleMessage(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        int r0 = r4.what;
        if (r0 != com.yy.hiyo.im.m.n) goto L16;
        if ((r4.obj instanceof String) == true) goto L11;
        return;
    L11:
        if (com.yy.base.g.o == false) goto L13;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");
        XO((String) r5);
        return;
    L13:
        List<Runnable> r1 = LO();
        Runnable r2 = new f(this, r4);
    L14:
        r1.add(r2);
        return;
    L16:
        if (r0 != com.yy.hiyo.im.m.o) goto L23;
        Object r6 = r4.obj;
        if ((r6 instanceof com.yy.hiyo.im.session.oas.a) == true) goto L21;
        com.yy.base.logger.m.d("OfficialAccountController", "open official account window fail with empty param", new Object[0]);
        return;
    L21:
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.im.session.oas.AosConfig");
        TO((com.yy.hiyo.im.session.oas.a) r6);
        return;
    L23:
        if (r0 == com.yy.hiyo.im.m.p) goto L25;
        return;
    L25:
        if ((r4.obj instanceof String) == true) goto L28;
        return;
    L28:
        if (com.yy.base.g.o == false) goto L30;
        Object r7 = r4.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");
        GO((String) r7);
        return;
    L30:
        r1 = LO();
        r2 = new g(this, r4);
        goto L14
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.NOTIFICATION);
        super.notify(r5);
        int r0 = r5.a;
        if (r0 != q.q) goto L11;
        Object r6 = r5.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.im.session.base.data.ImOasSessionBean");
        final com.yy.hiyo.im.session.base.data.b r7 = (com.yy.hiyo.im.session.base.data.b) r6;
        if (r7.b().c() == 2) goto L7;
        return;
    L7:
        if (com.yy.base.g.o == false) goto L9;
        CO(r7);
        return;
    L9:
        LO().add(new e(this, r7));
        return;
    L11:
        if (r0 == com.yy.framework.core.e.s) goto L13;
        return;
    L13:
        if (com.yy.appbase.account.b.n() > 0) goto L20;
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.c) == false) goto L5;
        this.c = null;
    L5:
        com.yy.framework.core.ui.dialog.frame.h r3 = this.mDialogLinkManager;
        if (r3 != null) goto L8;
    L10:
        this.f = null;
        t<List<ChatSession<?>>> r4 = this.g;
        if (r4 == null) goto L14;
        r4.o(KO());
        return;
    L14:
        return;
    L8:
        if (r3.m() == false) goto L10;
        this.mDialogLinkManager.a();
        goto L10
    }
}
