package com.hiyo.grace;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class j0 implements com.hago.kmmbase.g {

    @Nullable
    private final com.hago.kmmbase.g a;

    public j0(@Nullable com.hago.kmmbase.g r1) {
        this.a = r1;
    }

    private final String q(Object r3) {
        return "[GRACE_" + com.hiyo.grace.common.k.b() + ']' + r3;
    }

    @Override // com.hago.kmmbase.g
    public void d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        com.hago.kmmbase.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.d(q(r2), r3);
        return;
    }

    @Override // com.hago.kmmbase.g
    public void e(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        com.hago.kmmbase.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.e(q(r2), r3, r4);
        return;
    }

    @Override // com.hago.kmmbase.g
    public void i(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        com.hago.kmmbase.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(q(r2), r3);
        return;
    }
}
