package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class i9 extends s8 {

    @Nullable
    public WeakReference<i8> a;

    public i9(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Nullable
    public final i8 getNativeStrandAd() {
        WeakReference<i8> r0 = this.a;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public final void setNativeStrandAd(@Nullable i8 r2) {
        this.a = new WeakReference(r2);
    }
}
