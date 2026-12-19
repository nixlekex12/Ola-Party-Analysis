package com.handmark.pulltorefresh.library;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ExpandableListView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshExpandableListView extends PullToRefreshAdapterViewBase<ExpandableListView> {

    class a extends ExpandableListView implements com.handmark.pulltorefresh.library.internal.a {
        final /* synthetic */ PullToRefreshExpandableListView a;

        a(PullToRefreshExpandableListView r1, Context r2, AttributeSet r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.widget.AdapterView
        public void setEmptyView(View r2) {
            this.a.setEmptyView(r2);
        }

        @Override // com.handmark.pulltorefresh.library.internal.a
        public void setEmptyViewInternal(View r1) {
            super.setEmptyView(r1);
        }
    }

    @TargetApi(9)
    final class b extends a {
        final /* synthetic */ PullToRefreshExpandableListView b;

        b(PullToRefreshExpandableListView r1, Context r2, AttributeSet r3) {
            this.b = r1;
            super(r1, r2, r3);
        }

        @Override // android.view.View
        protected boolean overScrollBy(int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, boolean r15) {
            boolean r16 = super.overScrollBy(r7, r8, r9, r10, r11, r12, r13, r14, r15);
            c.d(this.b, r7, r9, r8, r10, r15);
            return r16;
        }
    }

    public PullToRefreshExpandableListView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected /* bridge */ /* synthetic */ View E(Context r1, AttributeSet r2) {
        return G0(r1, r2);
    }

    protected ExpandableListView G0(Context r2, AttributeSet r3) {
        b r0 = new b(this, r2, r3);
        r0.setId(R.id.list);
        return r0;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
