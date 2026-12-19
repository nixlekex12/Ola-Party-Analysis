package com.yy.hiyo.channel.service.notify;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.q0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.yy.hiyo.channel.service.a implements q0 {

    @NotNull
    public static final a f = null;

    @NotNull
    private final Runnable d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public e(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = new d(this);
    }

    public static /* synthetic */ void Nh(e r0) {
        bi(r0);
    }

    private final void Th() {
        com.yy.hiyo.channel.base.callback.forwardjoinnotify.b r0 = Wh();
        if (r0 == null) goto L6;
        String r1 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.d(r1);
        return;
    }

    private final com.yy.hiyo.channel.base.callback.forwardjoinnotify.b Wh() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L7;
        return r1.nA();
    L7:
        return null;
    }

    private final void Zh(boolean r4) {
        com.yy.hiyo.channel.base.callback.forwardjoinnotify.b r0 = Wh();
        if (r0 == null) goto L6;
        String r1 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.c(r1, r4);
        return;
    }

    private static final void bi(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Th();
        r1.Zh(false);
    }

    private final void ci() {
        u.Z(this.d);
        u.X(this.d, 15000);
    }

    @Override // com.yy.hiyo.channel.base.service.q0
    public void D(@NotNull com.yy.hiyo.channel.base.callback.forwardjoinnotify.a r4) {
        Intrinsics.checkNotNullParameter(r4, "forwardJoinRoomCallback");
        com.yy.hiyo.channel.base.callback.forwardjoinnotify.b r0 = Wh();
        if (r0 == null) goto L6;
        String r1 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.a(r1, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.q0
    public void dd(@NotNull com.yy.hiyo.channel.base.callback.forwardjoinnotify.a r4) {
        Intrinsics.checkNotNullParameter(r4, "forwardJoinRoomCallback");
        com.yy.hiyo.channel.base.callback.forwardjoinnotify.b r0 = Wh();
        if (r0 == null) goto L6;
        String r1 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.b(r1, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.sh(r2, r3, r4);
        m.l("JoinNotifyService", "onJoined", new Object[0]);
        ci();
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        m.l("JoinNotifyService", "onLeaved", new Object[0]);
        u.Z(this.d);
        Th();
        Zh(true);
    }
}
