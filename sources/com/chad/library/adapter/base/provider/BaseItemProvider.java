package com.chad.library.adapter.base.provider;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseItemProvider<T, V extends BaseViewHolder> {
    public Context mContext;
    public List<T> mData;

    public BaseItemProvider() {
    }

    public abstract void convert(@NonNull V r1, T r2, int r3);

    public void convertPayloads(@NonNull V r1, T r2, int r3, @NonNull List<Object> r4) {
    }

    public abstract int layout();

    public void onClick(V r1, T r2, int r3) {
    }

    public boolean onLongClick(V r1, T r2, int r3) {
        return false;
    }

    public abstract int viewType();
}
