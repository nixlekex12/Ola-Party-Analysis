package com.scwang.smartrefresh.layout.util;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.c1;
import androidx.core.view.o0;
import androidx.core.view.s0;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static void a(View r2, int r3) {
        if ((r2 instanceof ScrollView) == false) goto L6;
        ((ScrollView) r2).fling(r3);
        return;
    L6:
        if ((r2 instanceof AbsListView) == false) goto L9;
        ((AbsListView) r2).fling(r3);
        return;
    L9:
        if ((r2 instanceof WebView) == false) goto L12;
        ((WebView) r2).flingScroll(0, r3);
        return;
    L12:
        if ((r2 instanceof NestedScrollView) == false) goto L15;
        ((NestedScrollView) r2).o(r3);
        return;
    L15:
        if ((r2 instanceof RecyclerView) == false) goto L22;
        ((RecyclerView) r2).fling(0, r3);
        return;
    }

    public static boolean b(View r1) {
        if ((r1 instanceof AbsListView) == false) goto L5;
    L18:
        return true;
    L5:
        if ((r1 instanceof ScrollView) == true) goto L18;
        if ((r1 instanceof c1) == true) goto L18;
        if ((r1 instanceof WebView) == true) goto L18;
        if ((r1 instanceof ViewPager) == true) goto L18;
        if ((r1 instanceof o0) == true) goto L18;
        if ((r1 instanceof s0) == true) goto L18;
        return false;
    }

    public static int c(View r3) {
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        if (r0 != null) goto L5;
        r0 = new ViewGroup.LayoutParams(-1, -2);
    L5:
        int r1 = ViewGroup.getChildMeasureSpec(0, 0, r0.width);
        int r2 = r0.height;
        if (r2 <= 0) goto L8;
        int r4 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
    L9:
        r3.measure(r1, r4);
        return r3.getMeasuredHeight();
    L8:
        r4 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L9
    }

    public static void d(@NonNull AbsListView r0, int r1) {
        r0.scrollListBy(r1);
    }
}
