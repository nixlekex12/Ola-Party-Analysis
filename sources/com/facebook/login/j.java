package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import com.facebook.internal.r0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class j extends r0 {
    public j(@NotNull Context r9, @NotNull LoginClient.Request r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "request");
        super(r9, 65536, 65537, 20121101, r10.getApplicationId(), r10.getNonce());
    }

    @Override // com.facebook.internal.r0
    protected void e(@NotNull Bundle r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }
}
