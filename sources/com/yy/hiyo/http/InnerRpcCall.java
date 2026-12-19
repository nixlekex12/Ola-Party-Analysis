package com.yy.hiyo.http;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.http.BaseRes;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class InnerRpcCall<REQ, RES extends BaseRes> extends RealHGHttpRpcCall<REQ, RES> {

    @NotNull
    private final k j;

    public InnerRpcCall(@NotNull Method r14, @NotNull final k r15, @NotNull String r16, REQ r17, @NotNull Class<RES> r18, @NotNull Map<String, String> r19, @NotNull final Function1<? super Map<String, String>, ? extends Map<String, String>> r20) {
        Intrinsics.checkNotNullParameter(r14, "method");
        Intrinsics.checkNotNullParameter(r15, "token");
        Intrinsics.checkNotNullParameter(r16, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r18, "resClass");
        Intrinsics.checkNotNullParameter(r19, "header");
        Intrinsics.checkNotNullParameter(r20, "interceptRequest");
        super(r14, r16, r17, r18, r19, new AnonymousClass1(r15, r20), AnonymousClass2.INSTANCE, AnonymousClass3.INSTANCE, AnonymousClass4.INSTANCE);
        this.j = r15;
    }
}
