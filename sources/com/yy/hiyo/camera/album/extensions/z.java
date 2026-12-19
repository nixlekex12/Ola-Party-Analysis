package com.yy.hiyo.camera.album.extensions;

import android.graphics.Color;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class z {
    public static final int a(int r4) {
        if (r4 != (-16777216)) goto L5;
        return -16777216;
    L5:
        if (r4 == (-1)) goto L11;
        float[] r1 = new float[3];
        Color.colorToHSV(r4, r1);
        float[] r5 = f(r1);
        float r2 = r5[2] - (8 / 100.0f);
        r5[2] = r2;
        if (r2 >= 0.0f) goto L10;
        r5[2] = 0.0f;
    L10:
        return Color.HSVToColor(e(r5));
    L11:
        return -2105377;
    }

    public static final int b(int r1) {
        if (r1 != 3) goto L5;
        return 180;
    L5:
        if (r1 != 6) goto L7;
        return 90;
    L7:
        if (r1 == 8) goto L9;
        return 0;
    L9:
        return 270;
    }

    public static final int c(int r2) {
        if (((((Color.red(r2) * 299) + (Color.green(r2) * 587)) + (Color.blue(r2) * 114)) / 1000) < 149) goto L5;
        return -13421773;
    L5:
        return -1;
    }

    @NotNull
    public static final String d(int r10) {
        StringBuilder r0 = new StringBuilder(8);
        int r1 = r10 / BuildConfig.VERSION_CODE;
        int r2 = (r10 % BuildConfig.VERSION_CODE) / 60;
        int r3 = r10 % 60;
        if (r10 < 3600) goto L5;
        kotlin.jvm.internal.d0 r11 = kotlin.jvm.internal.d0.a;
        String r12 = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r1)}, 1));
        Intrinsics.checkNotNullExpressionValue(r12, "format(locale, format, *args)");
        r0.append(r12);
        r0.append(":");
    L5:
        kotlin.jvm.internal.d0 r13 = kotlin.jvm.internal.d0.a;
        String r14 = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r2)}, 1));
        Intrinsics.checkNotNullExpressionValue(r14, "format(locale, format, *args)");
        r0.append(r14);
        r0.append(":");
        String r15 = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r3)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(locale, format, *args)");
        r0.append(r15);
        String r16 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r16, "sb.toString()");
        return r16;
    }

    private static final float[] e(float[] r10) {
        float r1 = r10[0];
        float r3 = r10[1];
        float r11 = r10[2];
        if (r11 >= 0.5d) goto L5;
        float r5 = r11;
    L6:
        float r4 = r3 * r5;
        float r12 = r11 + r4;
        return new float[]{r1, (2.0f * r4) / r12, r12};
    L5:
        r5 = 1 - r11;
        goto L6
    }

    private static final float[] f(float[] r8) {
        float r1 = r8[0];
        float r3 = r8[1];
        float r9 = r8[2];
        float r6 = (2.0f - r3) * r9;
        float r4 = r3 * r9;
        float r10 = 1.0f;
        if (r6 >= 1.0f) goto L5;
        float r7 = r6;
    L6:
        float r5 = r4 / r7;
        if (r5 > 1.0f) goto L11;
        r10 = r5;
    L11:
        return new float[]{r1, r10, r6 / 2.0f};
    L5:
        r7 = 2.0f - r6;
        goto L6
    }

    @NotNull
    public static final String g(int r1) {
        if (r1 != 90) goto L5;
        int r2 = 6;
    L13:
        return String.valueOf(r2);
    L5:
        if (r1 != 180) goto L7;
        r2 = 3;
        goto L13
    L7:
        if (r1 == 270) goto L9;
        r2 = 1;
        goto L13
    L9:
        r2 = 8;
        goto L13
    }

    @NotNull
    public static final String h(int r3) {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r4 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(r3 & 16777215)}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        String r5 = r4.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toUpperCase()");
        return r5;
    }
}
