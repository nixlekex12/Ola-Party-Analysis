package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class we<T> {

    @Nullable
    public T a;
    public final long b;

    public we(T r1, long r2) {
        this.a = r1;
        this.b = r2;
    }

    public static final void a(we r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a(r1.a);
        r1.a = null;
    }

    @MainThread
    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new hm(this), this.b);
    }

    public abstract void a(@Nullable T r1);
}
