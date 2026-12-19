package com.liaoinstan.springview.widget;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.core.view.c1;

/* JADX INFO: loaded from: classes4.dex */
class b {
    static View a(View r3) {
        if (b(r3) == false) goto L6;
        return r3;
    L6:
        if ((r3 instanceof ViewGroup) == false) goto L14;
        ViewGroup r4 = (ViewGroup) r3;
        int r0 = 0;
    L9:
        if (r0 >= r4.getChildCount()) goto L14;
        View r2 = a(r4.getChildAt(r0));
        if (r2 != null) goto L12;
        r0 = r0 + 1;
        goto L9
    L12:
        return r2;
    L14:
        return null;
    }

    static boolean b(View r2) {
        if ((r2 instanceof ListView) == false) goto L5;
        return true;
    L5:
        if ((r2 instanceof ScrollView) == false) goto L7;
        return true;
    L7:
        if ((r2 instanceof c1) == false) goto L9;
        return true;
    L9:
        if ((r2 instanceof WebView) == false) goto L12;
        return true;
    L12:
        if (r2.canScrollVertically(-1) == false) goto L14;
        return true;
    L14:
        if (r2.canScrollVertically(1) == true) goto L23;
        return false;
    L23:
        return true;
    }
}
