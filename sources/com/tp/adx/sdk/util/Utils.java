package com.tp.adx.sdk.util;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.tp.adx.common.y;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class Utils {
    public static final AtomicLong a = null;

    static {
        a = new AtomicLong(1);
    }

    public Utils() {
    }

    public static boolean bitMaskContainsFlag(int r0, int r1) {
        if ((r0 & r1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static long generateUniqueId() {
    L2:
        AtomicLong r0 = a;
        long r1 = r0.get();
        long r3 = 1;
        long r5 = r1 + 1;
        if (r5 > 9223372036854775806L) goto L7;
        r3 = r5;
    L7:
        if (r0.compareAndSet(r1, r3) == false) goto L2;
        return r1;
    }

    public static String getRandomPwd(int r6) {
        Random r0 = new Random();
        StringBuilder r1 = new StringBuilder();
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L9;
        int r3 = r0.nextInt(10);
        String r4 = Integer.toString(r3);
        if (r1.length() != 0) goto L7;
        if (r3 <= 0) goto L3;
    L7:
        r1.append(r4);
        r2 = r2 + 1;
        goto L3
    L9:
        return r1.toString();
    }

    public static void hideNavigationBar(Activity r1) {
        Preconditions.checkNotNull(r1);
        Window r2 = r1.getWindow();
        if (r2 == null) goto L6;
        View r3 = r2.getDecorView();
        Preconditions.checkNotNull(r3);
        r3.setSystemUiVisibility(4870);
        Preconditions.checkNotNull(r3);
        r3.setOnSystemUiVisibilityChangeListener(new y(r3));
        return;
    }
}
