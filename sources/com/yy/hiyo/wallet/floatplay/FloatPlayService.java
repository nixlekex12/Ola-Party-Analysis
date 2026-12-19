package com.yy.hiyo.wallet.floatplay;

import android.content.Context;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.base.floatplay.PlayState;
import com.yy.hiyo.wallet.base.floatplay.StartPlayResultCode;
import com.yy.hiyo.wallet.base.revenue.moneyreport.ViewType;
import com.yy.hiyo.wallet.floatplay.game_window.GamePlayWindow;
import com.yy.hiyo.wallet.floatplay.handler.HandlerManager;
import com.yy.webservice.WebEnvSettings;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FloatPlayService extends k implements com.yy.hiyo.wallet.base.floatplay.c, f {

    @NotNull
    public static final a f = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @Nullable
    private com.yy.hiyo.wallet.floatplay.web.a c;

    @Nullable
    private GamePlayWindow d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FloatPlayType.values().length];
            r0[FloatPlayType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[FloatPlayType.Web.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class c implements com.yy.appbase.service.web.d {
        final /* synthetic */ FloatPlayService a;

        c(FloatPlayService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.d
        public void a() {
            FloatPlayService.uO(this.a);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void onRefreshComplete(String r1, String r2) {
            com.yy.appbase.service.web.c.b(this, r1, r2);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            com.yy.appbase.service.web.c.c(this, r1, r2, r3, r4);
        }
    }

    public static final class d implements g {
        final /* synthetic */ String a;
        final /* synthetic */ FloatPlayService b;
        final /* synthetic */ com.yy.hiyo.wallet.base.floatplay.d c;
        final /* synthetic */ com.yy.hiyo.wallet.base.floatplay.e d;

        d(String r1, FloatPlayService r2, com.yy.hiyo.wallet.base.floatplay.d r3, com.yy.hiyo.wallet.base.floatplay.e r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void b(com.yy.hiyo.wallet.base.floatplay.d r0, FloatPlayService r1, com.yy.hiyo.wallet.base.floatplay.e r2, com.yy.hiyo.wallet.base.floatplay.f r3) {
            c(r0, r1, r2, r3);
        }

        private static final void c(com.yy.hiyo.wallet.base.floatplay.d r1, FloatPlayService r2, com.yy.hiyo.wallet.base.floatplay.e r3, com.yy.hiyo.wallet.base.floatplay.f r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$param");
            if (r1 == null) goto L5;
            Intrinsics.checkNotNullExpressionValue(r4, "result");
            r1.a(r4);
        L5:
            Intrinsics.checkNotNullExpressionValue(r4, "result");
            FloatPlayService.vO(r2, r4, r3);
        }

        @Override // com.yy.hiyo.wallet.floatplay.g
        public void a(@NotNull StartPlayResultCode r5, @Nullable com.yy.hiyo.wallet.base.floatplay.a r6) {
            Intrinsics.checkNotNullParameter(r5, "code");
            if (r6 != null) goto L5;
            m.d("FloatPlayService", "startPlay onFinish code: %s", new Object[]{r5});
            com.yy.hiyo.wallet.base.floatplay.d r7 = this.c;
            if (r7 == null) goto L13;
            r7.a(new com.yy.hiyo.wallet.base.floatplay.f(r5, "load info fail"));
            return;
        L13:
            return;
        L5:
            if (r.e(this.a) == true) goto L7;
            r6.b().put("extend_from_h5", this.a);
        L7:
            HandlerManager r8 = FloatPlayService.tO(this.b);
            final com.yy.hiyo.wallet.base.floatplay.d r0 = this.c;
            final FloatPlayService r1 = this.b;
            final com.yy.hiyo.wallet.base.floatplay.e r2 = this.d;
            r8.p(r6, new e(r0, r1, r2));
        }
    }

    static {
        f = new a(null);
    }

    public FloatPlayService(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = kotlin.k.b(new FloatPlayService$handlerManager$2(this));
        this.b = kotlin.k.b(FloatPlayService$floatPlayListData$2.INSTANCE);
        registerMessage(com.yy.framework.core.d.SYNC_MSG_BACK_KEY_EVENT);
    }

    public static final /* synthetic */ HandlerManager tO(FloatPlayService r0) {
        return r0.xO();
    }

    public static final /* synthetic */ void uO(FloatPlayService r0) {
        r0.yO();
    }

    public static final /* synthetic */ void vO(FloatPlayService r0, com.yy.hiyo.wallet.base.floatplay.f r1, com.yy.hiyo.wallet.base.floatplay.e r2) {
        r0.zO(r1, r2);
    }

    private final FloatPlayListData wO() {
        return (FloatPlayListData) this.b.getValue();
    }

    private final HandlerManager xO() {
        return (HandlerManager) this.a.getValue();
    }

    private final void yO() {
        com.yy.hiyo.wallet.floatplay.web.a r0 = this.c;
        if (r0 == null) goto L5;
        this.mWindowMgr.t(r0);
        r0.destroy();
    L5:
        this.c = null;
    }

    private final void zO(com.yy.hiyo.wallet.base.floatplay.f r6, com.yy.hiyo.wallet.base.floatplay.e r7) {
        if (r6.a() != StartPlayResultCode.SUCCESS) goto L15;
        FloatPlayType r8 = r7.o();
        int r9 = b.a[r8.ordinal()];
        String r1 = "";
        if (r9 != 1) goto L7;
        String r10 = r7.j();
        r1 = r10;
        ViewType r11 = ViewType.TYPE_SPINACH_GAME;
        String r0 = "";
    L11:
        com.yy.hiyo.wallet.base.revenue.moneyreport.a r2 = (com.yy.hiyo.wallet.base.revenue.moneyreport.a) getServiceManager().U(com.yy.hiyo.wallet.base.revenue.moneyreport.a.class);
        if (r2 == null) goto L16;
        r2.Ne(r11, r1, r0, r7.k());
        return;
    L16:
        return;
    L7:
        if (r9 == 2) goto L9;
        r11 = ViewType.TYPE_NONE;
        r0 = "";
        goto L11
    L9:
        String r12 = r7.j();
        r0 = r12;
        r11 = ViewType.TYPE_H5_ACT;
        goto L11
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void CN(@NotNull com.yy.hiyo.wallet.base.floatplay.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        xO().f(r2);
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void Ch(@NotNull com.yy.hiyo.wallet.base.floatplay.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        xO().m(r2);
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void ID(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "playId");
        xO().q(r2);
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void P7(@Nullable t r2) {
        xO().o(r2);
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public boolean W0() {
        return xO().W0();
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    @NotNull
    public PlayState ev(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "playId");
        return xO().k(r2);
    }

    @Override // com.yy.hiyo.wallet.floatplay.f
    @NotNull
    public Context getContext() {
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        return r0;
    }

    @Override // com.yy.framework.core.b
    @NotNull
    public Object handleMessageSync(@Nullable Message r3) {
        if (r3 != null) goto L4;
    L14:
        Object r4 = super.handleMessageSync(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "super.handleMessageSync(msg)");
        return r4;
    L4:
        if (r3.what != com.yy.framework.core.d.SYNC_MSG_BACK_KEY_EVENT) goto L14;
        if (this.c == null) goto L9;
        yO();
        int r5 = 1;
    L13:
        return Integer.valueOf(r5);
    L9:
        if (xO().l() == false) goto L11;
        r5 = 2;
        goto L13
    L11:
        r5 = 0;
        goto L13
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void hg(int r2, boolean r3, @Nullable com.yy.base.callback.a<List<ActivityAction>> r4) {
        wO().n(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.floatplay.f
    public void ir(@NotNull FloatPlayType r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        if (r3 != FloatPlayType.GAME_WINDOW) goto L8;
        GamePlayWindow r4 = this.d;
        if (r4 == null) goto L9;
        this.mWindowMgr.p(false, r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.wallet.floatplay.f
    public void mI(@NotNull View r3, @NotNull com.yy.hiyo.wallet.base.floatplay.a r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (r4.l() == FloatPlayType.GAME_WINDOW) goto L5;
        this.mWindowMgr.a(r3);
        return;
    L5:
        if (this.d != null) goto L9;
        GamePlayWindow r0 = new GamePlayWindow(this.mContext, r4, this);
        this.d = r0;
        Intrinsics.e(r0);
        r0.uc(r3);
        this.mWindowMgr.r(this.d, false);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void nC(@NotNull com.yy.hiyo.wallet.base.floatplay.e r7, @Nullable com.yy.hiyo.wallet.base.floatplay.d r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r9, "ext");
        m.l("FloatPlayService", "startPlay  %s", new Object[]{r7});
        if (r7.a() == false) goto L6;
        ID(r7.j());
        return;
    L6:
        FloatPlayListData.t(wO(), r7, new d(r9, this, r8, r7), false, 4, null);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.d) == false) goto L6;
        this.d = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r1, @Nullable KeyEvent r2) {
        return super.onWindowKeyEvent(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void rc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "playId");
        xO().n(r2);
    }

    @Override // com.yy.hiyo.wallet.base.floatplay.c
    public void vr(@NotNull WebEnvSettings r3) {
        Intrinsics.checkNotNullParameter(r3, "webSettings");
        if (r.e(r3.url) == false) goto L5;
        return;
    L5:
        yO();
        com.yy.hiyo.wallet.floatplay.web.a r0 = new com.yy.hiyo.wallet.floatplay.web.a(getContext());
        this.c = r0;
        r0.U(r3, new c(this));
        this.mWindowMgr.a(r0);
    }
}
