package com.yy.base.utils;

import com.live.party.R;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class y1 {
    public static int a(String r8) {
        int[] r0 = {20, 19, 21, 20, 21, 22, 23, 23, 23, 24, 23, 22};     // Catch: Exception -> L10
        Date r2 = m.g(r8, "yyyy-MM-dd");     // Catch: Exception -> L10
        if (r2 != null) goto L6;
        r2 = m.g(r8, "yyyy - MM - dd");     // Catch: Exception -> L10
    L6:
        Calendar r9 = Calendar.getInstance();     // Catch: Exception -> L10
        r9.setTime(r2);     // Catch: Exception -> L10
        int r3 = r9.get(2);     // Catch: Exception -> L10
        int r4 = r3 + 1;     // Catch: Exception -> L10
        if (r9.get(5) < r0[r3]) goto L9;
        return r4;
    L9:
        return r4 - 1;
    L10:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static int b(String r1) {
        int r2 = a(r1);
        if (r2 >= 0) goto L5;
        return 0;
    L5:
        if (r2 <= 12) goto L8;
        return 0;
    L8:
        return new int[]{R.string.capricorn, R.string.aquarius, R.string.pisces, R.string.aries, R.string.taurus, R.string.gemini, R.string.cancer, R.string.leo, R.string.virgo, R.string.libra, R.string.scorpio, R.string.sagittarius, R.string.capricorn}[r2];
    }
}
