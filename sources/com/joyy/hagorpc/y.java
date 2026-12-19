package com.joyy.hagorpc;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class y implements e {

    @Nullable
    private final e a;

    public y(@Nullable e r1) {
        this.a = r1;
    }

    private final String f(String r3) {
        return '[' + c0.a() + ']' + r3;
    }

    @Override // com.joyy.hagorpc.e
    public void a(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(f(r2), r3, r4);
        return;
    }

    @Override // com.joyy.hagorpc.e
    public void b(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.b(f(r2), r3);
        return;
    }

    @Override // com.joyy.hagorpc.e
    public void c(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.c(f(r2), r3);
        return;
    }

    @Override // com.joyy.hagorpc.e
    public void d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.d(f(r2), r3);
        return;
    }

    @Nullable
    public final e e() {
        return this.a;
    }

    @Override // com.joyy.hagorpc.e
    public boolean isDebuggable() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isDebuggable();
    }

    @NotNull
    public String toString() {
        e r0 = this.a;
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "no basic logger";
    }
}
