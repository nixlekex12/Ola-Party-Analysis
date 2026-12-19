package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3546Pj {
    public C3546Pj() {
    }

    public final int[] A00(View r5, int r6, int r7) {
        C30474p r3 = (C30474p) r5.getLayoutParams();
        int childHeightSpec = ViewGroup.getChildMeasureSpec(r6, r5.getPaddingLeft() + r5.getPaddingRight(), r3.width);
        int childWidthSpec = r5.getPaddingTop();
        r5.measure(childHeightSpec, ViewGroup.getChildMeasureSpec(r7, childWidthSpec + r5.getPaddingBottom(), r3.height));
        int childWidthSpec2 = r5.getMeasuredWidth();
        int childWidthSpec3 = r5.getMeasuredHeight();
        return new int[]{(childWidthSpec2 + r3.leftMargin) + r3.rightMargin, (childWidthSpec3 + r3.bottomMargin) + r3.topMargin};
    }
}
