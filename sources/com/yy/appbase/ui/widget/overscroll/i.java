package com.yy.appbase.ui.widget.overscroll;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: classes5.dex */
public class i implements com.yy.appbase.ui.widget.overscroll.c {
    protected final RecyclerView a;
    protected final a b;
    protected boolean c;

    protected interface a {
        boolean a();

        boolean b();
    }

    protected class b implements a {
        final /* synthetic */ i a;

        protected b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.i.a
        public boolean a() {
            return !this.a.a.canScrollHorizontally(1);
        }

        @Override // com.yy.appbase.ui.widget.overscroll.i.a
        public boolean b() {
            return !this.a.a.canScrollHorizontally(-1);
        }
    }

    protected class c implements a {
        final /* synthetic */ i a;

        protected c(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.i.a
        public boolean a() {
            return !this.a.a.canScrollVertically(1);
        }

        @Override // com.yy.appbase.ui.widget.overscroll.i.a
        public boolean b() {
            return !this.a.a.canScrollVertically(-1);
        }
    }

    public i(RecyclerView r3) {
        this.a = r3;
        RecyclerView.m r4 = r3.getLayoutManager();
        boolean r0 = r4 instanceof LinearLayoutManager;
        if (r0 == false) goto L5;
    L9:
        if (r0 == false) goto L11;
        int r5 = ((LinearLayoutManager) r4).getOrientation();
    L12:
        if (r5 != 0) goto L14;
        a r6 = new b(this);
    L15:
        this.b = r6;
        return;
    L14:
        r6 = new c(this);
        goto L15
    L11:
        r5 = ((StaggeredGridLayoutManager) r4).getOrientation();
        goto L12
    L5:
        if ((r4 instanceof StaggeredGridLayoutManager) == true) goto L9;
        throw new IllegalArgumentException("Recycler views with custom layout managers are not supported by this adapter out of the box.Try implementing and providing an explicit 'impl' parameter to the other c'tors, or otherwise create a custom adapter subclass of your own.");
    }

    @Override // com.yy.appbase.ui.widget.overscroll.c
    public boolean a() {
        if (this.c == false) goto L5;
    L7:
        return false;
    L5:
        if (this.b.a() == false) goto L7;
        return true;
    }

    @Override // com.yy.appbase.ui.widget.overscroll.c
    public boolean b() {
        if (this.c == false) goto L5;
    L7:
        return false;
    L5:
        if (this.b.b() == false) goto L7;
        return true;
    }

    @Override // com.yy.appbase.ui.widget.overscroll.c
    public View getView() {
        return this.a;
    }
}
