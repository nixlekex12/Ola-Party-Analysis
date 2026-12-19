package com.chad.library.adapter.base;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.listener.OnItemDragListener;
import com.chad.library.adapter.base.listener.OnItemSwipeListener;
import com.live.party.R;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseItemDraggableAdapter<T, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    protected boolean itemDragEnabled;
    protected boolean itemSwipeEnabled;
    protected boolean mDragOnLongPress;
    protected l mItemTouchHelper;
    protected OnItemDragListener mOnItemDragListener;
    protected OnItemSwipeListener mOnItemSwipeListener;
    protected View.OnLongClickListener mOnToggleViewLongClickListener;
    protected View.OnTouchListener mOnToggleViewTouchListener;
    protected int mToggleViewId;

    public BaseItemDraggableAdapter(int r1, List<T> r2) {
        super(r1, r2);
        this.mDragOnLongPress = true;
    }

    public BaseItemDraggableAdapter(List<T> r1) {
        super(r1);
        this.mDragOnLongPress = true;
    }

    private boolean inRange(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        return false;
    L4:
        if (r2 >= this.mData.size()) goto L6;
        return true;
    }

    public void disableDragItem() {
        this.itemDragEnabled = false;
        this.mItemTouchHelper = null;
    }

    public void disableSwipeItem() {
        this.itemSwipeEnabled = false;
    }

    public void enableDragItem(@NonNull l r3) {
        enableDragItem(r3, 0, true);
    }

    public void enableDragItem(@NonNull l r2, int r3) {
        enableDragItem(r2, r3, true);
    }

    public void enableDragItem(@NonNull l r2, int r3, boolean r4) {
        this.itemDragEnabled = true;
        this.mItemTouchHelper = r2;
        setToggleViewId(r3);
        setToggleDragOnLongPress(r4);
    }

    public void enableSwipeItem() {
        this.itemSwipeEnabled = true;
    }

    public int getViewHolderPosition(RecyclerView.a0 r2) {
        return r2.getAdapterPosition() - getHeaderLayoutCount();
    }

    public boolean hasToggleView() {
        if (this.mToggleViewId == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isItemDraggable() {
        return this.itemDragEnabled;
    }

    public boolean isItemSwipeEnable() {
        return this.itemSwipeEnabled;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        onBindViewHolder((BaseViewHolder) r1, r2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(@NonNull K r2, int r3) {
        super.onBindViewHolder(r2, r3);
        int r4 = r2.getItemViewType();
        if (this.mItemTouchHelper != null) goto L5;
        return;
    L5:
        if (this.itemDragEnabled == true) goto L7;
        return;
    L7:
        if (r4 != 546) goto L9;
        return;
    L9:
        if (r4 != 273) goto L11;
        return;
    L11:
        if (r4 != 1365) goto L13;
        return;
    L13:
        if (r4 != 819) goto L15;
        return;
    L15:
        if (hasToggleView() == false) goto L29;
        View r5 = r2.getView(this.mToggleViewId);
        if (r5 == null) goto L30;
        r5.setTag(R.id.BaseQuickAdapter_viewholder_support, r2);
        if (this.mDragOnLongPress == false) goto L21;
        r5.setOnLongClickListener(this.mOnToggleViewLongClickListener);
        return;
    L21:
        r5.setOnTouchListener(this.mOnToggleViewTouchListener);
        return;
    L30:
        return;
    }

    public void onItemDragEnd(RecyclerView.a0 r3) {
        OnItemDragListener r0 = this.mOnItemDragListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemDragEnabled == false) goto L9;
        r0.onItemDragEnd(r3, getViewHolderPosition(r3));
        return;
    }

    public void onItemDragMoving(RecyclerView.a0 r6, RecyclerView.a0 r7) {
        int r0 = getViewHolderPosition(r6);
        int r1 = getViewHolderPosition(r7);
        if (inRange(r0) == true) goto L5;
    L13:
        OnItemDragListener r2 = this.mOnItemDragListener;
        if (r2 != null) goto L16;
        return;
    L16:
        if (this.itemDragEnabled == false) goto L22;
        r2.onItemDragMoving(r6, r0, r7, r1);
        return;
    L22:
        return;
    L5:
        if (inRange(r1) == false) goto L13;
        int r3 = r0;
        if (r0 >= r1) goto L10;
    L8:
        if (r3 >= r1) goto L12;
        int r4 = r3 + 1;
        Collections.swap(this.mData, r3, r4);
        r3 = r4;
    L12:
        notifyItemMoved(r6.getAdapterPosition(), r7.getAdapterPosition());
    L10:
        if (r3 <= r1) goto L12;
        Collections.swap(this.mData, r3, r3 - 1);
        r3 = r3 - 1;
        goto L10
    }

    public void onItemDragStart(RecyclerView.a0 r3) {
        OnItemDragListener r0 = this.mOnItemDragListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemDragEnabled == false) goto L9;
        r0.onItemDragStart(r3, getViewHolderPosition(r3));
        return;
    }

    public void onItemSwipeClear(RecyclerView.a0 r3) {
        OnItemSwipeListener r0 = this.mOnItemSwipeListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemSwipeEnabled == false) goto L9;
        r0.clearView(r3, getViewHolderPosition(r3));
        return;
    }

    public void onItemSwipeStart(RecyclerView.a0 r3) {
        OnItemSwipeListener r0 = this.mOnItemSwipeListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemSwipeEnabled == false) goto L9;
        r0.onItemSwipeStart(r3, getViewHolderPosition(r3));
        return;
    }

    public void onItemSwiped(RecyclerView.a0 r4) {
        int r0 = getViewHolderPosition(r4);
        if (inRange(r0) == false) goto L10;
        this.mData.remove(r0);
        notifyItemRemoved(r4.getAdapterPosition());
        OnItemSwipeListener r1 = this.mOnItemSwipeListener;
        if (r1 != null) goto L7;
        return;
    L7:
        if (this.itemSwipeEnabled == false) goto L12;
        r1.onItemSwiped(r4, r0);
        return;
    L12:
        return;
    }

    public void onItemSwiping(Canvas r7, RecyclerView.a0 r8, float r9, float r10, boolean r11) {
        OnItemSwipeListener r0 = this.mOnItemSwipeListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemSwipeEnabled == false) goto L9;
        r0.onItemSwipeMoving(r7, r8, r9, r10, r11);
        return;
    }

    public void setOnItemDragListener(OnItemDragListener r1) {
        this.mOnItemDragListener = r1;
    }

    public void setOnItemSwipeListener(OnItemSwipeListener r1) {
        this.mOnItemSwipeListener = r1;
    }

    public void setToggleDragOnLongPress(boolean r2) {
        this.mDragOnLongPress = r2;
        if (r2 == false) goto L5;
        this.mOnToggleViewTouchListener = null;
        this.mOnToggleViewLongClickListener = new AnonymousClass1(this);
        return;
    L5:
        this.mOnToggleViewTouchListener = new AnonymousClass2(this);
        this.mOnToggleViewLongClickListener = null;
    }

    public void setToggleViewId(int r1) {
        this.mToggleViewId = r1;
    }
}
