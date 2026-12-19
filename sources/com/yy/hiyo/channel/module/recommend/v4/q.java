package com.yy.hiyo.channel.module.recommend.v4;

import android.os.Message;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends com.yy.hiyo.mvp.base.r {
    public q(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r2) {
        super.handleMessage(r2);
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.what);
    L6:
        int r0 = com.yy.hiyo.channel.b.g;
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.intValue() != r0) goto L13;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.a1);
        return;
    L13:
        return;
    L5:
        r3 = null;
        goto L6
    }
}
