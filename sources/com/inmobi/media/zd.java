package com.inmobi.media;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zd {

    @NotNull
    public static final zd a = null;

    static {
        a = new zd();
    }

    public zd() {
    }

    @NotNull
    public final String a() {
        String r0 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "randomUUID().toString()");
        return r0;
    }
}
