package com.yy.appbase.util;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @JvmStatic
    @NotNull
    public static final String a(long r5) {
        if (r5 >= 0) goto L5;
        r5 = 0;
    L5:
        int r2 = R.string.title_distance_m;
        if (r5 >= 100) goto L10;
        StringBuilder r6 = new StringBuilder();
        String r7 = "<100";
    L8:
        r6.append(r7);
        r6.append(x0.k(r2));
        return r6.toString();
    L10:
        if (r5 >= 1000) goto L13;
        StringBuilder r0 = new StringBuilder();
    L12:
        r0.append(r5);
        r0.append(x0.k(r2));
        return r0.toString();
    L13:
        r2 = R.string.title_distance_km;
        if (r5 > 100000) goto L16;
        r0 = new StringBuilder();
        r5 = kotlin.math.a.c(r5 / ((double) 1000));
        goto L12
    L16:
        r6 = new StringBuilder();
        r7 = ">100";
        goto L8
    }
}
