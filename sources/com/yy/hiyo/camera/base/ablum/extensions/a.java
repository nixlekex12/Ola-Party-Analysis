package com.yy.hiyo.camera.base.ablum.extensions;

import android.content.Context;
import android.text.format.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    @NotNull
    public static final String a(long r1, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Calendar r0 = Calendar.getInstance(Locale.ENGLISH);
        r0.setTimeInMillis(r1);
        return DateFormat.format(c(r3) + " HH:mm", r0).toString();
    }

    @NotNull
    public static final String b(long r8) {
        if (r8 > 0) goto L6;
        return "0 B";
    L6:
        double r9 = r8;
        int r1 = (int) (Math.log10(r9) / Math.log10(1024.0d));
        return new DecimalFormat("#,##0.#").format(r9 / Math.pow(1024.0d, r1)) + ' ' + new String[]{"B", "kB", "MB", "GB", "TB"}[r1];
    }

    private static final String c(Context r7) {
        java.text.DateFormat r8 = DateFormat.getDateFormat(r7);
        Intrinsics.f(r8, "null cannot be cast to non-null type java.text.SimpleDateFormat");
        String r9 = ((SimpleDateFormat) r8).toLocalizedPattern();
        Intrinsics.checkNotNullExpressionValue(r9, "pattern");
        String r1 = r9.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String r10 = h.J(r1, " ", "", false, 4, null);
        int r0 = r10.hashCode();
        if (r0 == 1120713145) goto L18;
        if (r0 == 1406032249) goto L14;
        if (r0 == 1465729017) goto L10;
    L19:
        return "dd.MM.yyyy";
    L10:
        if (r10.equals("dd/mm/y") == false) goto L19;
        return "dd/MM/yyyy";
    L14:
        if (r10.equals("y-mm-dd") == false) goto L19;
        return "yyyy-MM-dd";
    L18:
        if (r10.equals("mm/dd/y") == false) goto L19;
        return "MM/dd/yyyy";
    }
}
