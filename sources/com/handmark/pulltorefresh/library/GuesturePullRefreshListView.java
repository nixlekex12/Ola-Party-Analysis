package com.handmark.pulltorefresh.library;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class GuesturePullRefreshListView extends PullToRefreshListView {
    private final GestureDetector W;

    class a extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ GuesturePullRefreshListView a;

        a(GuesturePullRefreshListView r1) {
            this.a = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent r1, MotionEvent r2, float r3, float r4) {
            if (Math.abs(r4) <= Math.abs(r3)) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public GuesturePullRefreshListView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.W = new GestureDetector(r2, new a(this));
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshListView, com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshListView, com.handmark.pulltorefresh.library.PullToRefreshBase, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r1) {
        return super.onInterceptTouchEvent(r1);
    }
}
