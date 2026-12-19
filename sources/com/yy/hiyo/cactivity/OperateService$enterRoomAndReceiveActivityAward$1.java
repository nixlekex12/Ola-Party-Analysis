package com.yy.hiyo.cactivity;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ReceiveAwardReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class OperateService$enterRoomAndReceiveActivityAward$1 extends Lambda implements Function1<t, Unit> {
    final /* synthetic */ String $actId;
    final /* synthetic */ String $cid;
    final /* synthetic */ EnterParam $param;
    final /* synthetic */ String $receiveLocation;
    final /* synthetic */ OperateService this$0;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ OperateService a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        public a(OperateService r1, String r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OperateService.o(this.a, this.b, new ReceiveAwardReq(this.c), this.d);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ OperateService a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        public b(OperateService r1, String r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OperateService.o(this.a, this.b, new ReceiveAwardReq(this.c), this.d);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ OperateService a;

        public c(OperateService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.framework.core.t r0 = OperateService.n(this.a);
            if (r0 == null) goto L6;
            z.i().t(com.yy.appbase.notify.a.H, r0);
            OperateService.q(this.a, null);
            return;
        }
    }

    OperateService$enterRoomAndReceiveActivityAward$1(EnterParam r1, String r2, OperateService r3, String r4, String r5) {
        this.$param = r1;
        this.$cid = r2;
        this.this$0 = r3;
        this.$actId = r4;
        this.$receiveLocation = r5;
        super(1);
    }

    public static /* synthetic */ void a(OperateService r0, String r1, String r2, String r3, y r4) {
        invoke$lambda$4(r0, r1, r2, r3, r4);
    }

    private static final void invoke$lambda$4(OperateService r2, String r3, String r4, String r5, y r6) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$cid");
        Intrinsics.checkNotNullParameter(r4, "$actId");
        Intrinsics.checkNotNullParameter(r5, "$receiveLocation");
        m.l("OperateService", "enterRoomAndReceiveActivityAward, CHANNEL_ENTERED", new Object[0]);
        u.X(new b(r2, r3, r4, r5), 3000);
        u.X(new c(r2), 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(t r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull t r7) {
        Intrinsics.checkNotNullParameter(r7, "$this$serviceOf");
        String r0 = l.l();
        r7.zd(this.$param);
        if (Intrinsics.c(r0, this.$cid) == false) goto L15;
        AbstractWindow r8 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if (r8 == null) goto L7;
        String r9 = r8.getName();
    L8:
        if (r9 != null) goto L11;
        r9 = "";
    L11:
        if (Intrinsics.c(r9, "ChannelWindow") == false) goto L13;
        long r1 = 100;
    L14:
        m.l("OperateService", "enterRoomAndReceiveActivityAward, receiveAward, window: " + r9 + ", delay: " + r1 + " ms, currentCid: " + r0 + ", cid: " + this.$cid, new Object[0]);
        u.X(new a(this.this$0, this.$cid, this.$actId, this.$receiveLocation), r1);
        return;
    L13:
        r1 = 2000;
        goto L14
    L7:
        r9 = null;
        goto L8
    L15:
        final OperateService r10 = this.this$0;
        final String r2 = this.$cid;
        final String r3 = this.$actId;
        final String r4 = this.$receiveLocation;
        com.yy.framework.core.t r5 = new k(r10, r2, r3, r4);
        OperateService.q(this.this$0, r5);
        z.i().p(com.yy.appbase.notify.a.H, r5);
    }
}
