package com.yy.appbase.ui.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;

/* JADX INFO: loaded from: classes5.dex */
public class b implements AbsListView.OnScrollListener {
    private int a;
    private boolean b;
    private View c;
    private ListView d;
    private a f;
    private AbsListView.OnScrollListener g;
    private ViewGroup h;
    private boolean i;
    private boolean j;
    private int k;
    private CommonStatusLayout l;

    public interface a {
        void a();

        boolean b();
    }

    public b(CommonStatusLayout r2) {
        this.a = 1;
        this.k = 1;
        this.l = r2;
    }

    protected void a() {
        this.b = true;
        ViewGroup r0 = this.h;
        if (r0 == null) goto L5;
        r0.addView(this.c);
    L5:
        ListView r1 = this.d;
        if (r1 == null) goto L8;
        r1.addFooterView(this.c);
    L8:
        CommonStatusLayout r2 = this.l;
        if (r2 == null) goto L12;
        r2.showLoadingMore();
        return;
    }

    public void b(a r1) {
        this.f = r1;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView r6, int r7, int r8, int r9) {
        boolean r0 = true;
        if (r9 > 0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        this.i = r2;
        if (r9 > 0) goto L11;
    L13:
        r0 = false;
    L14:
        this.j = r0;
        if (r2 == true) goto L19;
        CommonStatusLayout r1 = this.l;
        if (r1 == null) goto L19;
        r1.hideLoadingMore();
        this.b = false;
    L19:
        AbsListView.OnScrollListener r3 = this.g;
        if (r3 == null) goto L23;
        r3.onScroll(r6, r7, r8, r9);
        return;
    L23:
        return;
    L11:
        if ((r7 + r8) < (r9 - this.k)) goto L13;
    L5:
        if ((r7 + r8) < (r9 - this.a)) goto L7;
        r2 = true;
        goto L8
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView r3, int r4) {
        if (r4 != 0) goto L15;
        a r0 = this.f;
        if (r0 == null) goto L15;
        if (this.b == true) goto L15;
        if (r0.b() == false) goto L15;
        if (this.j == false) goto L13;
        a();
    L13:
        if (this.i == false) goto L15;
        this.f.a();
    L15:
        AbsListView.OnScrollListener r1 = this.g;
        if (r1 == null) goto L19;
        r1.onScrollStateChanged(r3, r4);
        return;
    }
}
