package com.yy.base.memoryrecycle.views;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    public static void a(ViewGroup r1) {
        c(r1, false);
    }

    public static void b(ViewGroup r1) {
        c(r1, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void c(ViewGroup r9, boolean r10) {
        if (r9 != null) goto L4;
        return;
    L4:
        int r0 = r9.getChildCount();
        if (r0 <= 0) goto L53;
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L65;
        View r3 = r9.getChildAt(r2);
        if ((r3 instanceof g) == false) goto L16;
        if (r10 == true) goto L12;
        ((g) r3).onWindowInvisible();
    L52:
        r2 = r2 + 1;
        goto L7
    L12:
        if (r3.getTag(R.id.yy_page_is_unselect_id) != null) goto L52;
        ((g) r3).onWindowRealVisible();
        goto L52
    L16:
        if ((r3 instanceof ViewGroup) == false) goto L40;
        if (r10 == true) goto L19;
        a((ViewGroup) r3);
    L23:
        if (com.yy.base.a.b == false) goto L52;
        if ((r3 instanceof FrameLayout) == false) goto L27;
    L38:
        com.yy.base.a.c("RecycleUtils", "why this view not use his YY view:%s!", new Object[]{r3});
        goto L52
    L27:
        if ((r3 instanceof RelativeLayout) == true) goto L38;
        if ((r3 instanceof LinearLayout) == true) goto L38;
        if ((r3 instanceof ConstraintLayout) == true) goto L38;
        if ((r3 instanceof YYScrollView) == true) goto L38;
        if ((r3 instanceof ViewPager) == true) goto L38;
        if ((r3 instanceof WebView) == false) goto L52;
    L19:
        if (r3.getTag(R.id.yy_page_is_unselect_id) != null) goto L23;
        b((ViewGroup) r3);
        goto L23
    L40:
        if (com.yy.base.a.b == false) goto L52;
        if ((r3 instanceof ImageView) == true) goto L50;
        if ((r3 instanceof Button) == true) goto L50;
        if ((r3 instanceof YYTextView) == true) goto L50;
        if ((r3 instanceof YYEditText) == false) goto L52;
    L50:
        if ((r3 instanceof SVGAImageView) == true) goto L52;
        com.yy.base.a.c("RecycleUtils", "why this view not use his YY view:%s!", new Object[]{r3});
        goto L52
    L65:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int d(ViewGroup r5) {
        int r0 = 0;
        if (r5 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof g) == true) goto L8;
    L10:
        int r1 = r5.getChildCount();
        if (r1 <= 0) goto L30;
        int r2 = 0;
    L13:
        if (r0 >= r1) goto L24;
        KeyEvent.Callback r3 = r5.getChildAt(r0);
        if ((r3 instanceof ViewGroup) == false) goto L18;
        r2 = r2 + d((ViewGroup) r3);
    L22:
        r0 = r0 + 1;
        goto L13
    L18:
        if ((r3 instanceof g) == false) goto L22;
        if (((g) r3).recycleRes() == false) goto L22;
        r2 = r2 + 1;
        goto L22
    L24:
        return r2;
    L30:
        return 0;
    L8:
        if (((g) r5).canRecycleRes() == true) goto L10;
        return 0;
    }
}
