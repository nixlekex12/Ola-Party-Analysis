package com.chad.library.adapter.base;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.entity.SectionMultiEntity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSectionMultiItemQuickAdapter<T extends SectionMultiEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    private SparseIntArray layouts;
    protected int mSectionHeadResId;

    public BaseSectionMultiItemQuickAdapter(int r1, List<T> r2) {
        super(r2);
        this.mSectionHeadResId = r1;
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

    protected abstract void convertHead(K r1, T r2);

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int r2) {
        T r3 = this.mData.get(r2);
        if (r3 != null) goto L5;
        return -255;
    L5:
        if (r3.isHeader == false) goto L8;
        return 1092;
    L8:
        return r3.getItemType();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected boolean isFixedViewType(int r2) {
        if (super.isFixedViewType(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (r2 == 1092) goto L8;
        return false;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        onBindViewHolder((BaseViewHolder) r1, r2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(@NonNull K r3, int r4) {
        if (r3.getItemViewType() == 1092) goto L5;
        super.onBindViewHolder(r3, r4);
        return;
    L5:
        setFullSpan(r3);
        convertHead(r3, getItem(r4 - getHeaderLayoutCount()));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected K onCreateDefViewHolder(ViewGroup r2, int r3) {
        if (r3 != 1092) goto L7;
        return createBaseViewHolder(getItemView(this.mSectionHeadResId, r2));
    L7:
        return createBaseViewHolder(r2, getLayoutId(r3));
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
        if (r0 < 0) goto L6;
        ((IExpandable) this.mData.get(r0)).getSubItems().remove(r3);
        return;
    }

    protected void setDefaultViewTypeLayout(@LayoutRes int r2) {
        addItemType(-255, r2);
    }
}
