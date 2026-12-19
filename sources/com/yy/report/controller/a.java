package com.yy.report.controller;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.d0;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a extends com.yy.framework.core.k {
    public a(@Nullable m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        if (r4.what != d0.f) goto L6;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");
        com.yy.hiyo.report.base.a r0 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
        com.yy.hiyo.report.base.a.C2307a.a(r0, (String) r5, null, 2, null);
        return;
    }
}
