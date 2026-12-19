package com.hiyo.grace.dns.bridge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {
    public static final void a(@NotNull String r0, @NotNull String r1, @Nullable Exception r2) {
        Intrinsics.checkNotNullParameter(r0, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
    }

    public static /* synthetic */ void b(String r0, String r1, Exception r2, int r3, Object r4) {
        if ((r3 & 4) == 0) goto L5;
        r2 = null;
    L5:
        a(r0, r1, r2);
    }
}
