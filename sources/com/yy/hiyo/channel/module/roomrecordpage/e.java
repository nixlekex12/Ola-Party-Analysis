package com.yy.hiyo.channel.module.roomrecordpage;

import android.os.Message;
import android.view.View;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.utils.ChannelStatsHelper;
import com.yy.hiyo.channel.y2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e implements y2, DefaultWindow.a, com.yy.hiyo.game.service.protocol.c {

    @NotNull
    private final String a;
    private final long b;
    private boolean c;

    @NotNull
    private String d;
    private boolean f;
    private final long g;
    private boolean h;
    private boolean i;

    public static final class a implements com.yy.appbase.notify.c {
        a() {
        }

        @Override // com.yy.appbase.notify.c
        public void F2() {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "friends_in_room_push_click");
            Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID…ends_in_room_push_click\")");
            com.yy.appbase.extensions.e.b(r0);
        }

        @Override // com.yy.appbase.notify.c
        public void OD(@Nullable View r1) {
            com.yy.appbase.notify.c.a.e(this, r1);
        }

        @Override // com.yy.appbase.notify.c
        public void Qd(@Nullable View r1) {
            com.yy.appbase.notify.c.a.f(this, r1);
        }

        @Override // com.yy.appbase.notify.c
        public void Y() {
            com.yy.appbase.notify.c.a.d(this);
        }

        @Override // com.yy.appbase.notify.c
        public void tk(@Nullable View r1) {
            com.yy.appbase.notify.c.a.c(this, r1);
        }

        @Override // com.yy.appbase.notify.c
        public void u9(@Nullable View r1, boolean r2, boolean r3) {
            com.yy.appbase.notify.c.a.b(this, r1, r2, r3);
        }

        @Override // com.yy.appbase.notify.c
        public void wf(boolean r1) {
            com.yy.appbase.notify.c.a.a(this, r1);
        }
    }

    public static final class b implements com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.h> {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            m.l(e.y(this.a), "reminder onFailure: ", new Object[0]);
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.h r5) {
            String r0 = e.y(this.a);
            StringBuilder r1 = new StringBuilder();
            r1.append("reminder onSuccess: ");
            if (r5 == null) goto L7;
            List<com.yy.hiyo.channel.module.recommend.base.bean.i> r2 = r5.a();
            if (r2 == null) goto L7;
            Integer r3 = Integer.valueOf(r2.size());
        L8:
            r1.append(r3);
            int r4 = 0;
            m.l(r0, r1.toString(), new Object[0]);
            if (r5 == null) goto L13;
            List<com.yy.hiyo.channel.module.recommend.base.bean.i> r6 = r5.a();
            if (r6 == null) goto L13;
            r4 = r6.size();
        L13:
            if (r4 <= 0) goto L16;
            e r7 = this.a;
            Intrinsics.e(r5);
            e.z(r7, r5.a());
            return;
        L16:
            return;
        L7:
            r3 = null;
            goto L8
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.base.bean.h r1) {
            b(r1);
        }
    }

    public e() {
        this.a = "ReminderRoomMonitorService";
        this.b = 120000;
        this.d = "HomePageNew";
        this.g = System.currentTimeMillis();
        u.X(new com.yy.hiyo.channel.module.roomrecordpage.a(this), 120000);
    }

    private final boolean A(String r2) {
        return Intrinsics.c(com.yy.appbase.constant.b.b(this.d), r2);
    }

    private static final void C(e r1, com.yy.hiyo.game.service.f r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.registerGameLifecycle(r1);
    }

    private static final void D(e r0, com.yy.hiyo.newhome.v5.d r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i = true;
    }

    private final void E(DefaultWindow r2) {
        if (r2 == null) goto L23;
        String r3 = r2.getName();
        if (r3 != null) goto L6;
    L20:
        boolean r4 = false;
    L21:
        this.f = r4;
        return;
    L6:
        switch(r3.hashCode()) {
            case -1716216113: goto L18;
            case -1677373641: goto L15;
            case -869864672: goto L12;
            case 2211858: goto L9;
            default: goto L20;
        };
    L9:
        if (r3.equals("Game") == false) goto L20;
    L19:
        r4 = true;
        goto L21
    L12:
        if (r3.equals("GameCoinsWindow") == true) goto L19;
    L15:
        if (r3.equals("MatchGame") == true) goto L19;
    L18:
        if (r3.equals("GameResult") == false) goto L20;
    }

    private final void H(final List<com.yy.hiyo.channel.module.recommend.base.bean.i> r2) {
        u.q(new d(r2, this));
    }

    private static final void J(List r5, e r6) {
        Intrinsics.checkNotNullParameter(r5, "$items");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(((com.yy.hiyo.channel.module.recommend.base.bean.i) r5.get(0)).f());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(\n            …erInfo(items[0].ownerUid)");
        String r7 = x0.l(R.string.reminder_notify_toast_title, new Object[]{r0.nick, Integer.valueOf(r5.size())});
        NotifyPushToastInfo r2 = new NotifyPushToastInfo();
        r2.setPriority(1);
        r2.setJumpType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r2.setPushType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r2.setJumpUri(com.yy.base.env.a.a() + "channel/roomRecordPage");
        r2.setImgUrl(r0.avatar);
        r2.setPushTittle(r7);
        r2.setButtonText(x0.k(R.string.reminder_notify_toast_btn));
        r2.setOnPushLayoutListener(new a());
        Message r8 = Message.obtain();
        r8.what = com.yy.framework.core.d.SHOW_MESSAGE_TOAST;
        r8.obj = r2;
        v.r().v(r8);
        r6.h = true;
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "friends_in_room_push_show");
        Intrinsics.checkNotNullExpressionValue(r9, "buildHiidoEvent(EVENT_ID…iends_in_room_push_show\")");
        com.yy.appbase.extensions.e.b(r9);
    }

    private final void K() {
        if (this.i == true) goto L7;
        m.l(this.a, "showToast: home not init", new Object[0]);
        return;
    L7:
        if (this.h == false) goto L11;
        m.l(this.a, "showToast: is show", new Object[0]);
        return;
    L11:
        if ((System.currentTimeMillis() - this.g) >= this.b) goto L14;
        m.l(this.a, "showToast: not fill 2 min", new Object[0]);
        return;
    L14:
        m.l(this.a, "checkCurrentPageCanShow: " + com.yy.appbase.constant.b.b(this.d), new Object[0]);
        if (A("HomePageNew#Play") == true) goto L24;
        if (A("HomePageNew#Disccover") == true) goto L24;
        if (A("HomePageNew#Chat") == true) goto L24;
        m.l(this.a, "showToast: not is home", new Object[0]);
        return;
    L24:
        if (ChannelStatsHelper.a.f() == false) goto L28;
        m.l(this.a, "showToast: not entered room/live", new Object[0]);
        return;
    L28:
        if (this.c == false) goto L32;
        m.l(this.a, "showToast: entered reminder page", new Object[0]);
        return;
    L32:
        if (this.f == false) goto L35;
        m.l(this.a, "showToast: in game", new Object[0]);
        return;
    L35:
        ((com.yy.hiyo.channel.module.recommend.base.f) ServiceManagerProxy.c().U(com.yy.hiyo.channel.module.recommend.base.f.class)).wa().b(new b(this), false);
    }

    public static /* synthetic */ void s(e r0) {
        x(r0);
    }

    public static /* synthetic */ void t(e r0, com.yy.hiyo.game.service.f r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void u(e r0, com.yy.hiyo.newhome.v5.d r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void v(List r0, e r1) {
        J(r0, r1);
    }

    private static final void x(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.K();
    }

    public static final /* synthetic */ String y(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ void z(e r0, List r1) {
        r0.H(r1);
    }

    @Override // com.yy.hiyo.channel.y2
    public void G7() {
        DefaultWindow.addGlobalMonitor(this);
        ServiceManagerProxy.c().d(com.yy.hiyo.game.service.f.class, new com.yy.hiyo.channel.module.roomrecordpage.b(this));
        ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.d.class, new c(this));
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void b(AbstractWindow r1) {
        q.c(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void c(AbstractWindow r1) {
        q.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public void d(boolean r1, int r2, int r3, int r4, int r5) {
        q.g(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void e(@Nullable DefaultWindow r5) {
        q.i(this, r5);
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("onShown: ");
        String r2 = null;
        if (r5 == null) goto L5;
        String r3 = r5.getName();
    L6:
        r1.append(r3);
        m.l(r0, r1.toString(), new Object[0]);
        E(r5);
        if (r5 == null) goto L9;
        r2 = r5.getName();
    L9:
        if (r2 != null) goto L11;
        r2 = "";
    L11:
        this.d = r2;
        K();
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void f(@Nullable DefaultWindow r1) {
        q.f(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void h(AbstractWindow r1) {
        q.e(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void i(AbstractWindow r1) {
        q.h(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void l(@Nullable DefaultWindow r5) {
        q.k(this, r5);
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("onWindowCreate: ");
        String r2 = null;
        if (r5 == null) goto L5;
        String r3 = r5.getName();
    L6:
        r1.append(r3);
        m.l(r0, r1.toString(), new Object[0]);
        if (r5 == null) goto L10;
        r2 = r5.getName();
    L10:
        if (Intrinsics.c("RoomRecordPageWindow", r2) == false) goto L13;
        this.c = true;
        return;
    L13:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void n(@Nullable DefaultWindow r1) {
        q.d(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onEngineInitFinish(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.a(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameExited(@Nullable com.yy.hiyo.game.service.bean.j r3, int r4) {
        m.l(this.a, "onGameExited: ", new Object[0]);
        this.f = false;
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameReady(@Nullable com.yy.hiyo.game.service.bean.j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewAttach(@Nullable com.yy.hiyo.game.service.bean.j r3) {
        m.l(this.a, "onGameViewAttach: ", new Object[0]);
        this.f = true;
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewDetach(@Nullable com.yy.hiyo.game.service.bean.j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onGameViewHide(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.b(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewInit(@Nullable com.yy.hiyo.game.service.bean.j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onGameViewShow(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.c(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onJoinGame(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.d(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onLoadGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2, @Nullable DefaultWindow r3) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPlayGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPlayGameStart(@Nullable com.yy.hiyo.game.service.bean.j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPreGameExit(@Nullable com.yy.hiyo.game.service.bean.j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPreloadGame(@Nullable com.yy.hiyo.game.service.bean.j r1) {
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void p(@Nullable DefaultWindow r1) {
        q.b(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void q(AbstractWindow r1) {
        q.j(this, r1);
    }
}
