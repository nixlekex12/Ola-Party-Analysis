package com.yy.hiyo.plugintools.budredhead.callback;

import android.content.Context;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class d extends YYConstraintLayout {
    public d(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public static /* synthetic */ void s3(d r0, int r1, com.yy.hiyo.dyres.inner.d r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        r0.r3(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLeftIcon");
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void r3(int r1, @Nullable com.yy.hiyo.dyres.inner.d r2) {
    }

    public void setBgRes(int r1) {
    }

    public abstract void setData(@NotNull String r1);
}
