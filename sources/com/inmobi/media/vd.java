package com.inmobi.media;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.UiThread;
import java.util.HashMap;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"UseSparseArrays"})
public final class vd {

    @NotNull
    public final td a;

    @NotNull
    public final HashMap<Byte, Timer> b;

    public vd(@NotNull td r2) {
        Intrinsics.checkNotNullParameter(r2, "timeOutInformer");
        this.a = r2;
        this.b = new HashMap();
    }

    public static final void a(vd r1, byte r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.a(r2);
    }

    @UiThread
    public final void a(byte r3) {
        Intrinsics.checkNotNullExpressionValue("vd", "TAG");
        Intrinsics.o("Cancelling timer ", Byte.valueOf(r3));
        Timer r0 = this.b.get(Byte.valueOf(r3));
        if (r0 == null) goto L6;
        r0.cancel();
        this.b.remove(Byte.valueOf(r3));
        return;
    }

    public final void b(final byte r3) {
        new Handler(Looper.getMainLooper()).post(new yl(this, r3));
    }
}
