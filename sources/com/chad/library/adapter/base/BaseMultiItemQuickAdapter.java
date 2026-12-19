package com.chad.library.adapter.base;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseMultiItemQuickAdapter<T extends MultiItemEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    private SparseIntArray layouts;

    public BaseMultiItemQuickAdapter(List<T> r1) {
        super(r1);
    }

    private int getLayoutId(int r3) {
        return this.layouts.get(r3, -404);
    }

    protected void addItemType(int r2, @LayoutRes int r3) {
        if (this.layouts != null) goto L5;
        this.layouts = new SparseIntArray();
    L5:
        this.layouts.put(r2, r3);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int r2) {
        T r3 = this.mData.get(r2);
        if (r3 != null) goto L5;
        return -255;
    L5:
        return r3.getItemType();
    }

    public int getParentPositionInAll(int r5) {
        List<T> r0 = getData();
        T r1 = getItem(r5);
        if (isExpandable(r1) == false) goto L12;
        IExpandable r2 = (IExpandable) r1;
        int r6 = r5 - 1;
    L5:
        if (r6 < 0) goto L18;
        T r3 = r0.get(r6);
        if (isExpandable(r3) == false) goto L11;
        if (r2.getLevel() <= ((IExpandable) r3).getLevel()) goto L11;
        return r6;
    L11:
        r6 = r6 - 1;
        goto L5
    L18:
        return -1;
    L12:
        int r7 = r5 - 1;
    L13:
        if (r7 < 0) goto L26;
        if (isExpandable(r0.get(r7)) == true) goto L16;
        r7 = r7 - 1;
        goto L13
    L16:
        return r7;
    L26:
        return -1;
    }

    public boolean isExpandable(MultiItemEntity r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if ((r1 instanceof IExpandable) == false) goto L6;
        return true;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ boolean isExpandable(Object r1) {
        return isExpandable((MultiItemEntity) r1);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected K onCreateDefViewHolder(ViewGroup r1, int r2) {
        return createBaseViewHolder(r1, getLayoutId(r2));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void remove(@IntRange int r3) {
        List<T> r0 = this.mData;
        if (r0 == null) goto L13;
        if (r3 >= 0) goto L6;
        return;
    L6:
        if (r3 >= r0.size()) goto L15;
        T r1 = this.mData.get(r3);
        if ((r1 instanceof IExpandable) == false) goto L11;
        removeAllChild((IExpandable) r1, r3);
    L11:
        removeDataFromParent(r1);
        super.remove(r3);
        return;
    L15:
        return;
    }

    protected void removeAllChild(IExpandable r3, int r4) {
        if (r3.isExpanded() == false) goto L12;
        List r5 = r3.getSubItems();
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.size() == 0) goto L15;
        int r6 = r5.size();
        int r0 = 0;
    L10:
        if (r0 >= r6) goto L16;
        remove(r4 + 1);
        r0 = r0 + 1;
        goto L10
    L16:
        return;
    L15:
        return;
    }

    protected void removeDataFromParent(T r3) {
        int r0 = getParentPosition(r3);
        if (r0 < 0) goto L8;
        IExpandable r1 = (IExpandable) this.mData.get(r0);
        if (r1 == r3) goto L9;
        r1.getSubItems().remove(r3);
        return;
    L9:
        return;
    }

    protected void setDefaultViewTypeLayout(@LayoutRes int r2) {
        addItemType(-255, r2);
    }
}
