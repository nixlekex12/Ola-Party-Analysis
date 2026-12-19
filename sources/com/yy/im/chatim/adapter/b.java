package com.yy.im.chatim.adapter;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends AbsMsgAdapter {
    public b(@NotNull com.yy.im.chatim.e r2, @NotNull List<com.yy.hiyo.im.base.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "msgModel");
        Intrinsics.checkNotNullParameter(r3, "listeners");
        super(r2, r3);
    }
}
