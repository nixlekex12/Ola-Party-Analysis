package com.yy.hiyo.proto;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.joyy.hagorpc.RPCCallException;
import com.yy.base.utils.j1;
import common.Response;
import common.Result;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c<RES> implements com.joyy.hagorpc.q {

    @NotNull
    public static final a b = null;

    @Nullable
    private final com.yy.hiyo.proto.callback.a<RES> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public c(@Nullable com.yy.hiyo.proto.callback.a<RES> r1) {
        this.a = r1;
    }

    public static /* synthetic */ void g(c r0, com.joyy.hagorpc.s r1, Result r2, Object r3) {
        m(r0, r1, r2, r3);
    }

    private final boolean k(com.joyy.hagorpc.r r10, boolean r11, boolean r12, int r13, String r14, Map<String, ? extends List<String>> r15) {
        if (r10 != null) goto L5;
        return false;
    L5:
        i(r10, r13, r14, r15);
        com.yy.hiyo.proto.callback.a<RES> r1 = this.a;
        if (r11 == false) goto L9;
        if (r1 == null) goto L11;
        boolean r2 = r1.g(r12);
    L12:
        o(r10, r11, r13, r14, r12, r2);
        if (com.yy.base.g.f == false) goto L15;
        com.yy.base.logger.m.d("AbsRpcProtoResponseHandler", "onError call: " + r10 + " fromTimeout: " + r11 + ", canRetry: " + r12 + ", code: " + r13 + ", reason: " + r14 + ", header: " + r15 + ", toRetry: " + r2, new Object[0]);
    L15:
        return r2;
    L11:
        r2 = false;
        goto L12
    L9:
        if (r1 == null) goto L11;
        r2 = r1.f(r12, r14, r13);
        goto L12
    }

    private final void l(final com.joyy.hagorpc.s r6, final RES r7, final Result r8) {
        if (r8 == null) goto L11;
        Long r0 = r8.errcode;
        if (r0 == null) goto L9;
        if (r0.longValue() == 0) goto L11;
    L9:
        if (com.yy.base.utils.g.e() == false) goto L11;
        j1.e(com.yy.base.g.b, "Dev:ErrMsg:" + r8.errmsg + " ErrCode: " + r8.errcode);
    L11:
        Runnable r1 = new b(this, r6, r8, r7);
        com.yy.hiyo.proto.callback.a<RES> r9 = this.a;
        boolean r10 = true;
        if (r9 != null) goto L14;
    L16:
        r10 = false;
    L17:
        if (r10 == false) goto L19;
        com.yy.base.taskexecutor.u.W(r1);
        return;
    L19:
        r1.run();
        return;
    L14:
        if (r9.g0() != true) goto L16;
        goto L16
    }

    private static final void m(c r2, com.joyy.hagorpc.s r3, Result r4, Object r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$res");
        r2.p(r3, r4);
        r2.j(r3.a(), r4, r3.f());     // Catch: Exception -> L12
        if (r4 != null) goto L8;
        com.yy.hiyo.proto.callback.a<RES> r6 = r2.a;     // Catch: Exception -> L12
        if (r6 == null) goto L17;
        r6.e(r5);     // Catch: Exception -> L12
    L17:
        return;
    L8:
        com.yy.hiyo.proto.callback.a<RES> r7 = r2.a;     // Catch: Exception -> L12
        if (r7 == null) goto L17;
        Long r0 = r4.errcode;     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r0, "result.errcode");     // Catch: Exception -> L12
        r7.k(r5, r0.longValue(), r4.errmsg);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("AbsRpcProtoResponseHandler", "response callback error: " + r3, e, new Object[0]);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    }

    private final void o(com.joyy.hagorpc.r r13, boolean r14, int r15, String r16, boolean r17, boolean r18) {
        com.yy.base.okhttp.websocket.ws.a.c(r13.g(), r13.b() + r13.h(), System.currentTimeMillis() - r13.e(), "response error: " + r15 + ", reason: " + r16, RPCManagerWrapper.M(), r13.d(), r15, r13.a(), RPCManagerWrapper.X());
        q(r13, r14, r15, r16, r17, r18);
    }

    private final void p(com.joyy.hagorpc.s r25, Result r26) {
        if (r26 != null) goto L5;
        boolean r1 = true;
        long r2 = -1;
    L6:
        com.joyy.hagorpc.r r4 = r25.a();
        int r13 = (int) r25.d();
        if (r4 == null) goto L16;
        long r16 = System.currentTimeMillis() - r4.e();
        int r12 = (int) r4.c();
        int r20 = r4.d();
        if (r1 == false) goto L15;
        String r7 = r4.g();
        String r8 = r4.b() + r4.h();
        if (r4.j() == false) goto L13;
        String r3 = "http";
    L14:
        com.yy.base.okhttp.websocket.ws.a.e(r7, r8, r3, r16, r12, r13, r20, r4.a(), RPCManagerWrapper.X());
        goto L16
    L13:
        r3 = "ws";
        goto L14
    L15:
        com.yy.base.okhttp.websocket.ws.a.c(r4.g(), r4.b() + r4.h(), r16, "result code: " + r2, RPCManagerWrapper.M(), r20, (int) r2, r4.a(), RPCManagerWrapper.X());
    L16:
        r(r25, r26);
        return;
    L5:
        Long r5 = r26.errcode;
        Intrinsics.checkNotNullExpressionValue(r5, "result.errcode");
        r1 = r.u(r5.longValue());
        Long r6 = r26.errcode;
        Intrinsics.checkNotNullExpressionValue(r6, "result.errcode");
        r2 = r6.longValue();
        goto L6
    }

    private final void q(com.joyy.hagorpc.r r23, boolean r24, int r25, String r26, boolean r27, boolean r28) {
        if (r24 == false) goto L5;
        StringBuilder r5 = new StringBuilder();
        String r6 = "onTimeout: ";
    L6:
        r5.append(r6);
        r5.append(r26);
        r5.append(", canRetry: ");
        r5.append(r27);
        r5.append(", toRetry: ");
        r5.append(r28);
        String r0 = r5.toString();
        boolean r1 = !r23.j();
        com.yy.base.logger.m.d("AbsRpcProtoResponseHandler", "errMsg: " + r0 + ", rpcMethod.methodName: " + r23.b() + ", mIsWsRequest: " + r1, new Object[0]);
        long r13 = System.currentTimeMillis() - r23.e();
        if (r1 == false) goto L9;
        String r2 = "ws";
    L10:
        com.yy.base.okhttp.websocket.ws.a.a(r25, r23.g(), r23.b(), 0, -1, r23.d(), r2, -1, r0, RPCManagerWrapper.M(), com.hiyo.grace.bridge.d.d(r23.i()), r13, -1, -1, r23.a(), RPCManagerWrapper.X(), RPCManagerWrapper.g0());
        return;
    L9:
        r2 = "http";
        goto L10
    L5:
        r5 = new StringBuilder();
        r6 = "onError: ";
        goto L6
    }

    private final void r(com.joyy.hagorpc.s r26, Result r27) {
        com.joyy.hagorpc.r r1 = r26.a();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r27 == null) goto L7;
        Long r0 = r27.errcode;
    L8:
        if (r0 != null) goto L10;
        long r2 = 0;
    L11:
        long r4 = r2;
        long r3 = System.currentTimeMillis();
        boolean r5 = !r1.j();
        com.yy.base.logger.m.l("AbsRpcProtoResponseHandler", "onResponse sname: " + r1.g() + ", rpcMethod.methodName: " + r1.b() + ", code: " + r4, new Object[0]);
        long r16 = r26.e() - r1.e();
        long r6 = r3 - r1.e();
        long r20 = System.currentTimeMillis() - r1.e();
        if (r5 == false) goto L14;
        String r7 = "ws";
    L15:
        com.yy.base.okhttp.websocket.ws.a.a(r4, r1.g(), r1.b(), (int) r1.c(), (int) r26.d(), r1.d(), r7, (int) r1.k(), "", RPCManagerWrapper.M(), com.hiyo.grace.bridge.d.d(r1.i()), r16, r6 - r16, r20 - r6, r1.a(), RPCManagerWrapper.X(), RPCManagerWrapper.g0());
        return;
    L14:
        r7 = "http";
        goto L15
    L10:
        r2 = r0.longValue();
        goto L11
    L7:
        r0 = null;
        goto L8
    }

    @Override // com.joyy.hagorpc.q
    public long a() {
        com.yy.hiyo.proto.callback.a<RES> r0 = this.a;
        if (r0 != null) goto L7;
        return 10000;
    L7:
        return r0.b();
    }

    @Override // com.joyy.hagorpc.q
    public void b(@NotNull com.joyy.hagorpc.r r2) {
        Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.Direction.REQUEST);
        com.yy.hiyo.proto.callback.a<RES> r0 = this.a;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    @Override // com.joyy.hagorpc.q
    public boolean c(@NotNull RPCCallException r10) {
        Intrinsics.checkNotNullParameter(r10, "error");
        com.joyy.hagorpc.r r0 = r10.getCall();
        if (r0 == null) goto L8;
        com.yy.hiyo.proto.callback.a<RES> r1 = this.a;
        if (r1 == null) goto L8;
        r1.i(!r0.j());
    L8:
        int r6 = r10.getCode();
        String r2 = r10.getReason();
        if (r2 != null) goto L12;
        r2 = "unknown error";
    L12:
        return k(r10.getCall(), r10.isTimeout(), r10.canRetry(), r6, r2, r10.getHeader());
    }

    @Override // com.joyy.hagorpc.q
    public boolean d() {
        return com.joyy.hagorpc.q.a.a(this);
    }

    @Override // com.joyy.hagorpc.q
    public void e(@NotNull com.joyy.hagorpc.s r13) {
        Intrinsics.checkNotNullParameter(r13, "res");
        com.joyy.hagorpc.r r2 = r13.a();     // Catch: Throwable -> L27
        if (r2 == null) goto L14;
        com.yy.hiyo.proto.callback.a<RES> r4 = this.a;     // Catch: Throwable -> L27
        if (r4 == null) goto L14;
        if (r2.j() == true) goto L11;
        boolean r3 = true;
    L12:
        r4.i(r3);     // Catch: Throwable -> L27
        goto L14
    L11:
        r3 = false;
    L14:
        if (com.yy.base.g.f == false) goto L16;
        com.yy.base.logger.m.l("AbsRpcProtoResponseHandler", "onResponse: " + r13, new Object[0]);     // Catch: Throwable -> L27
    L16:
        RES r5 = h(r13);     // Catch: Throwable -> L27
        if (r5 == null) goto L26;
        if (n() == false) goto L24;
        Response r6 = (Response) t.k(Response.ADAPTER, r13.c());     // Catch: Throwable -> L27
        if (t.i(r6) == false) goto L23;
        l(r13, r5, r6.result);     // Catch: Throwable -> L27
        return;
    L23:
        com.yy.base.logger.m.d("AbsRpcProtoResponseHandler", "parse error, response: %s", new Object[]{r6});     // Catch: Throwable -> L27
        com.yy.base.logger.m.d("AbsRpcProtoResponseHandler", "响应result非法，找后台检查", new Object[0]);     // Catch: Throwable -> L27
        k(r13.a(), false, false, 86, "响应result非法，找后台检查", r13.f());     // Catch: Throwable -> L27
        return;
    L24:
        l(r13, r5, null);     // Catch: Throwable -> L27
        return;
    L26:
        throw new Exception("parse response payload error");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        String r10 = "parse proto failed: " + th.getLocalizedMessage();
        if (com.yy.base.utils.g.e() == true) goto L38;
    L32:
        String r7 = "";
    L33:
        com.yy.base.logger.m.c("AbsRpcProtoResponseHandler", r10 + ", res: " + r13 + ", payloadBase64: " + r7, th, new Object[0]);
        k(r13.a(), false, false, 86, r10, r13.f());
        if (com.yy.base.g.f == false) goto L43;
        throw th;
    L43:
        return;
    L38:
        r7 = com.yy.base.utils.b.f(r13.c(), 2);     // Catch: Exception -> L37
        Intrinsics.checkNotNullExpressionValue(r7, "encodeToString(res.payload, Base64.NO_WRAP)");     // Catch: Exception -> L37
        goto L33
    }

    @Override // com.joyy.hagorpc.q
    public boolean f() {
        return false;
    }

    @Nullable
    public abstract RES h(@NotNull com.joyy.hagorpc.s r1);

    public abstract void i(@Nullable com.joyy.hagorpc.r r1, int r2, @Nullable String r3, @Nullable Map<String, ? extends List<String>> r4);

    public abstract void j(@Nullable com.joyy.hagorpc.r r1, @Nullable Result r2, @Nullable Map<String, ? extends List<String>> r3);

    public abstract boolean n();

    @Override // com.joyy.hagorpc.q
    public boolean needToken() {
        com.yy.hiyo.proto.callback.a<RES> r0 = this.a;
        if (r0 != null) goto L7;
        return true;
    L7:
        return r0.d();
    }
}
