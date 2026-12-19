package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.UiThread;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ae<T> extends m1<com.inmobi.ads.controllers.a> {
    public ae(@NotNull com.inmobi.ads.controllers.a r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "obj");
        super(r2, r3);
    }

    public static final void a(ae r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a(r2);
    }

    @UiThread
    public abstract void a(T r1);

    public final void b(final T r3) {
        new Handler(Looper.getMainLooper()).post(new sf(this, r3));
    }
}
