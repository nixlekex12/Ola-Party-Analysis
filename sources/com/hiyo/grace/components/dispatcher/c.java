package com.hiyo.grace.components.dispatcher;

import com.hiyo.grace.a0;
import com.hiyo.grace.dispatcher.backup.HostBackupService;
import com.hiyo.grace.dispatcher.host.f;
import com.hiyo.grace.n0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c extends com.hiyo.grace.dispatcher.host.b implements n0.a {
    public c(@NotNull Object r2, @NotNull com.hiyo.grace.dispatcher.host.c r3, @NotNull a0 r4, @Nullable HostBackupService r5) {
        Intrinsics.checkNotNullParameter(r2, "dispatcherId");
        Intrinsics.checkNotNullParameter(r3, "configProvider");
        Intrinsics.checkNotNullParameter(r4, "graceContext");
        super(r2, r3, r4, r5);
        n0 r6 = r4.q();
        if (r6 == null) goto L6;
        r6.f(r4, this);
        return;
    }

    @Override // com.hiyo.grace.n0.a
    public void b(@NotNull a0 r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "host");
        HostBackupService r0 = o();
        if (r0 == null) goto L6;
        r0.b(r2, r3, r4);
        return;
    }

    @Override // com.hiyo.grace.n0.a
    public void m(@NotNull a0 r9, @NotNull String r10, @NotNull String r11, @NotNull Throwable r12, long r13) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r11, "host");
        Intrinsics.checkNotNullParameter(r12, "e");
        HostBackupService r1 = o();
        if (r1 == null) goto L6;
        r1.m(r9, r10, r11, r12, r13);
        return;
    }

    @Override // com.hiyo.grace.dispatcher.host.b
    @NotNull
    protected String q() {
        return "key_random_percent";
    }

    @Override // com.hiyo.grace.dispatcher.host.b
    @NotNull
    protected f s(@NotNull Object r8, @NotNull List<com.hiyo.grace.dispatcher.bean.a> r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "dispatcherId");
        Intrinsics.checkNotNullParameter(r9, "hostItemList");
        return new com.hiyo.grace.dispatcher.b(r8, n(), o(), r9, r10);
    }
}
