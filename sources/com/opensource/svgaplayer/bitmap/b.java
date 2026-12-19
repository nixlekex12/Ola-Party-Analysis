package com.opensource.svgaplayer.bitmap;

import android.graphics.BitmapFactory;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final int a(@NotNull BitmapFactory.Options r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "options");
        Pair r7 = o.a(Integer.valueOf(r4.outHeight), Integer.valueOf(r4.outWidth));
        int r0 = ((Number) r7.component1()).intValue();
        int r8 = ((Number) r7.component2()).intValue();
        int r1 = 1;
        if (r6 <= 0) goto L14;
        if (r5 <= 0) goto L14;
        if (r0 > r6) goto L8;
        if (r8 <= r5) goto L14;
    L8:
        int r2 = r0 / 2;
        int r9 = r8 / 2;
    L10:
        if ((r2 / r1) < r6) goto L14;
        if ((r9 / r1) < r5) goto L14;
        r1 = r1 * 2;
    L14:
        return r1;
    }
}
