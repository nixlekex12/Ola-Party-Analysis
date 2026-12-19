package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ed {

    @NotNull
    public static final kotlin.j a = null;

    public static final class a extends Lambda implements Function0<Handler> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    static {
        a = kotlin.k.b(a.a);
    }

    @JvmStatic
    public static final void a(@NotNull Runnable r1) {
        Intrinsics.checkNotNullParameter(r1, "runnable");
        ((Handler) a.getValue()).post(r1);
    }

    @JvmStatic
    public static final void a(@NotNull Runnable r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "runnable");
        ((Handler) a.getValue()).postDelayed(r1, r2);
    }
}
