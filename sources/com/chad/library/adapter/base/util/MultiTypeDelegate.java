package com.chad.library.adapter.base.util;

import android.util.SparseIntArray;
import androidx.annotation.LayoutRes;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MultiTypeDelegate<T> {
    private boolean autoMode;
    private SparseIntArray layouts;
    private boolean selfMode;

    public MultiTypeDelegate() {
    }

    public MultiTypeDelegate(SparseIntArray r1) {
        this.layouts = r1;
    }

    private void addItemType(int r2, @LayoutRes int r3) {
        if (this.layouts != null) goto L5;
        this.layouts = new SparseIntArray();
    L5:
        this.layouts.put(r2, r3);
    }

    private void checkMode(boolean r2) {
        if (r2 == true) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("Don't mess two register mode");
    }

    public final int getDefItemViewType(List<T> r1, int r2) {
        T r3 = r1.get(r2);
        if (r3 != null) goto L7;
        return -255;
    L7:
        return getItemType(r3);
    }

    protected abstract int getItemType(T r1);

    public final int getLayoutId(int r3) {
        return this.layouts.get(r3, -404);
    }

    public MultiTypeDelegate registerItemType(int r2, @LayoutRes int r3) {
        this.selfMode = true;
        checkMode(this.autoMode);
        addItemType(r2, r3);
        return this;
    }

    public MultiTypeDelegate registerItemTypeAutoIncrease(@LayoutRes int... r3) {
        this.autoMode = true;
        checkMode(this.selfMode);
        int r0 = 0;
    L4:
        if (r0 >= r3.length) goto L6;
        addItemType(r0, r3[r0]);
        r0 = r0 + 1;
        goto L4
    L6:
        return this;
    }
}
