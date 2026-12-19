package com.yy.hiyo.http;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.m;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class HttpRpcService {
    public HttpRpcService() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ d b(HttpRpcService r7, Method r8, String r9, Object r10, Class r11, Map r12, Function1 r13, int r14, Object r15) {
        if (r15 != null) goto L12;
        if ((r14 & 16) == 0) goto L6;
        r12 = j0.h();
    L6:
        Map r5 = r12;
        if ((r14 & 32) == 0) goto L10;
        r13 = HttpRpcService$createRpc$1.INSTANCE;
    L10:
        return r7.a(r8, r9, r10, r11, r5, r13);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRpc");
    }

    private final a c() {
        AccountInfo r0 = m.q().n();
        return j.a(r0.uuid, r0.token, r0.sessionKey);
    }

    @NotNull
    public <REQ, RES extends BaseRes> d<REQ, RES> a(@NotNull Method r10, @NotNull String r11, REQ r12, @NotNull Class<RES> r13, @NotNull Map<String, String> r14, @NotNull Function1<? super Map<String, String>, ? extends Map<String, String>> r15) {
        Intrinsics.checkNotNullParameter(r10, "method");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r13, "resClass");
        Intrinsics.checkNotNullParameter(r14, "header");
        Intrinsics.checkNotNullParameter(r15, "interceptRequest");
        a r1 = c();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.a();
    L6:
        a r4 = c();
        if (r4 == null) goto L10;
        r2 = r4.b();
    L10:
        return new InnerRpcCall(r10, new k(r3, r2, "ikxd"), r11, r12, r13, r14, r15);
    L5:
        r3 = null;
        goto L6
    }
}
