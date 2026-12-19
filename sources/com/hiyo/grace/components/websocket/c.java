package com.hiyo.grace.components.websocket;

import com.hiyo.grace.a0;
import com.hiyo.grace.dispatcher.backup.HostBackupService;
import com.hiyo.grace.dispatcher.host.f;
import com.hiyo.grace.exception.UnknownException;
import com.hiyo.grace.n0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c extends com.hiyo.grace.dispatcher.host.b implements n0.b {

    @NotNull
    private final a g;

    public c(@NotNull Object r2, @NotNull a r3, @NotNull com.hiyo.grace.dispatcher.host.c r4, @NotNull a0 r5, @Nullable HostBackupService r6) {
        Intrinsics.checkNotNullParameter(r2, "dispatcherId");
        Intrinsics.checkNotNullParameter(r3, "websocketContext");
        Intrinsics.checkNotNullParameter(r4, "configProvider");
        Intrinsics.checkNotNullParameter(r5, "graceContext");
        super(r2, r4, r5, r6);
        this.g = r3;
        n0 r7 = r5.q();
        if (r7 == null) goto L6;
        r7.g(r5, this);
        return;
    }

    @Override // com.hiyo.grace.n0.b
    public void c(@NotNull a0 r14, @NotNull String r15, @NotNull String r16, @NotNull String r17, boolean r18, @Nullable Throwable r19, long r20) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, "lib");
        Intrinsics.checkNotNullParameter(r16, "host");
        Intrinsics.checkNotNullParameter(r17, RemoteMessageConst.Notification.URL);
        if (r18 == true) goto L10;
        HostBackupService r0 = o();
        if (r0 == null) goto L10;
        if (r19 != null) goto L8;
        Throwable r4 = new UnknownException(r19);
    L9:
        r0.m(r14, r17, r16, r4, r20);
        goto L10
    L8:
        r4 = r19;
    L10:
        f r1 = f(r16);
        if ((r1 instanceof n0.b) == false) goto L14;
        ((n0.b) r1).c(r14, r15, r16, r17, r18, r19, r20);
        return;
    }

    @Override // com.hiyo.grace.n0.b
    public void i(@NotNull a0 r3, @NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "lib");
        Intrinsics.checkNotNullParameter(r5, "host");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        HostBackupService r0 = o();
        if (r0 == null) goto L5;
        r0.b(r3, r6, r5);
    L5:
        f r1 = f(r5);
        if ((r1 instanceof n0.b) == false) goto L9;
        ((n0.b) r1).i(r3, r4, r5, r6);
        return;
    }

    @Override // com.hiyo.grace.n0.b
    public void l(@NotNull a0 r14, @NotNull String r15, @NotNull String r16, @NotNull String r17, boolean r18, long r19, @Nullable String r21) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, "lib");
        Intrinsics.checkNotNullParameter(r16, "host");
        Intrinsics.checkNotNullParameter(r17, RemoteMessageConst.Notification.URL);
        if (r18 == true) goto L8;
        HostBackupService r0 = o();
        if (r0 == null) goto L8;
        r0.m(r14, r17, r16, new Exception(r21), r19);
    L8:
        f r1 = f(r16);
        if ((r1 instanceof n0.b) == false) goto L12;
        ((n0.b) r1).l(r14, r15, r16, r17, r18, r19, r21);
        return;
    }

    @Override // com.hiyo.grace.dispatcher.host.b
    @NotNull
    protected String q() {
        return "websocket_random_percent";
    }

    @Override // com.hiyo.grace.dispatcher.host.b
    @NotNull
    protected f s(@NotNull Object r9, @NotNull List<com.hiyo.grace.dispatcher.bean.a> r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "dispatcherId");
        Intrinsics.checkNotNullParameter(r10, "hostItemList");
        return new b(r9, n(), this.g, o(), r10, r11);
    }
}
