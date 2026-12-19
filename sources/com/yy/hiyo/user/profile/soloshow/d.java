package com.yy.hiyo.user.profile.soloshow;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements c {

    @NotNull
    private final String a;

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
