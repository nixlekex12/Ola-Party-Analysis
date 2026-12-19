package com.chad.library.adapter.base;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.SectionEntity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSectionQuickAdapter<T extends SectionEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    protected int mSectionHeadResId;

    public BaseSectionQuickAdapter(int r1, int r2, List<T> r3) {
        super(r1, r3);
        this.mSectionHeadResId = r2;
    }

    protected abstract void convertHead(K r1, T r2);

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int r2) {
        if (this.mData.get(r2).isHeader == false) goto L5;
        return 1092;
    L5:
        return 0;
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
        return (K) super.onCreateDefViewHolder(r2, r3);
    }
}
