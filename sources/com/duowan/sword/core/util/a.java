package com.duowan.sword.core.util;

import com.duowan.sword.plugin.s;
import com.duowan.sword.utils.i;
import com.yy.pushsvc.BuildConfig;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final Random b = null;

    static {
        a = new a();
        b = new Random();
    }

    private a() {
    }

    private final boolean a(String r3, int r4) {
        if (d(i.d("sampling_rate_" + r3, 0.001f)) == true) goto L7;
        s.f("SamplingUtils", "[plugin: %s] sample Off", new Object[]{r3});
        return false;
    L7:
        return b(r3, r4);
    }

    private final boolean b(String r13, int r14) {
        if (r14 > 0) goto L5;
        return true;
    L5:
        long r7 = System.currentTimeMillis();
        String r9 = "sample_time_" + r13;
        long r4 = i.h(r9, 0);
        if (r4 > 0) goto L8;
    L13:
        s.f("SamplingUtils", "[tag: %s] sampling ", new Object[]{r13});
        i.p(r9, r7);
        return true;
    L8:
        if (r7 >= r4) goto L10;
    L11:
        s.f("SamplingUtils", "[tag: %s] not expired can not sample", new Object[]{r13});
        return false;
    L10:
        if (c(r7, r4, r14) == true) goto L13;
        goto L11
    }

    private final boolean c(long r1, long r3, int r5) {
        if (((((r1 - r3) / ((long) 1000)) / ((long) BuildConfig.VERSION_CODE)) / ((long) 24)) <= r5) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean d(float r2) {
        if (r2 < b.nextFloat()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean e(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "pluginName");
        if (r4 != 0) goto L8;
        int r5 = 0;
    L6:
        return a(r3, r5);
    L8:
        if (r4 != 1) goto L12;
        return a(r3, 1);
    L12:
        if (r4 == 2) goto L14;
        if (r4 != 3) goto L18;
        r5 = 10;
        goto L6
    L18:
        if (r4 != 4) goto L21;
        r5 = 30;
        goto L6
    L21:
        throw new UnsupportedOperationException("not supported level: " + r4);
    L14:
        return a(r3, 3);
    }
}
