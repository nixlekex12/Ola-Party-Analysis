package com.tradplus.ads.common.util;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.tradplus.ads.common.Preconditions;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class Utils {
    private static final AtomicLong sNextGeneratedId = null;

    static {
        sNextGeneratedId = new AtomicLong(1);
    }

    public Utils() {
    }

    public static boolean bitMaskContainsFlag(int r0, int r1) {
        if ((r0 & r1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    static View.OnSystemUiVisibilityChangeListener createHideNavigationListener(final View r1) {
        Preconditions.checkNotNull(r1);
        return new AnonymousClass1(r1);
    }

    public static long generateUniqueId() {
    L2:
        AtomicLong r0 = sNextGeneratedId;
        long r1 = r0.get();
        long r3 = 1;
        long r5 = r1 + 1;
        if (r5 > 9223372036854775806L) goto L7;
        r3 = r5;
    L7:
        if (r0.compareAndSet(r1, r3) == false) goto L2;
        return r1;
    }

    static void hideNavigation(View r1) {
        Preconditions.checkNotNull(r1);
        r1.setSystemUiVisibility(4870);
    }

    public static void hideNavigationBar(Activity r1) {
        Preconditions.checkNotNull(r1);
        Window r2 = r1.getWindow();
        if (r2 == null) goto L6;
        View r3 = r2.getDecorView();
        hideNavigation(r3);
        r3.setOnSystemUiVisibilityChangeListener(createHideNavigationListener(r3));
        return;
    }
}
