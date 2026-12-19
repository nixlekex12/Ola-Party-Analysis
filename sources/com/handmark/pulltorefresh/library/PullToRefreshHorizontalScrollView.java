package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshHorizontalScrollView extends PullToRefreshBase<HorizontalScrollView> {

    @TargetApi(9)
    final class a extends HorizontalScrollView {
        final /* synthetic */ PullToRefreshHorizontalScrollView a;

        a(PullToRefreshHorizontalScrollView r1, Context r2, AttributeSet r3) {
            this.a = r1;
            super(r2, r3);
        }

        private int a() {
            if (getChildCount() > 0) goto L5;
            return 0;
        L5:
            return Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingLeft()) - getPaddingRight()));
        }

        @Override // android.view.View
        protected boolean overScrollBy(int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, boolean r18) {
            boolean r0 = super.overScrollBy(r10, r11, r12, r13, r14, r15, r16, r17, r18);
            c.c(this.a, r10, r12, r11, r13, a(), r18);
            return r0;
        }
    }

    public PullToRefreshHorizontalScrollView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected /* bridge */ /* synthetic */ View E(Context r1, AttributeSet r2) {
        return y0(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean O() {
        View r0 = ((HorizontalScrollView) this.c).getChildAt(0);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (((HorizontalScrollView) this.c).getScrollX() < (r0.getWidth() - getWidth())) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean P() {
        if (((HorizontalScrollView) this.c).getScrollX() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.HORIZONTAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    protected HorizontalScrollView y0(Context r2, AttributeSet r3) {
        a r0 = new a(this, r2, r3);
        r0.setId(R.id.scrollview);
        return r0;
    }
}
