package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g {

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.payapi.bean.b> a;
    private final int b;

    public g(@NotNull List<com.yy.mobile.framework.revenuesdk.payapi.bean.b> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a = r2;
        this.b = r3;
    }
}
