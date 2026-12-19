package com.chad.library.adapter.base.listener;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public interface OnItemDragListener {
    void onItemDragEnd(RecyclerView.a0 r1, int r2);

    void onItemDragMoving(RecyclerView.a0 r1, int r2, RecyclerView.a0 r3, int r4);

    void onItemDragStart(RecyclerView.a0 r1, int r2);
}
