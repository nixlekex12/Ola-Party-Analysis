package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(9)
public final class c {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PullToRefreshBase.Orientation.values().length];
            a = r0;
            r0[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static boolean a(View r1) {
        if (r1.getOverScrollMode() == 2) goto L5;
        return true;
    L5:
        return false;
    }

    public static void b(PullToRefreshBase<?> r3, int r4, int r5, int r6, int r7, int r8, int r9, float r10, boolean r11) {
        if (a.a[r3.getPullToRefreshScrollDirection().ordinal()] == 1) goto L5;
        r5 = r7;
        int r12 = r3.getScrollY();
        r4 = r6;
    L7:
        if (r3.M() == true) goto L9;
        return;
    L9:
        if (r3.T() == true) goto L40;
        PullToRefreshBase.Mode r13 = r3.getMode();
        if (r13.permitsPullToRefresh() == false) goto L34;
        if (r11 == true) goto L34;
        if (r4 == 0) goto L34;
        int r14 = r4 + r5;
        if (r14 >= (0 - r9)) goto L23;
        if (r13.showHeaderLoadingLayout() == false) goto L41;
        if (r12 != 0) goto L20;
        r3.m0(PullToRefreshBase.State.OVERSCROLLING, new boolean[0]);
    L20:
        int r15 = r12 + r14;
    L21:
        r3.setHeaderScroll((int) (r10 * r15));
        return;
    L41:
        return;
    L23:
        if (r14 <= (r8 + r9)) goto L30;
        if (r13.showFooterLoadingLayout() == false) goto L43;
        if (r12 != 0) goto L28;
        r3.m0(PullToRefreshBase.State.OVERSCROLLING, new boolean[0]);
    L28:
        r15 = (r12 + r14) - r8;
        goto L21
    L43:
        return;
    L30:
        if (Math.abs(r14) > r9) goto L32;
    L33:
        r3.m0(PullToRefreshBase.State.RESET, new boolean[0]);
        return;
    L32:
        if (Math.abs(r14 - r8) <= r9) goto L33;
        return;
    L34:
        if (r11 == true) goto L36;
        return;
    L36:
        if (PullToRefreshBase.State.OVERSCROLLING != r3.getState()) goto L47;
        r3.m0(PullToRefreshBase.State.RESET, new boolean[0]);
        return;
    L47:
        return;
    L40:
        return;
    L5:
        r12 = r3.getScrollX();
        goto L7
    }

    public static void c(PullToRefreshBase<?> r9, int r10, int r11, int r12, int r13, int r14, boolean r15) {
        b(r9, r10, r11, r12, r13, r14, 0, 1.0f, r15);
    }

    public static void d(PullToRefreshBase<?> r7, int r8, int r9, int r10, int r11, boolean r12) {
        c(r7, r8, r9, r10, r11, 0, r12);
    }
}
