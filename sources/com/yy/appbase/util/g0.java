package com.yy.appbase.util;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import androidx.appcompat.widget.w0;
import androidx.appcompat.widget.x0;
import androidx.appcompat.widget.y0;
import androidx.appcompat.widget.z0;

/* JADX INFO: loaded from: classes5.dex */
public class g0 {
    public static int a(String r2, TextView r3, int r4, int r5, String r6) {
        StaticLayout r0 = b(r3, r4, r2);
        if (r0.getLineCount() < r5) goto L16;
        int r1 = r0.getLineEnd(r5 - 1);
        if (r1 <= r2.length()) goto L8;
        r1 = r2.length() - 1;
    L8:
        if (r1 > 0) goto L10;
        return 0;
    L10:
        r2 = r2.substring(0, r1);
        if (b(r3, r4, r2 + r6).getLineCount() <= r5) goto L16;
        r1 = r2.length() - 1;
        if (r1 > 0) goto L10;
        return 0;
    L16:
        return r2.length();
    }

    public static StaticLayout b(TextView r2, int r3, String r4) {
        int r5 = (r3 - r2.getCompoundPaddingLeft()) - r2.getCompoundPaddingRight();
        if (Build.VERSION.SDK_INT < 23) goto L6;
        return d(r2, r4, r5);
    L6:
        return c(r2, r4, r5);
    }

    private static StaticLayout c(TextView r13, String r14, int r15) {
        return new StaticLayout(r14, 0, r14.length(), r13.getPaint(), r15, Layout.Alignment.ALIGN_NORMAL, r13.getLineSpacingMultiplier(), r13.getLineSpacingExtra(), r13.getIncludeFontPadding(), r13.getEllipsize(), r15);
    }

    @RequiresApi
    private static StaticLayout d(TextView r3, String r4, int r5) {
        StaticLayout.Builder r6 = b1.a(z0.a(x0.a(w0.a(e1.a(v0.a(u0.a(r4, 0, r4.length(), r3.getPaint(), r5), Layout.Alignment.ALIGN_NORMAL), TextDirectionHeuristics.FIRSTSTRONG_LTR), r3.getLineSpacingExtra(), r3.getLineSpacingMultiplier()), r3.getIncludeFontPadding()), y0.a(r3)), a1.a(r3));
        if (r3.getMaxLines() != (-1)) goto L5;
        int r0 = Integer.MAX_VALUE;
    L6:
        StaticLayout.Builder r7 = c1.a(r6, r0);
        if (Build.VERSION.SDK_INT < 26) goto L10;
        e0.a(r7, d0.a(r3));
    L10:
        if (r3.getEllipsize() == null) goto L15;
        if (r3.getKeyListener() != null) goto L15;
        f0.a(com.google.android.material.internal.a.a(r7, r3.getEllipsize()), r5);
    L15:
        return d1.a(r7);
    L5:
        r0 = r3.getMaxLines();
        goto L6
    }
}
