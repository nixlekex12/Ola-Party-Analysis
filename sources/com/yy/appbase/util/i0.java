package com.yy.appbase.util;

import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 {

    @NotNull
    public static final i0 a = null;

    @NotNull
    private static final int[] b = null;

    @NotNull
    private static final int[] c = null;

    @NotNull
    private static final int[] d = null;

    static {
        a = new i0();
        b = new int[]{20, 19, 21, 20, 21, 22, 23, 23, 23, 24, 23, 22};
        c = new int[]{R.string.capricorn, R.string.aquarius, R.string.pisces, R.string.aries, R.string.taurus, R.string.gemini, R.string.cancer, R.string.leo, R.string.virgo, R.string.libra, R.string.scorpio, R.string.sagittarius, R.string.capricorn};
        d = new int[]{R.drawable.icon_zodiac_capricorn, R.drawable.icon_zodiac_aquarius, R.drawable.icon_zodiac_pisces, R.drawable.icon_zodiac_aries, R.drawable.icon_zodiac_taurus, R.drawable.icon_zodiac_gemini, R.drawable.icon_zodiac_cancer, R.drawable.icon_zodiac_leo, R.drawable.icon_zodiac_virgo, R.drawable.icon_zodiac_libra, R.drawable.icon_zodiac_scorpio, R.drawable.icon_zodiac_sagittarius, R.drawable.icon_zodiac_capricorn};
    }

    private i0() {
    }

    private final int c(String r5) {
        if (com.yy.base.utils.r.e(r5) == false) goto L15;
        return 0;
    L15:
        Date r0 = com.yy.base.utils.m.g(r5, "yyyy-MM-dd");     // Catch: Exception -> L12
        if (r0 != null) goto L8;
        r0 = com.yy.base.utils.m.g(r5, "yyyy - MM - dd");     // Catch: Exception -> L12
    L8:
        Calendar r6 = Calendar.getInstance();     // Catch: Exception -> L12
        r6.setTime(r0);     // Catch: Exception -> L12
        int r1 = r6.get(2);     // Catch: Exception -> L12
        int r2 = r1 + 1;     // Catch: Exception -> L12
        if (r6.get(5) < b[r1]) goto L11;
        return r2;
    L11:
        return r2 - 1;
    L12:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    @NotNull
    public final String a(@Nullable String r2) {
        int r3 = c(r2);
        if (r3 >= 0) goto L5;
    L6:
        r3 = 0;
    L7:
        String r4 = x0.k(c[r3]);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(mZodiacTexts[index])");
        return r4;
    L5:
        if (r3 < c.length) goto L7;
        goto L6
    }

    public final int b(@Nullable String r2) {
        int r3 = c(r2);
        if (r3 >= 0) goto L5;
    L6:
        r3 = 0;
    L8:
        return d[r3];
    L5:
        if (r3 < d.length) goto L8;
        goto L6
    }
}
