package com.chad.library.adapter.base.loadmore;

import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.BaseViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LoadMoreView {
    private boolean mLoadMoreEndGone;
    private int mLoadMoreStatus;

    public LoadMoreView() {
        this.mLoadMoreStatus = 1;
    }

    private void visibleLoadEnd(BaseViewHolder r2, boolean r3) {
        int r0 = getLoadEndViewId();
        if (r0 == 0) goto L6;
        r2.setGone(r0, r3);
        return;
    }

    private void visibleLoadFail(BaseViewHolder r2, boolean r3) {
        r2.setGone(getLoadFailViewId(), r3);
    }

    private void visibleLoading(BaseViewHolder r2, boolean r3) {
        r2.setGone(getLoadingViewId(), r3);
    }

    public void convert(BaseViewHolder r5) {
        int r0 = this.mLoadMoreStatus;
        if (r0 != 1) goto L5;
        visibleLoading(r5, false);
    L15:
        visibleLoadFail(r5, false);
    L16:
        visibleLoadEnd(r5, false);
        return;
    L5:
        if (r0 != 2) goto L7;
        visibleLoading(r5, true);
        goto L15
    L7:
        if (r0 != 3) goto L9;
        visibleLoading(r5, false);
        visibleLoadFail(r5, true);
        goto L16
    L9:
        if (r0 != 4) goto L19;
        visibleLoading(r5, false);
        visibleLoadFail(r5, false);
        visibleLoadEnd(r5, true);
        return;
    }

    @LayoutRes
    public abstract int getLayoutId();

    @IdRes
    protected abstract int getLoadEndViewId();

    @IdRes
    protected abstract int getLoadFailViewId();

    public int getLoadMoreStatus() {
        return this.mLoadMoreStatus;
    }

    @IdRes
    protected abstract int getLoadingViewId();

    @Deprecated
    public boolean isLoadEndGone() {
        return this.mLoadMoreEndGone;
    }

    public final boolean isLoadEndMoreGone() {
        if (getLoadEndViewId() != 0) goto L7;
        return true;
    L7:
        return this.mLoadMoreEndGone;
    }

    public final void setLoadMoreEndGone(boolean r1) {
        this.mLoadMoreEndGone = r1;
    }

    public void setLoadMoreStatus(int r1) {
        this.mLoadMoreStatus = r1;
    }
}
