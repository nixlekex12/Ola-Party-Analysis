package com.joyy.hagorpc.birdge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.internal.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @Nullable
    public final byte[] a(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return f.a.b(r2);
    }
}
