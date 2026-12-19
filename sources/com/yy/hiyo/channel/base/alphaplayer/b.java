package com.yy.hiyo.channel.base.alphaplayer;

import java.text.DecimalFormat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    @NotNull
    public static final String a(long r8) {
        if (r8 > 0) goto L6;
        return "0 B";
    L6:
        double r9 = r8;
        int r1 = (int) (Math.log10(r9) / Math.log10(1024.0d));
        return new DecimalFormat("#,##0.#").format(r9 / Math.pow(1024.0d, r1)) + ' ' + new String[]{"B", "kB", "MB", "GB", "TB"}[r1];
    }
}
