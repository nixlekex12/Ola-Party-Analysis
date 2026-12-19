package com.joyy.hiyo.setting.security.password.ui;

import android.content.res.Resources;
import com.live.party.R;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final /* synthetic */ String a(int r0) {
        return b(r0);
    }

    private static final String b(int r13) {
        Resources r0 = com.yy.base.g.b.getResources();
        if (r13 <= 0) goto L5;
        long r5 = TimeUnit.DAYS.toSeconds(1);
        long r7 = TimeUnit.HOURS.toSeconds(1);
        long r2 = TimeUnit.MINUTES.toSeconds(1);
        long r9 = r13;
        if (r9 < r5) goto L13;
        String r14 = c(r0, R.plurals.x_day_unit_plus, (int) (r9 / r5));
        int r1 = (int) ((r9 % r5) / r7);
        if (r1 <= 0) goto L24;
        String r3 = c(r0, R.plurals.x_hour_unit_plus, r1);
        StringBuilder r4 = new StringBuilder();
    L11:
        r4.append(r14);
        r4.append(' ');
        r4.append(r3);
        return r4.toString();
    L24:
        return r14;
    L13:
        if (r9 < r7) goto L18;
        r14 = c(r0, R.plurals.x_hour_unit_plus, (int) (r9 / r7));
        int r6 = (int) ((r9 % r7) / r2);
        if (r6 <= 0) goto L26;
        r3 = c(r0, R.plurals.x_min_unit_plus, r6);
        r4 = new StringBuilder();
        goto L11
    L26:
        return r14;
    L18:
        if (r9 < r2) goto L23;
        r14 = c(r0, R.plurals.x_min_unit_plus, (int) (r9 / r2));
        int r8 = (int) (r9 % r2);
        if (r8 <= 0) goto L27;
        r3 = c(r0, R.plurals.x_second_unit_plus, r8);
        r4 = new StringBuilder();
        goto L11
    L27:
        return r14;
    L23:
        return c(r0, R.plurals.x_second_unit_plus, r13);
    L5:
        return c(r0, R.plurals.x_day_unit_plus, 1);
    }

    private static final String c(Resources r3, int r4, int r5) {
        String r6 = r3.getQuantityString(r4, r5, new Object[]{Integer.valueOf(r5)});
        Intrinsics.checkNotNullExpressionValue(r6, "resource.getQuantityString(id, quantity, quantity)");
        return r6;
    }
}
