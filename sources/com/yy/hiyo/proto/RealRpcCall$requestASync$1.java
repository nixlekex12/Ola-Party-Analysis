package com.yy.hiyo.proto;

import android.os.SystemClock;
import com.squareup.wire.AndroidMessage;
import common.Result;
import java.lang.reflect.Field;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [RES] */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RealRpcCall$requestASync$1<RES> extends com.yy.hiyo.proto.callback.d<RES> {
    final /* synthetic */ RealRpcCall<REQ, RES> d;

    /* JADX INFO: Incorrect field signature: TREQ; */
    final /* synthetic */ AndroidMessage f;
    final /* synthetic */ long g;
    final /* synthetic */ n<RES> h;
    final /* synthetic */ boolean i;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ AndroidMessage b;
        final /* synthetic */ n c;
        final /* synthetic */ String d;

        public a(long r1, AndroidMessage r3, n r4, String r5) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RealRpcCall$requestASync$1.m(this.a, this.b, this.c, this.d);
        }
    }

    /* JADX WARN: Incorrect types in method signature: (Lcom/yy/hiyo/proto/RealRpcCall<TREQ;TRES;>;TREQ;JLcom/yy/hiyo/proto/n<TRES;>;Z)V */
    RealRpcCall$requestASync$1(RealRpcCall r1, AndroidMessage r2, long r3, n r5, boolean r6) {
        this.d = r1;
        this.f = r2;
        this.g = r3;
        this.h = r5;
        this.i = r6;
    }

    public static final /* synthetic */ void m(long r0, AndroidMessage r2, n r3, String r4) {
        o(r0, r2, r3, r4);
    }

    /* JADX WARN: Incorrect types in method signature: (TRES;JLjava/lang/String;)V */
    private final void n(AndroidMessage r8, long r9, String r11) {
        if (this.h.d() == false) goto L7;
        com.yy.base.logger.m.d("RpcService." + this.d.k(), "requestASync notifyCallback, " + this.f.getClass().getSimpleName() + ", coroutine is cancel", new Object[0]);
        return;
    L7:
        if (this.h.c() != null) goto L13;
        if (this.h.b().b() != null) goto L13;
        com.yy.base.taskexecutor.u.W(new a(r9, r8, this.h, r11));
        return;
    L13:
        if (this.i == false) goto L15;
        com.yy.weight.extensions.k.w(this, new RealRpcCall$requestASync$1$notifyCallback$1(r9, r8, this.h, r11));
        return;
    L15:
        o(r9, r8, this.h, r11);
    }

    /* JADX WARN: Incorrect types in method signature: <RES:Lcom/squareup/wire/AndroidMessage<TRES;*>;>(JTRES;Lcom/yy/hiyo/proto/n<TRES;>;Ljava/lang/String;)V */
    private static final void o(long r3, AndroidMessage r5, n r6, String r7) {
        if (r3 != 0) goto L8;
        if (r5 == null) goto L8;
        Function1<RES, Unit> r4 = r6.c();
        if (r4 == null) goto L15;
        r4.invoke(r5);
        return;
    L15:
        return;
    L8:
        kotlin.jvm.functions.n<RES, Long, String, Unit> r8 = r6.b().b();
        if (r8 == null) goto L17;
        Long r9 = Long.valueOf(r3);
        if (r7 != null) goto L13;
        r7 = "";
    L13:
        r8.invoke(r5, r9, r7);
        return;
    }

    @Override // com.yy.hiyo.proto.callback.b
    public long b() {
        return RealRpcCall.h(this.d);
    }

    @Override // com.yy.hiyo.proto.callback.b
    public boolean d() {
        return RealRpcCall.g(this.d);
    }

    @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
    public /* bridge */ /* synthetic */ void e(Object r1) {
        p((AndroidMessage) r1);
    }

    @Override // com.yy.hiyo.proto.callback.b
    public boolean f(boolean r3, @Nullable String r4, int r5) {
        n(null, r5, r4);
        return false;
    }

    @Override // com.yy.hiyo.proto.callback.b
    public boolean g(boolean r4) {
        n(null, 99, "timeout");
        return false;
    }

    @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.g
    public boolean g0() {
        return this.i;
    }

    @Override // com.yy.hiyo.proto.callback.d
    public long j() {
        d r0 = RealRpcCall.f(this.d);
        if ((r0 instanceof d.c) == false) goto L6;
        return ((d.c) r0).g();
    L6:
        if (Intrinsics.c(r0, d.a.a) == false) goto L9;
        return 0;
    L9:
        if (Intrinsics.c(r0, d.b.a) == false) goto L13;
        return Long.MIN_VALUE;
    L13:
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.yy.hiyo.proto.callback.d
    public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
        q((AndroidMessage) r1, r2, r4);
    }

    /* JADX WARN: Incorrect types in method signature: (TRES;)V */
    @Deprecated
    public void p(@Nullable AndroidMessage r8) {
        super.e(r8);
        int r2 = 0;
        com.yy.base.logger.m.l("RpcService." + this.d.k(), "requestSync," + this.f.getClass().getSimpleName() + ",onResponse, " + (SystemClock.uptimeMillis() - this.g) + " ms", new Object[0]);
        String r0 = null;
        if (r8 == null) goto L30;
        Field[] r1 = r8.getClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(r1, "res.javaClass.declaredFields");
        int r3 = r1.length;
    L5:
        if (r2 >= r3) goto L10;
        Field r4 = r1[r2];
        if (Intrinsics.c(r4.getName(), "result") == true) goto L11;
        r2 = r2 + 1;
    L11:
        String r5 = "";
        if (r4 == null) goto L29;
        Object r6 = r4.get(r8);
        if ((r6 instanceof Result) == false) goto L16;
        Result r7 = (Result) r6;
    L17:
        if (r7 == null) goto L19;
        Long r9 = r7.errcode;
    L20:
        if (r9 != null) goto L22;
        long r10 = -204;
    L23:
        if (r7 == null) goto L25;
        r0 = r7.errmsg;
    L25:
        if (r0 == null) goto L28;
        r5 = r0;
    L28:
        n(r8, r10, r5);
        return;
    L22:
        r10 = r9.longValue();
        goto L23
    L19:
        r9 = null;
        goto L20
    L16:
        r7 = null;
        goto L17
    L29:
        n(r8, 0, "");
        return;
    L10:
        r4 = null;
        goto L11
    L30:
        n(null, -203, "response is null");
    }

    /* JADX WARN: Incorrect types in method signature: (TRES;JLjava/lang/String;)V */
    public void q(@NotNull AndroidMessage r7, long r8, @Nullable String r10) {
        Intrinsics.checkNotNullParameter(r7, "res");
        super.l(r7, r8, r10);
        com.yy.base.logger.m.l("RpcService." + this.d.k(), "requestASync," + this.f.getClass().getSimpleName() + ",onResponse," + (SystemClock.uptimeMillis() - this.g) + " ms,code:" + r8 + ",msg:" + r10, new Object[0]);
        n(r7, r8, r10);
    }
}
