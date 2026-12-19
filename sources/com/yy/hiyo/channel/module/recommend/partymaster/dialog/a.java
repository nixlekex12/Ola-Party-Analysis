package com.yy.hiyo.channel.module.recommend.partymaster.dialog;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends k {
    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.what);
    L6:
        int r0 = com.yy.hiyo.channel.module.recommend.base.b.a;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.intValue() != r0) goto L13;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        new c(r1).show();
        return;
    L13:
        return;
    L5:
        r4 = null;
        goto L6
    }
}
