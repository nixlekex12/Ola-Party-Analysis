package com.yy.base.memoryrecycle.views;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q<T> extends androidx.recyclerview.widget.h.b {
    private List<T> a;
    private List<T> b;

    public q(@Nullable List<T> r1, @Nullable List<T> r2) {
        if (r1 != null) goto L5;
        r1 = new ArrayList();
    L5:
        this.a = r1;
        if (r2 != null) goto L8;
        r2 = new ArrayList();
    L8:
        this.b = r2;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areContentsTheSame(int r2, int r3) {
        if (com.yy.base.utils.r.t(this.a) > r2) goto L5;
        return false;
    L5:
        if (com.yy.base.utils.r.t(this.b) > r3) goto L8;
        return false;
    L8:
        return areContentsTheSame(this.a.get(r2), this.b.get(r3));
    }

    protected abstract boolean areContentsTheSame(T r1, T r2);

    @Override // androidx.recyclerview.widget.h.b
    public boolean areItemsTheSame(int r2, int r3) {
        if (com.yy.base.utils.r.t(this.a) > r2) goto L5;
        return false;
    L5:
        if (com.yy.base.utils.r.t(this.b) > r3) goto L8;
        return false;
    L8:
        return areItemsTheSame(this.a.get(r2), this.b.get(r3));
    }

    protected abstract boolean areItemsTheSame(T r1, T r2);

    @Override // androidx.recyclerview.widget.h.b
    @Nullable
    public Object getChangePayload(int r2, int r3) {
        if (com.yy.base.utils.r.t(this.a) > r2) goto L5;
        return null;
    L5:
        if (com.yy.base.utils.r.t(this.b) > r3) goto L8;
        return null;
    L8:
        return getChangePayload(this.a.get(r2), this.b.get(r3));
    }

    @Nullable
    protected Object getChangePayload(T r1, T r2) {
        return null;
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getNewListSize() {
        return com.yy.base.utils.r.t(this.b);
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getOldListSize() {
        return com.yy.base.utils.r.t(this.a);
    }
}
