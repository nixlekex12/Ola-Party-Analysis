package com.yy.im.guide;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.newhome.v5.HomeData;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.collections.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.greetchat.GetUserGreetChatCondReq;
import net.ihago.ymicro.srv.greetchat.GetUserGreetChatCondRes;
import net.ihago.ymicro.srv.greetchat.ReportSceneEntryStageOneReq;
import net.ihago.ymicro.srv.greetchat.ReportSceneEntryStageTwoReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatImSimulationService implements com.yy.hiyo.im.c, t {

    @NotNull
    public static final a m = null;

    @NotNull
    private final m a;

    @NotNull
    private final String[] b;
    private boolean c;
    private boolean d;

    @Nullable
    private GetUserGreetChatCondRes f;
    private long g;

    @NotNull
    private HomeNaviType h;

    @NotNull
    private final net.ihago.ymicro.srv.greetchat.a i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    @NotNull
    private final Runnable k;

    @NotNull
    private final Runnable l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements DefaultWindow.a {
        final /* synthetic */ ChatImSimulationService a;

        b(ChatImSimulationService r1) {
            this.a = r1;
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
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@Nullable DefaultWindow r5) {
            q.i(this, r5);
            StringBuilder r0 = new StringBuilder();
            r0.append("onShown name ");
            String r1 = null;
            if (r5 == null) goto L5;
            String r2 = r5.getName();
        L6:
            r0.append(r2);
            com.yy.base.logger.m.b("ChatImSimulationService", r0.toString(), new Object[0]);
            String[] r3 = ChatImSimulationService.e(this.a);
            if (r5 == null) goto L10;
            r1 = r5.getName();
        L10:
            if (j.B(r3, r1) == false) goto L13;
            ChatImSimulationService.d(this.a);
            return;
        L13:
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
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
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(@Nullable DefaultWindow r1) {
            q.d(this, r1);
            ChatImSimulationService.s(this.a);
            ChatImSimulationService.l(this.a);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        m = new a(null);
    }

    public ChatImSimulationService(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = r3;
        this.b = new String[]{"MessagePage", "ChannelWindow", "Game"};
        this.h = HomeNaviType.CHANNEL;
        p0.a r4 = p0.a;
        Object r5 = net.ihago.ymicro.srv.greetchat.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r5, "T::class.java.newInstance()");
        this.i = (net.ihago.ymicro.srv.greetchat.a) ((l) r5);
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.k = new com.yy.im.guide.a(this);
        this.l = new com.yy.im.guide.b(this);
        z.i().p(com.yy.framework.core.e.l, this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.appbase.notify.a.I, this);
        t();
        ServiceManagerProxy.b(new c(new AnonymousClass1(this)));
    }

    private final void A() {
        if (com.yy.appbase.account.b.n() >= 0) goto L5;
        return;
    L5:
        GetUserGreetChatCondRes r0 = this.f;
        if (r0 == null) goto L14;
        Intrinsics.e(r0);
        if (r0.is_new_register_user.booleanValue() == true) goto L10;
        return;
    L10:
        long r1 = System.currentTimeMillis() - this.g;
        GetUserGreetChatCondRes r2 = this.f;
        Intrinsics.e(r2);
        if (r1 >= (r2.interval_to_refresh_cond.longValue() * ((long) 1000))) goto L14;
        com.yy.base.logger.m.l("ChatImSimulationService", "reqImSimulationConfig return lastRefresh " + this.g, new Object[0]);
        return;
    L14:
        this.g = System.currentTimeMillis();
        this.i.a(new GetUserGreetChatCondReq()).a().a(new ChatImSimulationService$reqImSimulationConfig$1(this)).a(ChatImSimulationService$reqImSimulationConfig$2.INSTANCE);
    }

    private final void C() {
        if (this.c == true) goto L5;
        return;
    L5:
        this.i.c(new ReportSceneEntryStageTwoReq()).a().a(ChatImSimulationService$sendImStep2$1.INSTANCE).a(new ChatImSimulationService$sendImStep2$2(this));
    }

    private final void D() {
        if (this.c == true) goto L5;
        return;
    L5:
        String[] r0 = this.b;
        AbstractWindow r1 = this.a.k2().f();
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getName();
    L10:
        if (j.B(r0, r3) == false) goto L12;
    L18:
        StringBuilder r4 = new StringBuilder();
        r4.append("return startSendStep1Runnable ");
        AbstractWindow r5 = this.a.k2().f();
        if (r5 == null) goto L21;
        r2 = r5.getName();
    L21:
        r4.append(r2);
        r4.append(" isRunnable");
        r4.append(this.d);
        com.yy.base.logger.m.l("ChatImSimulationService", r4.toString(), new Object[0]);
        return;
    L12:
        if (y() == true) goto L18;
        if (this.d == true) goto L18;
        this.i.b(new ReportSceneEntryStageOneReq()).a().a(new ChatImSimulationService$startSendStep1Runnable$1(this)).a(new ChatImSimulationService$startSendStep1Runnable$2(this));
        return;
    L8:
        r3 = null;
        goto L10
    }

    private final void E(HomeNaviType r2) {
        this.h = r2;
        A();
        if (r2 != HomeNaviType.CHANNEL) goto L6;
        D();
        return;
    }

    public static /* synthetic */ void b(ChatImSimulationService r0) {
        z(r0);
    }

    public static /* synthetic */ void c(ChatImSimulationService r0) {
        x(r0);
    }

    public static final /* synthetic */ void d(ChatImSimulationService r0) {
        r0.u();
    }

    public static final /* synthetic */ String[] e(ChatImSimulationService r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a f(ChatImSimulationService r0) {
        return r0.j;
    }

    public static final /* synthetic */ Runnable h(ChatImSimulationService r0) {
        return r0.k;
    }

    public static final /* synthetic */ HomeNaviType i(ChatImSimulationService r0) {
        return r0.h;
    }

    public static final /* synthetic */ void l(ChatImSimulationService r0) {
        r0.A();
    }

    public static final /* synthetic */ void n(ChatImSimulationService r0, GetUserGreetChatCondRes r1) {
        r0.f = r1;
    }

    @KvoMethodAnnotation(name = "selectedItem", sourceClass = HomeData.class)
    private final void onTabSelected(com.yy.base.event.kvo.b r1) {
        NaviItemV5 r2 = (NaviItemV5) r1.o();
        if (r2 == null) goto L6;
        E(r2.getType());
        return;
    }

    public static final /* synthetic */ void p(ChatImSimulationService r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void q(ChatImSimulationService r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void s(ChatImSimulationService r0) {
        r0.D();
    }

    private final void t() {
        DefaultWindow.addGlobalMonitor(new b(this));
    }

    private final void u() {
        this.d = false;
        u.Z(this.k);
        u.Z(this.l);
    }

    private final void v() {
        this.f = null;
        this.g = 0;
        this.c = false;
        u();
    }

    private static final void x(ChatImSimulationService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.D();
    }

    private final boolean y() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r2 = r1.T0();
    L8:
        if (r2 == null) goto L10;
        return true;
    L10:
        return false;
    L7:
        r2 = null;
        goto L8
    }

    private static final void z(ChatImSimulationService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d = false;
        r1.C();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.a);
    L5:
        int r0 = com.yy.framework.core.e.l;
        if (r4 != null) goto L9;
    L11:
        int r1 = com.yy.framework.core.e.r;
        if (r4 != null) goto L15;
    L17:
        int r2 = com.yy.framework.core.e.q;
        if (r4 != null) goto L21;
    L23:
        int r5 = com.yy.appbase.notify.a.I;
        if (r4 != null) goto L27;
        return;
    L27:
        if (r4.intValue() != r5) goto L32;
        u.Z(this.l);
        u.r(this.l, 1000);
        return;
    L32:
        return;
    L21:
        if (r4.intValue() != r2) goto L23;
    L10:
        A();
        return;
    L15:
        if (r4.intValue() != r1) goto L17;
        v();
        return;
    L9:
        if (r4.intValue() != r0) goto L11;
    L4:
        r4 = null;
        goto L5
    }
}
