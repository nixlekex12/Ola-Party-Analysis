package com.hago.android.discover.modules.ranklist.v1.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class RankListViewPager extends YYViewPager {
    private ArrayList<Integer> k;
    private SparseArray<Integer> l;

    public RankListViewPager(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.k = new ArrayList();
        this.l = new SparseArray();
        r();
    }

    private int q(View r4) {
        int[] r1 = new int[2];
        r4.getLocationOnScreen(r1);
        return r1[0] + (r4.getWidth() / 2);
    }

    private void r() {
        setClipToPadding(false);
        setOverScrollMode(2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    protected int getChildDrawingOrder(int r6, int r7) {
        if (r7 != 0) goto L4;
    L5:
        this.k.clear();
        this.l.clear();
        int r0 = q(this);
        int r1 = 0;
    L6:
        if (r1 >= r6) goto L11;
        int r2 = Math.abs(r0 - q(getChildAt(r1)));
        if (this.l.get(r2) == null) goto L10;
        r2 = r2 + 1;
    L10:
        this.k.add(Integer.valueOf(r2));
        this.l.append(r2, Integer.valueOf(r1));
        r1 = r1 + 1;
        goto L6
    L11:
        Collections.sort(this.k);
    L13:
        return this.l.get(this.k.get((r6 - 1) - r7).intValue()).intValue();
    L4:
        if (this.l.size() == r6) goto L13;
        goto L5
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
