package com.scwang.smartrefresh.layout.util;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.api.h;
import com.scwang.smartrefresh.layout.api.i;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    static class a implements AppBarLayout.OnOffsetChangedListener {
        final /* synthetic */ com.scwang.smartrefresh.layout.listener.a a;
        final /* synthetic */ i b;

        a(com.scwang.smartrefresh.layout.listener.a r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout r6, int r7) {
            com.scwang.smartrefresh.layout.listener.a r0 = this.a;
            boolean r1 = true;
            if (r7 < 0) goto L5;
            boolean r3 = true;
        L7:
            if (this.b.f() == true) goto L9;
        L11:
            r1 = false;
        L12:
            r0.j(r3, r1);
            return;
        L9:
            if ((r6.getTotalScrollRange() + r7) > 0) goto L11;
        L5:
            r3 = false;
            goto L7
        }
    }

    public static void a(View r2, h r3, com.scwang.smartrefresh.layout.listener.a r4) {
        if ((r2 instanceof CoordinatorLayout) == false) goto L9;
        r3.b().a(false);     // Catch: Throwable -> L6
        b((ViewGroup) r2, r3.b(), r4);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    private static void b(ViewGroup r3, i r4, com.scwang.smartrefresh.layout.listener.a r5) {
        int r0 = r3.getChildCount() - 1;
    L3:
        if (r0 < 0) goto L8;
        View r1 = r3.getChildAt(r0);
        if ((r1 instanceof AppBarLayout) == false) goto L7;
        ((AppBarLayout) r1).addOnOffsetChangedListener(new a(r5, r4));
    L7:
        r0 = r0 - 1;
        goto L3
    }
}
