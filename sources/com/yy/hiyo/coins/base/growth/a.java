package com.yy.hiyo.coins.base.growth;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final int a;

    @Nullable
    private WeakReference<View> b;

    public a(int r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "main");
        this.a = r2;
        this.b = new WeakReference(r3);
    }

    @Nullable
    public final View a() {
        WeakReference<View> r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public final int b() {
        return this.a;
    }
}
