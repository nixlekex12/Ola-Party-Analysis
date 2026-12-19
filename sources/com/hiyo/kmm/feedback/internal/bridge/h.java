package com.hiyo.kmm.feedback.internal.bridge;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    @NotNull
    public final String a() {
        String r0 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "randomUUID().toString()");
        return r0;
    }
}
