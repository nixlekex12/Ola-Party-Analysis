package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.handmark.pulltorefresh.library.extras_view.StaggeredGridView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshStaggeredGridView extends PullToRefreshAdapterViewBase<StaggeredGridView> {
    private static final PullToRefreshBase.k<StaggeredGridView> R = null;

    class a implements PullToRefreshBase.k<StaggeredGridView> {
        a() {
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.k
        public void onRefresh(PullToRefreshBase<StaggeredGridView> r1) {
        }
    }

    @TargetApi(9)
    final class b extends StaggeredGridView {
        final /* synthetic */ PullToRefreshStaggeredGridView g0;

        b(PullToRefreshStaggeredGridView r1, Context r2, AttributeSet r3) {
            this.g0 = r1;
            super(r2, r3);
        }

        private int i1() {
            if (getChildCount() > 0) goto L5;
            return 0;
        L5:
            return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }

        @Override // android.view.View
        protected boolean overScrollBy(int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, boolean r15) {
            boolean r16 = super.overScrollBy(r7, r8, r9, r10, r11, r12, r13, r14, r15);
            c.d(this.g0, r7, r9, r8, i1(), r15);
            return r16;
        }
    }

    static {
        R = new a();
    }

    public PullToRefreshStaggeredGridView(Context r1, AttributeSet r2) {
        super(r1, r2);
        setOnRefreshListener(R);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected /* bridge */ /* synthetic */ View E(Context r1, AttributeSet r2) {
        return G0(r1, r2);
    }

    protected StaggeredGridView G0(Context r2, AttributeSet r3) {
        b r0 = new b(this, r2, r3);
        r0.setId(R.id.gridview);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean O() {
        boolean r1 = true;
        int r0 = ((StaggeredGridView) getRefreshableView()).getChildCount() - 1;
        View r2 = ((StaggeredGridView) getRefreshableView()).getChildAt(r0);
        int r3 = ((StaggeredGridView) getRefreshableView()).getFirstVisiblePosition();
        int r4 = ((StaggeredGridView) getRefreshableView()).getChildCount();
        if ((r3 + r4) < ((StaggeredGridView) getRefreshableView()).getAdapter().getCount()) goto L11;
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.getBottom() <= ((StaggeredGridView) getRefreshableView()).getHeight()) goto L10;
        r1 = false;
    L10:
        return r1;
    L11:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean P() {
        View r0 = ((StaggeredGridView) getRefreshableView()).getChildAt(0);
        if (((StaggeredGridView) getRefreshableView()).getFirstVisiblePosition() != 0) goto L9;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.getTop() >= 0) goto L8;
        return false;
    L8:
        return true;
    L9:
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void V(Bundle r1) {
        super.V(r1);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void X(Bundle r1) {
        super.X(r1);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setHeaderLayoutVisible(boolean r2) {
        if (getHeaderLayout() == null) goto L10;
        com.handmark.pulltorefresh.library.internal.d r0 = getHeaderLayout();
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }
}
