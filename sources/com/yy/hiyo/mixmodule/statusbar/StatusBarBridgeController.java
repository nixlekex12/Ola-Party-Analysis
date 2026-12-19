package com.yy.hiyo.mixmodule.statusbar;

import com.yy.framework.core.k;
import com.yy.framework.core.m;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class StatusBarBridgeController extends k {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    public StatusBarBridgeController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = kotlin.k.b(StatusBarBridgeController$mIsSwitchOn$2.INSTANCE);
        this.b = kotlin.k.b(StatusBarBridgeController$mIsInBlack$2.INSTANCE);
    }
}
