package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshScrollView extends PullToRefreshBase<ScrollView> {

    @TargetApi(9)
    final class a extends YYScrollView {
        final /* synthetic */ PullToRefreshScrollView d;

        a(PullToRefreshScrollView r1, Context r2, AttributeSet r3) {
            this.d = r1;
            super(r2, r3);
        }

        private int b() {
            if (getChildCount() > 0) goto L5;
            return 0;
        L5:
            return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }

        @Override // android.view.View
        protected boolean overScrollBy(int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, boolean r18) {
            boolean r0 = super.overScrollBy(r10, r11, r12, r13, r14, r15, r16, r17, r18);
            c.c(this.d, r10, r12, r11, r13, b(), r18);
            return r0;
        }
    }

    public PullToRefreshScrollView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected /* bridge */ /* synthetic */ View E(Context r1, AttributeSet r2) {
        return y0(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean O() {
        View r0 = ((ScrollView) this.c).getChildAt(0);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (((ScrollView) this.c).getScrollY() < (r0.getHeight() - getHeight())) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean P() {
        if (((ScrollView) this.c).getScrollY() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    protected ScrollView y0(Context r2, AttributeSet r3) {
        a r0 = new a(this, r2, r3);
        r0.setId(R.id.scrollview);
        return r0;
    }
}
