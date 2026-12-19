package com.yy.voice.yyvoicemanager;

import android.content.Context;
import com.yy.framework.core.m;
import com.yy.hiyo.voice.base.channelvoice.IKtvLiveServiceExtend;
import com.yy.voice.yyvoicemanager.yyvoicesdk.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements IKtvLiveServiceExtend {

    @Nullable
    private f a;

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Context r3 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "env.context");
        b(r3);
    }

    public void b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        f r0 = this.a;
        if (r0 != null) goto L5;
        r0 = new f(r2);
    L5:
        this.a = r0;
    }
}
