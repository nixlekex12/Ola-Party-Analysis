package com.yy.hiyo.channel.component.debug;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.cbase.view.BeautyFuzzyView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends k {
    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.what != com.yy.hiyo.channel.b.A) goto L9;
        BeautyFuzzyView.a r0 = BeautyFuzzyView.f;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Long");
        r0.c(((Long) r5).longValue());
        return;
    }
}
