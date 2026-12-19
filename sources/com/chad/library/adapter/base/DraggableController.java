package com.chad.library.adapter.base;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.chad.library.adapter.base.listener.IDraggableListener;
import com.chad.library.adapter.base.listener.OnItemDragListener;
import com.chad.library.adapter.base.listener.OnItemSwipeListener;
import com.live.party.R;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class DraggableController implements IDraggableListener {
    private boolean itemDragEnabled;
    private boolean itemSwipeEnabled;
    private BaseQuickAdapter mAdapter;
    private boolean mDragOnLongPress;
    private l mItemTouchHelper;
    private OnItemDragListener mOnItemDragListener;
    private OnItemSwipeListener mOnItemSwipeListener;
    private View.OnLongClickListener mOnToggleViewLongClickListener;
    private View.OnTouchListener mOnToggleViewTouchListener;
    private int mToggleViewId;

    public DraggableController(BaseQuickAdapter r2) {
        this.mDragOnLongPress = true;
        this.mAdapter = r2;
    }

    static /* synthetic */ l access$000(DraggableController r0) {
        return r0.mItemTouchHelper;
    }

    static /* synthetic */ boolean access$100(DraggableController r0) {
        return r0.itemDragEnabled;
    }

    static /* synthetic */ boolean access$200(DraggableController r0) {
        return r0.mDragOnLongPress;
    }

    private boolean inRange(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        return false;
    L4:
        if (r2 >= this.mAdapter.getData().size()) goto L6;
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
        return r2.getAdapterPosition() - this.mAdapter.getHeaderLayoutCount();
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public boolean hasToggleView() {
        if (this.mToggleViewId == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void initView(BaseViewHolder r3) {
        int r0 = r3.getItemViewType();
        if (this.mItemTouchHelper != null) goto L5;
        return;
    L5:
        if (this.itemDragEnabled == true) goto L7;
        return;
    L7:
        if (r0 != 546) goto L9;
        return;
    L9:
        if (r0 != 273) goto L11;
        return;
    L11:
        if (r0 != 1365) goto L13;
        return;
    L13:
        if (r0 != 819) goto L15;
        return;
    L15:
        if (hasToggleView() == false) goto L29;
        View r1 = r3.getView(this.mToggleViewId);
        if (r1 == null) goto L30;
        r1.setTag(R.id.BaseQuickAdapter_viewholder_support, r3);
        if (this.mDragOnLongPress == false) goto L21;
        r1.setOnLongClickListener(this.mOnToggleViewLongClickListener);
        return;
    L21:
        r1.setOnTouchListener(this.mOnToggleViewTouchListener);
        return;
    L30:
        return;
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public boolean isItemDraggable() {
        return this.itemDragEnabled;
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public boolean isItemSwipeEnable() {
        return this.itemSwipeEnabled;
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public void onItemDragEnd(RecyclerView.a0 r3) {
        OnItemDragListener r0 = this.mOnItemDragListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemDragEnabled == false) goto L9;
        r0.onItemDragEnd(r3, getViewHolderPosition(r3));
        return;
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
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
        Collections.swap(this.mAdapter.getData(), r3, r4);
        r3 = r4;
    L12:
        this.mAdapter.notifyItemMoved(r6.getAdapterPosition(), r7.getAdapterPosition());
    L10:
        if (r3 <= r1) goto L12;
        Collections.swap(this.mAdapter.getData(), r3, r3 - 1);
        r3 = r3 - 1;
        goto L10
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public void onItemDragStart(RecyclerView.a0 r3) {
        OnItemDragListener r0 = this.mOnItemDragListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemDragEnabled == false) goto L9;
        r0.onItemDragStart(r3, getViewHolderPosition(r3));
        return;
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public void onItemSwipeClear(RecyclerView.a0 r3) {
        OnItemSwipeListener r0 = this.mOnItemSwipeListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemSwipeEnabled == false) goto L9;
        r0.clearView(r3, getViewHolderPosition(r3));
        return;
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public void onItemSwipeStart(RecyclerView.a0 r3) {
        OnItemSwipeListener r0 = this.mOnItemSwipeListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.itemSwipeEnabled == false) goto L9;
        r0.onItemSwipeStart(r3, getViewHolderPosition(r3));
        return;
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
    public void onItemSwiped(RecyclerView.a0 r3) {
        OnItemSwipeListener r0 = this.mOnItemSwipeListener;
        if (r0 != null) goto L5;
    L7:
        int r1 = getViewHolderPosition(r3);
        if (inRange(r1) == false) goto L11;
        this.mAdapter.getData().remove(r1);
        this.mAdapter.notifyItemRemoved(r3.getAdapterPosition());
        return;
    L11:
        return;
    L5:
        if (this.itemSwipeEnabled == false) goto L7;
        r0.onItemSwiped(r3, getViewHolderPosition(r3));
        goto L7
    }

    @Override // com.chad.library.adapter.base.listener.IDraggableListener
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
