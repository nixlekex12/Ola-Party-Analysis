package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public interface OnItemSwipeListener {
    void clearView(RecyclerView.a0 r1, int r2);

    void onItemSwipeMoving(Canvas r1, RecyclerView.a0 r2, float r3, float r4, boolean r5);

    void onItemSwipeStart(RecyclerView.a0 r1, int r2);

    void onItemSwiped(RecyclerView.a0 r1, int r2);
}
