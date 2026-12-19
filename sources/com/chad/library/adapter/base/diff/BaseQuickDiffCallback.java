package com.chad.library.adapter.base.diff;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseQuickDiffCallback<T> extends h.b {
    private List<T> newList;
    private List<T> oldList;

    public BaseQuickDiffCallback(@Nullable List<T> r1) {
        if (r1 != null) goto L5;
        r1 = new ArrayList();
    L5:
        this.newList = r1;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areContentsTheSame(int r2, int r3) {
        return areContentsTheSame(this.oldList.get(r2), this.newList.get(r3));
    }

    protected abstract boolean areContentsTheSame(@NonNull T r1, @NonNull T r2);

    @Override // androidx.recyclerview.widget.h.b
    public boolean areItemsTheSame(int r2, int r3) {
        return areItemsTheSame(this.oldList.get(r2), this.newList.get(r3));
    }

    protected abstract boolean areItemsTheSame(@NonNull T r1, @NonNull T r2);

    @Override // androidx.recyclerview.widget.h.b
    @Nullable
    public Object getChangePayload(int r2, int r3) {
        return getChangePayload(this.oldList.get(r2), this.newList.get(r3));
    }

    @Nullable
    protected Object getChangePayload(@NonNull T r1, @NonNull T r2) {
        return null;
    }

    public List<T> getNewList() {
        return this.newList;
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getNewListSize() {
        return this.newList.size();
    }

    public List<T> getOldList() {
        return this.oldList;
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getOldListSize() {
        return this.oldList.size();
    }

    public void setOldList(@Nullable List<T> r1) {
        if (r1 != null) goto L4;
        r1 = new ArrayList();
    L4:
        this.oldList = r1;
    }
}
