package com.joyy.hagorpc.birdge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.internal.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @NotNull
    public final String a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        return f0.a.f(r2);
    }
}
