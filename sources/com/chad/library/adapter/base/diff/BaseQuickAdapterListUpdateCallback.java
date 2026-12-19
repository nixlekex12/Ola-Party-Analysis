package com.chad.library.adapter.base.diff;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.s;
import com.chad.library.adapter.base.BaseQuickAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class BaseQuickAdapterListUpdateCallback implements s {

    @NonNull
    private final BaseQuickAdapter mAdapter;

    public BaseQuickAdapterListUpdateCallback(@NonNull BaseQuickAdapter r1) {
        this.mAdapter = r1;
    }

    @Override // androidx.recyclerview.widget.s
    public void onChanged(int r3, int r4, @Nullable Object r5) {
        BaseQuickAdapter r0 = this.mAdapter;
        r0.notifyItemRangeChanged(r3 + r0.getHeaderLayoutCount(), r4, r5);
    }

    @Override // androidx.recyclerview.widget.s
    public void onInserted(int r3, int r4) {
        BaseQuickAdapter r0 = this.mAdapter;
        r0.notifyItemRangeInserted(r3 + r0.getHeaderLayoutCount(), r4);
    }

    @Override // androidx.recyclerview.widget.s
    public void onMoved(int r3, int r4) {
        BaseQuickAdapter r0 = this.mAdapter;
        r0.notifyItemMoved(r3 + r0.getHeaderLayoutCount(), r4 + this.mAdapter.getHeaderLayoutCount());
    }

    @Override // androidx.recyclerview.widget.s
    public void onRemoved(int r3, int r4) {
        BaseQuickAdapter r0 = this.mAdapter;
        r0.notifyItemRangeRemoved(r3 + r0.getHeaderLayoutCount(), r4);
    }
}
