package com.joyy.hagorpc.birdge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.RPCManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        RPCManager.d.G().d(r2, r3);
    }

    public final void b(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        RPCManager.d.G().e(r3, r4, null);
    }

    public final void c(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        RPCManager.d.G().i(r2, r3);
    }

    public final void d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        RPCManager.d.G().w(r2, r3);
    }
}
