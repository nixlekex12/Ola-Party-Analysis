package com.yy.hiyo.channel.component.barrage;

import android.content.Context;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    @Nullable
    public final com.yy.hiyo.channel.component.barrage.ui.a<com.yy.hiyo.channel.base.bean.barrage.a> a(@NotNull Context r3, @NotNull com.yy.hiyo.channel.base.bean.barrage.a r4, @NotNull ViewGroup r5, @NotNull h r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "layer");
        Intrinsics.checkNotNullParameter(r6, "callback");
        int r7 = r4.b();
        if (r7 != 0) goto L5;
        com.yy.hiyo.channel.component.barrage.ui.a<com.yy.hiyo.channel.base.bean.barrage.a> r8 = new com.yy.hiyo.channel.component.barrage.ui.c(r3, r5, r6);
    L9:
        if (r8 != null) goto L12;
        return null;
    L12:
        return r8;
    L5:
        if (r7 == 1) goto L7;
        r8 = null;
        goto L9
    L7:
        r8 = new com.yy.hiyo.channel.component.barrage.ui.b(r3, r5, r6);
        goto L9
    }
}
