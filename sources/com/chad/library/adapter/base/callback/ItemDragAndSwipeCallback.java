package com.chad.library.adapter.base.callback;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chad.library.adapter.base.DraggableController;
import com.chad.library.adapter.base.listener.IDraggableListener;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
public class ItemDragAndSwipeCallback extends l.e {
    private BaseItemDraggableAdapter mBaseItemDraggableAdapter;
    private int mDragMoveFlags;
    private IDraggableListener mDraggableListener;
    private float mMoveThreshold;
    private int mSwipeMoveFlags;
    private float mSwipeThreshold;

    public ItemDragAndSwipeCallback(BaseItemDraggableAdapter r2) {
        this.mMoveThreshold = 0.1f;
        this.mSwipeThreshold = 0.7f;
        this.mDragMoveFlags = 15;
        this.mSwipeMoveFlags = 32;
        this.mBaseItemDraggableAdapter = r2;
    }

    public ItemDragAndSwipeCallback(DraggableController r2) {
        this.mMoveThreshold = 0.1f;
        this.mSwipeThreshold = 0.7f;
        this.mDragMoveFlags = 15;
        this.mSwipeMoveFlags = 32;
        this.mDraggableListener = r2;
    }

    private boolean isViewCreateByAdapter(@NonNull RecyclerView.a0 r2) {
        int r3 = r2.getItemViewType();
        if (r3 != 273) goto L5;
    L12:
        return true;
    L5:
        if (r3 == 546) goto L12;
        if (r3 == 819) goto L12;
        if (r3 == 1365) goto L12;
        return false;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void clearView(@NonNull RecyclerView r3, @NonNull RecyclerView.a0 r4) {
        super.clearView(r3, r4);
        if (isViewCreateByAdapter(r4) == false) goto L6;
        return;
    L6:
        if (r4.itemView.getTag(R.id.BaseQuickAdapter_dragging_support) == null) goto L17;
        if (((Boolean) r4.itemView.getTag(R.id.BaseQuickAdapter_dragging_support)).booleanValue() == false) goto L17;
        BaseItemDraggableAdapter r5 = this.mBaseItemDraggableAdapter;
        if (r5 == null) goto L12;
        r5.onItemDragEnd(r4);
    L15:
        r4.itemView.setTag(R.id.BaseQuickAdapter_dragging_support, Boolean.FALSE);
        goto L17
    L12:
        IDraggableListener r6 = this.mDraggableListener;
        if (r6 == null) goto L15;
        r6.onItemDragEnd(r4);
    L17:
        if (r4.itemView.getTag(R.id.BaseQuickAdapter_swiping_support) != null) goto L19;
        return;
    L19:
        if (((Boolean) r4.itemView.getTag(R.id.BaseQuickAdapter_swiping_support)).booleanValue() == false) goto L29;
        BaseItemDraggableAdapter r7 = this.mBaseItemDraggableAdapter;
        if (r7 == null) goto L23;
        r7.onItemSwipeClear(r4);
    L26:
        r4.itemView.setTag(R.id.BaseQuickAdapter_swiping_support, Boolean.FALSE);
        return;
    L23:
        IDraggableListener r8 = this.mDraggableListener;
        if (r8 == null) goto L26;
        r8.onItemSwipeClear(r4);
        goto L26
    }

    @Override // androidx.recyclerview.widget.l.e
    public float getMoveThreshold(@NonNull RecyclerView.a0 r1) {
        return this.mMoveThreshold;
    }

    @Override // androidx.recyclerview.widget.l.e
    public int getMovementFlags(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2) {
        if (isViewCreateByAdapter(r2) == false) goto L7;
        return l.e.makeMovementFlags(0, 0);
    L7:
        return l.e.makeMovementFlags(this.mDragMoveFlags, this.mSwipeMoveFlags);
    }

    @Override // androidx.recyclerview.widget.l.e
    public float getSwipeThreshold(@NonNull RecyclerView.a0 r1) {
        return this.mSwipeThreshold;
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean isItemViewSwipeEnabled() {
        BaseItemDraggableAdapter r0 = this.mBaseItemDraggableAdapter;
        if (r0 != null) goto L5;
        IDraggableListener r1 = this.mDraggableListener;
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.isItemSwipeEnable();
    L5:
        return r0.isItemSwipeEnable();
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean isLongPressDragEnabled() {
        BaseItemDraggableAdapter r0 = this.mBaseItemDraggableAdapter;
        if (r0 != null) goto L5;
        IDraggableListener r1 = this.mDraggableListener;
        if (r1 != null) goto L14;
        return false;
    L14:
        if (r1.isItemDraggable() == true) goto L16;
    L18:
        return false;
    L16:
        if (this.mDraggableListener.hasToggleView() == true) goto L18;
        return true;
    L5:
        if (r0.isItemDraggable() == true) goto L7;
    L9:
        return false;
    L7:
        if (this.mBaseItemDraggableAdapter.hasToggleView() == true) goto L9;
        return true;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void onChildDrawOver(@NonNull Canvas r8, @NonNull RecyclerView r9, @NonNull RecyclerView.a0 r10, float r11, float r12, int r13, boolean r14) {
        super.onChildDrawOver(r8, r9, r10, r11, r12, r13, r14);
        if (r13 == 1) goto L5;
        return;
    L5:
        if (isViewCreateByAdapter(r10) == true) goto L19;
        View r15 = r10.itemView;
        r8.save();
        if (r11 <= 0.0f) goto L9;
        r8.clipRect(r15.getLeft(), r15.getTop(), r15.getLeft() + r11, r15.getBottom());
        float r16 = r15.getLeft();
    L10:
        r8.translate(r16, r15.getTop());
        BaseItemDraggableAdapter r0 = this.mBaseItemDraggableAdapter;
        if (r0 == null) goto L13;
        r0.onItemSwiping(r8, r10, r11, r12, r14);
    L16:
        r8.restore();
        return;
    L13:
        IDraggableListener r1 = this.mDraggableListener;
        if (r1 == null) goto L16;
        r1.onItemSwiping(r8, r10, r11, r12, r14);
        goto L16
    L9:
        r8.clipRect(r15.getRight() + r11, r15.getTop(), r15.getRight(), r15.getBottom());
        r16 = r15.getRight() + r11;
        goto L10
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean onMove(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2, @NonNull RecyclerView.a0 r3) {
        if (r2.getItemViewType() != r3.getItemViewType()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void onMoved(@NonNull RecyclerView r1, @NonNull RecyclerView.a0 r2, int r3, @NonNull RecyclerView.a0 r4, int r5, int r6, int r7) {
        super.onMoved(r1, r2, r3, r4, r5, r6, r7);
        BaseItemDraggableAdapter r8 = this.mBaseItemDraggableAdapter;
        if (r8 == null) goto L5;
        r8.onItemDragMoving(r2, r4);
        return;
    L5:
        IDraggableListener r9 = this.mDraggableListener;
        if (r9 == null) goto L10;
        r9.onItemDragMoving(r2, r4);
        return;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void onSelectedChanged(RecyclerView.a0 r4, int r5) {
        if (r5 != 2) goto L15;
        if (isViewCreateByAdapter(r4) == true) goto L15;
        BaseItemDraggableAdapter r0 = this.mBaseItemDraggableAdapter;
        if (r0 == null) goto L9;
        r0.onItemDragStart(r4);
    L12:
        View r1 = r4.itemView;
        int r2 = R.id.BaseQuickAdapter_dragging_support;
    L13:
        r1.setTag(r2, Boolean.TRUE);
    L25:
        super.onSelectedChanged(r4, r5);
        return;
    L9:
        IDraggableListener r3 = this.mDraggableListener;
        if (r3 == null) goto L12;
        r3.onItemDragStart(r4);
    L15:
        if (r5 != 1) goto L25;
        if (isViewCreateByAdapter(r4) == true) goto L25;
        BaseItemDraggableAdapter r6 = this.mBaseItemDraggableAdapter;
        if (r6 == null) goto L21;
        r6.onItemSwipeStart(r4);
    L24:
        r1 = r4.itemView;
        r2 = R.id.BaseQuickAdapter_swiping_support;
        goto L13
    L21:
        IDraggableListener r7 = this.mDraggableListener;
        if (r7 == null) goto L24;
        r7.onItemSwipeStart(r4);
        goto L24
    }

    @Override // androidx.recyclerview.widget.l.e
    public void onSwiped(@NonNull RecyclerView.a0 r1, int r2) {
        if (isViewCreateByAdapter(r1) == true) goto L11;
        BaseItemDraggableAdapter r3 = this.mBaseItemDraggableAdapter;
        if (r3 == null) goto L7;
        r3.onItemSwiped(r1);
        return;
    L7:
        IDraggableListener r4 = this.mDraggableListener;
        if (r4 == null) goto L13;
        r4.onItemSwiped(r1);
        return;
    L13:
        return;
    }

    public void setDragMoveFlags(int r1) {
        this.mDragMoveFlags = r1;
    }

    public void setMoveThreshold(float r1) {
        this.mMoveThreshold = r1;
    }

    public void setSwipeMoveFlags(int r1) {
        this.mSwipeMoveFlags = r1;
    }

    public void setSwipeThreshold(float r1) {
        this.mSwipeThreshold = r1;
    }
}
