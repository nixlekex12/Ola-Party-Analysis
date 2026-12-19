package com.yy.hiyo.mixmodule.discover;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends k {

    @NotNull
    private final k a;

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = new a(getEnvironment());
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r2) {
        this.a.handleMessage(r2);
    }
}
