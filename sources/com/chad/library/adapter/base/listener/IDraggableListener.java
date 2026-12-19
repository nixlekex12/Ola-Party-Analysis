package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public interface IDraggableListener {
    boolean hasToggleView();

    boolean isItemDraggable();

    boolean isItemSwipeEnable();

    void onItemDragEnd(RecyclerView.a0 r1);

    void onItemDragMoving(RecyclerView.a0 r1, RecyclerView.a0 r2);

    void onItemDragStart(RecyclerView.a0 r1);

    void onItemSwipeClear(RecyclerView.a0 r1);

    void onItemSwipeStart(RecyclerView.a0 r1);

    void onItemSwiped(RecyclerView.a0 r1);

    void onItemSwiping(Canvas r1, RecyclerView.a0 r2, float r3, float r4, boolean r5);
}
