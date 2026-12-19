package com.chad.library.adapter.base;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.chad.library.adapter.base.util.ProviderDelegate;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MultipleItemRvAdapter<T, V extends BaseViewHolder> extends BaseQuickAdapter<T, V> {
    private SparseArray<BaseItemProvider> mItemProviders;
    private MultiTypeDelegate<T> mMultiTypeDelegate;
    protected ProviderDelegate mProviderDelegate;

    public MultipleItemRvAdapter(@Nullable List<T> r1) {
        super(r1);
    }

    static /* synthetic */ SparseArray access$000(MultipleItemRvAdapter r0) {
        return r0.mItemProviders;
    }

    private void bindClick(final V r4) {
        BaseQuickAdapter.OnItemClickListener r0 = getOnItemClickListener();
        BaseQuickAdapter.OnItemLongClickListener r1 = getOnItemLongClickListener();
        if (r0 == null) goto L6;
        if (r1 == null) goto L6;
        return;
    L6:
        if (r0 != null) goto L8;
        r4.itemView.setOnClickListener(new AnonymousClass2(this, r4));
    L8:
        if (r1 != null) goto L11;
        r4.itemView.setOnLongClickListener(new AnonymousClass3(this, r4));
        return;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void bindViewClickListener(V r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        bindClick(r1);
        super.bindViewClickListener(r1);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void convert(@NonNull V r4, T r5) {
        int r0 = r4.getItemViewType();
        BaseItemProvider r1 = this.mItemProviders.get(r0);
        r1.mContext = r4.itemView.getContext();
        r1.convert(r4, r5, r4.getLayoutPosition() - getHeaderLayoutCount());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void convertPayloads(@NonNull V r4, T r5, @NonNull List<Object> r6) {
        int r0 = r4.getItemViewType();
        this.mItemProviders.get(r0).convertPayloads(r4, r5, r4.getLayoutPosition() - getHeaderLayoutCount(), r6);
    }

    public void finishInitialize() {
        this.mProviderDelegate = new ProviderDelegate();
        setMultiTypeDelegate(new AnonymousClass1(this));
        registerItemProvider();
        this.mItemProviders = this.mProviderDelegate.getItemProviders();
        int r0 = 0;
    L4:
        if (r0 >= this.mItemProviders.size()) goto L6;
        int r1 = this.mItemProviders.keyAt(r0);
        BaseItemProvider r2 = this.mItemProviders.get(r1);
        r2.mData = this.mData;
        getMultiTypeDelegate().registerItemType(r1, r2.layout());
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int r3) {
        if (getMultiTypeDelegate() == null) goto L7;
        return getMultiTypeDelegate().getDefItemViewType(this.mData, r3);
    L7:
        throw new IllegalStateException("please use setMultiTypeDelegate first!");
    }

    public MultiTypeDelegate<T> getMultiTypeDelegate() {
        return this.mMultiTypeDelegate;
    }

    protected abstract int getViewType(T r1);

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected V onCreateDefViewHolder(ViewGroup r2, int r3) {
        if (getMultiTypeDelegate() == null) goto L7;
        return createBaseViewHolder(r2, getMultiTypeDelegate().getLayoutId(r3));
    L7:
        throw new IllegalStateException("please use setMultiTypeDelegate first!");
    }

    public abstract void registerItemProvider();

    public void setMultiTypeDelegate(MultiTypeDelegate<T> r1) {
        this.mMultiTypeDelegate = r1;
    }
}
