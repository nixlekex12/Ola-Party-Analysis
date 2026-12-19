package com.yy.weight.indexablelist;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.Adapter;
import android.widget.ListAdapter;
import android.widget.ListView;

/* JADX INFO: loaded from: classes10.dex */
public class IndexableListView extends ListView {
    private boolean a;
    private com.yy.weight.indexablelist.a b;
    private GestureDetector c;

    class a extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ IndexableListView a;

        a(IndexableListView r1) {
            this.a = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent r2, MotionEvent r3, float r4, float r5) {
            if (IndexableListView.a(this.a) == null) goto L6;
            IndexableListView.a(this.a).r();
        L6:
            return super.onFling(r2, r3, r4, r5);
        }
    }

    public IndexableListView(Context r1) {
        super(r1);
    }

    public IndexableListView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public IndexableListView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ com.yy.weight.indexablelist.a a(IndexableListView r0) {
        return r0.b;
    }

    @Override // android.widget.AbsListView, android.view.View
    public void draw(Canvas r2) {
        super.draw(r2);
        com.yy.weight.indexablelist.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.h(r2);
        return;
    }

    @Override // android.widget.AbsListView
    public boolean isFastScrollEnabled() {
        return this.a;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r4) {
        com.yy.weight.indexablelist.a r0 = this.b;
        if (r0 == null) goto L9;
        if (r0.g(r4.getX(), r4.getY()) == false) goto L9;
        return true;
    L9:
        return super.onInterceptTouchEvent(r4);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        super.onSizeChanged(r2, r3, r4, r5);
        com.yy.weight.indexablelist.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.l(r2, r3, r4, r5);
        return;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        com.yy.weight.indexablelist.a r0 = this.b;
        if (r0 == null) goto L9;
        if (r0.m(r4) == false) goto L9;
        return true;
    L9:
        if (this.c != null) goto L11;
        this.c = new GestureDetector(getContext(), new a(this));
    L11:
        this.c.onTouchEvent(r4);
        return super.onTouchEvent(r4);
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter r1) {
        setAdapter((ListAdapter) r1);
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void setAdapter(ListAdapter r2) {
        super.setAdapter(r2);
        com.yy.weight.indexablelist.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.n(r2);
        return;
    }

    @Override // android.widget.AbsListView
    public void setFastScrollEnabled(boolean r2) {
        this.a = r2;
        if (r2 == true) goto L5;
        com.yy.weight.indexablelist.a r3 = this.b;
        if (r3 == null) goto L13;
        r3.k();
        this.b = null;
        return;
    L13:
        return;
    L5:
        if (this.b != null) goto L11;
        com.yy.weight.indexablelist.a r4 = new com.yy.weight.indexablelist.a(getContext(), this);
        this.b = r4;
        r4.r();
        return;
    }

    public void setFastScrollTextBgColor(int r2) {
        com.yy.weight.indexablelist.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.p(r2);
        return;
    }

    public void setFastScrollTextColor(int r2) {
        com.yy.weight.indexablelist.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.q(r2);
        return;
    }
}
