package com.yy.hiyo.proto;

import android.os.Looper;
import android.os.SystemClock;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.base.coroutine.YYTaskDispatchers;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RealRpcCall<REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> implements j0<REQ, RES> {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final REQ d;

    @NotNull
    private final Class<? extends RES> e;
    private final int f;

    @NotNull
    private d g;
    private boolean h;
    private long i;

    @NotNull
    private String j;

    public RealRpcCall(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull REQ r5, @NotNull Class<? extends RES> r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "sName");
        Intrinsics.checkNotNullParameter(r3, "service");
        Intrinsics.checkNotNullParameter(r4, "method");
        Intrinsics.checkNotNullParameter(r5, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.checkNotNullParameter(r6, "resClazz");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = d.c.a(d.c.c(0, 1, null));
        this.h = true;
        this.i = RpcService_InternalKt.a();
        this.j = "";
    }

    public static final /* synthetic */ d f(RealRpcCall r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean g(RealRpcCall r0) {
        return r0.h;
    }

    public static final /* synthetic */ long h(RealRpcCall r2) {
        return r2.i;
    }

    public static final /* synthetic */ void i(RealRpcCall r0, AndroidMessage r1, n r2, boolean r3) {
        r0.l(r1, r2, r3);
    }

    private final void l(REQ r20, n<RES> r21, boolean r22) {
        com.yy.base.logger.m.l("RpcService." + this.b, "requestASync," + r20.getClass().getSimpleName() + ", " + r20, new Object[0]);
        long r3 = SystemClock.uptimeMillis();
        String r12 = this.a;
        String r13 = this.b;
        String r14 = this.c;
        Class<?> r15 = r20.getClass();
        Class<? extends RES> r0 = this.e;
        Intrinsics.f(r0, "null cannot be cast to non-null type java.lang.Class<RES of com.yy.hiyo.proto.RealRpcCall>");
        r.o().t(this.j, r20, new com.yy.hiyo.proto.rpc.a(r12, r13, r14, r15, r0, this.f), true, new RealRpcCall$requestASync$1(this, r20, r3, r21, r22));
    }

    @Override // com.yy.hiyo.proto.j0
    @NotNull
    public f<RES> a() {
        n<RES> r0 = new n();
        l(this.d, r0, true);
        return r0;
    }

    @Override // com.yy.hiyo.proto.j0
    @NotNull
    public j0<REQ, RES> b(boolean r2, @NotNull d r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "cacheTtl");
        this.h = r2;
        this.g = r3;
        this.i = r4;
        if (r4 >= 5000) goto L5;
        this.i = RpcService_InternalKt.a();
    L5:
        return this;
    }

    @Override // com.yy.hiyo.proto.j0
    @Nullable
    public Object c(@NotNull kotlin.coroutines.c<? super i0<? extends RES>> r5) {
        final kotlinx.coroutines.m r0 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r5), 1);
        r0.B();
        final n r1 = new n();
        r0.y(new RealRpcCall$execute$2$1(r1));
        r1.f(new RealRpcCall$execute$2$2(r0));
        r1.b().c(new RealRpcCall$execute$2$3(r0));
        i(this, j(), r1, false);
        Object r2 = r0.v();
        if (r2 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r5);
    L5:
        return r2;
    }

    @Override // com.yy.hiyo.proto.j0
    @NotNull
    public j0<REQ, RES> d(@Nullable String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.j = r1;
        return this;
    }

    @Override // com.yy.hiyo.proto.j0
    @Deprecated
    @NotNull
    public i0<RES> e() {
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L7;
        return new g(null, -1, "CAN NOT call execute() at main thread: " + this);
    L7:
        return (i0) kotlinx.coroutines.g.e(YYTaskDispatchers.INSTANCE.getIO(), new RealRpcCall$executeSync$1(this, null));
    }

    @NotNull
    public final REQ j() {
        return this.d;
    }

    @NotNull
    public final String k() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "RpcCall(sName='" + this.a + "', service='" + this.b + "', method='" + this.c + "', req=" + this.d + ')';
    }
}
