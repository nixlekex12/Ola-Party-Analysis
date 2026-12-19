package com.joyy.hagorpc.internal;

import com.hago.kmmbase.PlatformUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.joyy.hagorpc.RPCCallException;
import com.joyy.hagorpc.RPCPacketV2;
import com.joyy.hagorpc.WsStatus;
import com.joyy.hagorpc.birdge.ExecutorBridge;
import com.joyy.hagorpc.birdge.RPCPacketBridge;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class HeartBeatTask implements Runnable {

    @NotNull
    public static final a i = null;

    @NotNull
    private static final kotlinx.atomicfu.e<String> j = null;

    @NotNull
    private final k a;

    @NotNull
    private final j b;
    private long c;

    @NotNull
    private final kotlinx.atomicfu.d d;

    @NotNull
    private final kotlinx.atomicfu.c f;

    @NotNull
    private final kotlinx.atomicfu.a g;

    @NotNull
    private final Runnable h;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private static abstract class b implements j.a {

        @NotNull
        private final k a;
        private final long b;

        @Nullable
        private final Integer c;

        @NotNull
        private final String d;

        @NotNull
        private final com.joyy.hagorpc.i.c e;
        private final boolean f;

        @NotNull
        private final Function0<Boolean> g;

        @NotNull
        private final kotlin.jvm.functions.n<Integer, com.joyy.hagorpc.i.c, Boolean, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull k r2, long r3, @Nullable Integer r5, @NotNull String r6, @NotNull com.joyy.hagorpc.i.c r7, boolean r8, @NotNull Function0<Boolean> r9, @NotNull kotlin.jvm.functions.n<? super Integer, ? super com.joyy.hagorpc.i.c, ? super Boolean, Unit> r10) {
            Intrinsics.checkNotNullParameter(r2, "mContext");
            Intrinsics.checkNotNullParameter(r6, "requestProto");
            Intrinsics.checkNotNullParameter(r7, "heartbeatInfo");
            Intrinsics.checkNotNullParameter(r9, "canResend");
            Intrinsics.checkNotNullParameter(r10, "sendOnlineProto");
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
            this.g = r9;
            this.h = r10;
        }

        public static /* synthetic */ void f(b r0, com.joyy.hagorpc.r r1) {
            g(r0, r1);
        }

        private static final void g(b r7, com.joyy.hagorpc.r r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "$req");
            r7.a.o().g(r8, r7.b, r7.d, r7.c);
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public long a() {
            return this.e.d();
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public void b(@NotNull final com.joyy.hagorpc.r r3) {
            Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
            j.a.C0567a.c(this, r3);
            ExecutorBridge.a.d().execute(new g(this, r3));
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public boolean c(@NotNull RPCCallException r5) {
            Intrinsics.checkNotNullParameter(r5, "error");
            int r0 = r5.getCode();
            com.joyy.hagorpc.birdge.b.a.b("RPCHeartBeat", "HeartBeat onError canRetry: " + r5.canRetry() + ", fromRetry: " + this.f + ", code: " + r0 + ", reason: " + r5.getReason());
            if (this.a.o().e(r5, this.f, this.c) == true) goto L5;
            return false;
        L5:
            if (this.g.invoke().booleanValue() == false) goto L10;
            this.h.invoke(this.c, this.e, Boolean.TRUE);
            return false;
        L10:
            return false;
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public boolean d() {
            return j.a.C0567a.a(this);
        }

        @Override // com.joyy.hagorpc.internal.j.a
        public void e(@NotNull com.joyy.hagorpc.s r2) {
            Intrinsics.checkNotNullParameter(r2, "response");
            h(r2);
        }

        public abstract void h(@NotNull com.joyy.hagorpc.s r1);

        @Override // com.joyy.hagorpc.internal.j.a
        public boolean needToken() {
            return j.a.C0567a.b(this);
        }
    }

    @Metadata
    public static final class c implements com.joyy.hagorpc.b0 {
        final /* synthetic */ RPCPacketV2 a;

        c(RPCPacketV2 r1) {
            this.a = r1;
        }

        @Override // com.joyy.hagorpc.b0
        @Nullable
        public RPCPacketV2 a() {
            return this.a;
        }

        @Override // com.joyy.hagorpc.b0
        @Nullable
        public String b() {
            return null;
        }

        @Override // com.joyy.hagorpc.b0
        public boolean c() {
            return false;
        }

        @Override // com.joyy.hagorpc.b0
        @NotNull
        public String name() {
            return "heartbeat";
        }
    }

    @Metadata
    public static final class d extends b {
        final /* synthetic */ Integer i;
        final /* synthetic */ com.joyy.hagorpc.i.c j;
        final /* synthetic */ HeartBeatTask k;

        d(Integer r12, com.joyy.hagorpc.i.c r13, boolean r14, HeartBeatTask r15, k r16, long r17, HeartBeatTask$sendOnlineProto$3 r19, HeartBeatTask$sendOnlineProto$4 r20) {
            this.i = r12;
            this.j = r13;
            this.k = r15;
            super(r16, r17, r12, "OnlineProto", r13, r14, r19, r20);
        }

        public static /* synthetic */ void i(HeartBeatTask r0, com.joyy.hagorpc.s r1, com.joyy.hagorpc.j.b r2, Integer r3) {
            j(r0, r1, r2, r3);
        }

        private static final void j(HeartBeatTask r1, com.joyy.hagorpc.s r2, com.joyy.hagorpc.j.b r3, Integer r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            Intrinsics.checkNotNullParameter(r3, "$heartBeatData");
            HeartBeatTask.c(r1).o().f(r2, r3, r4);
        }

        @Override // com.joyy.hagorpc.internal.HeartBeatTask.b
        public void h(@NotNull final com.joyy.hagorpc.s r22) {
            Intrinsics.checkNotNullParameter(r22, "res");
            com.hago.kmmbase.c r2 = com.hago.kmmbase.c.a;
            long r3 = r2.a();
            long r16 = r2.a() - r22.b();
            com.hago.kmmbase.o r5 = com.hago.kmmbase.o.a;
            long r14 = r5.a();
            com.joyy.hagorpc.x r6 = RPCPacketBridge.a.e(this.j, r22.c());
            if (r6 != null) goto L6;
            c(new RPCCallException(r22.a(), false, false, "response is fail", 86, null));
            return;
        L6:
            HeartBeatTask.g(this.k, r6.a() * ((long) 1000));
            com.joyy.hagorpc.birdge.b.a.b("RPCHeartBeat", "HeartBeat onResponse mHeartTime: " + HeartBeatTask.d(this.k) + ", mServiceTime: " + r6.b() + ", mClientRealTime: " + r14 + ", callFrom: " + this.i);
            if (HeartBeatTask.d(this.k) > 0) goto L9;
            HeartBeatTask.g(this.k, 10000);
        L9:
            HeartBeatTask.b(this.k).d(r5.a());
            final com.joyy.hagorpc.j.b r7 = new com.joyy.hagorpc.j.b(HeartBeatTask.d(this.k), r6.b(), r14, r16, r2.a() - r3, false);
            com.joyy.hagorpc.k r4 = ExecutorBridge.a.d();
            final HeartBeatTask r8 = this.k;
            final Integer r9 = this.i;
            r4.execute(new h(r8, r22, r7, r9));
        }
    }

    static {
        i = new a(null);
        j = kotlinx.atomicfu.b.g("");
    }

    public HeartBeatTask(@NotNull k r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mClient");
        this.a = r2;
        this.b = r3;
        this.c = 15000;
        this.d = kotlinx.atomicfu.b.e(com.hago.kmmbase.o.a.a());
        this.f = kotlinx.atomicfu.b.c(-1);
        this.g = kotlinx.atomicfu.b.a(false);
        this.h = new o0("RPCHeartBeat", this);
    }

    public static final /* synthetic */ boolean a(HeartBeatTask r0) {
        return r0.h();
    }

    public static final /* synthetic */ kotlinx.atomicfu.d b(HeartBeatTask r0) {
        return r0.d;
    }

    public static final /* synthetic */ k c(HeartBeatTask r0) {
        return r0.a;
    }

    public static final /* synthetic */ long d(HeartBeatTask r2) {
        return r2.c;
    }

    public static final /* synthetic */ boolean e(HeartBeatTask r0) {
        return r0.j();
    }

    public static final /* synthetic */ void f(HeartBeatTask r0, Integer r1, com.joyy.hagorpc.i.c r2, boolean r3) {
        r0.k(r1, r2, r3);
    }

    public static final /* synthetic */ void g(HeartBeatTask r0, long r1) {
        r0.c = r1;
    }

    private final boolean h() {
        boolean r1 = false;
        if (this.g.c() == true) goto L7;
        com.joyy.hagorpc.birdge.b.a.d("RPCHeartBeat", "HeartBeat check can not send because stopped");
        return false;
    L7:
        if (RPCCore.a.V() != WsStatus.CONNECT_SUCCESS) goto L9;
        r1 = true;
    L9:
        if (r1 == true) goto L11;
        com.joyy.hagorpc.birdge.b.a.d("RPCHeartBeat", "heartBeat check can not send because ws disconnect");
    L11:
        return r1;
    }

    private final com.joyy.hagorpc.k i() {
        if (PlatformUtils.a.d() == false) goto L6;
        return ExecutorBridge.a.d();
    L6:
        return ExecutorBridge.a.f();
    }

    private final boolean j() {
        if (this.f.e() != (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [com.joyy.hagorpc.internal.HeartBeatTask$sendOnlineProto$4] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.joyy.hagorpc.internal.HeartBeatTask$sendOnlineProto$3] */
    private final void k(Integer r16, com.joyy.hagorpc.i.c r17, boolean r18) {
        String r0 = r17.b();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        kotlinx.atomicfu.e<String> r1 = j;
        boolean r2 = !Intrinsics.c(r1.b(), r0);
        r1.c(r0);
        RPCPacketV2 r3 = RPCPacketBridge.a.a(r17, r0, r2, r17.a());
        if (r3 != null) goto L9;
        com.joyy.hagorpc.birdge.b.a.b("RPCHeartBeat", "HeartBeat has stopped, no need to continue sending!");
        return;
    L9:
        com.joyy.hagorpc.birdge.b.a.c("RPCHeartBeat", "HeartBeat send heart beat header[" + r3.a.b + "], from[" + r16 + ']');
        this.b.b(new c(r3), new d(r16, r17, r18, this, this.a, this.c, new HeartBeatTask$sendOnlineProto$3(this), new HeartBeatTask$sendOnlineProto$4(this)));
    }

    public final void l(int r5) {
        if (this.g.a(false, true) == false) goto L6;
        com.joyy.hagorpc.birdge.b.a.c("RPCHeartBeat", "start");
    L6:
        if (this.f.a(-1, r5) == false) goto L8;
        com.joyy.hagorpc.birdge.b.a.c("RPCHeartBeat", "trigger action from: " + r5);
        this.d.d(com.hago.kmmbase.o.a.a());
        i().cancel(this.h);
        i().execute(this.h);
        return;
    L8:
        com.joyy.hagorpc.birdge.b.a.a("RPCHeartBeat", "trigger action from: " + r5 + " ignore");
    }

    public final void m() {
        if (this.g.a(true, false) == false) goto L6;
        com.joyy.hagorpc.birdge.b.a.c("RPCHeartBeat", "stop");
        i().cancel(this.h);
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
        i().cancel(this.h);
        int r0 = this.f.d(-1);
        if (h() == true) goto L5;
        return;
    L5:
        if (r0 <= 0) goto L7;
        Integer r1 = Integer.valueOf(r0);
    L8:
        com.joyy.hagorpc.i.c r2 = this.a.B(r1);
        com.joyy.hagorpc.birdge.b r3 = com.joyy.hagorpc.birdge.b.a;
        r3.a("RPCHeartBeat", "HeartBeat task run: " + r2);
        long r5 = com.hago.kmmbase.o.a.a();
        long r7 = r2.c();
        if (r7 > 0) goto L12;
        r7 = (((long) 3) * this.c) + ((long) 3000);
    L12:
        if ((r5 - this.d.b()) <= r7) goto L15;
        r3.d("RPCHeartBeat", "HeartBeat try reconnect because of no-pong since from last: " + this.d + '(' + (r5 - this.d.b()) + " > " + r7 + "), interval: " + this.c);
        this.b.refresh("心跳超时");
        return;
    L15:
        k(r1, r2, false);
        if (j() == true) goto L18;
        return;
    L18:
        if (h() == false) goto L22;
        i().a(this.h, this.c);
        return;
    L22:
        return;
    L7:
        r1 = null;
        goto L8
    }
}
