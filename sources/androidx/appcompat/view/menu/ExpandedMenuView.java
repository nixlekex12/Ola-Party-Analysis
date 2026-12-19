package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.h2;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class ExpandedMenuView extends ListView implements f.b, m, AdapterView.OnItemClickListener {
    private static final int[] c = null;
    private f a;
    private int b;

    static {
        c = new int[]{R.attr.background, R.attr.divider};
    }

    public ExpandedMenuView(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4);
        setOnItemClickListener(this);
        h2 r6 = h2.v(r3, r4, c, r5, 0);
        if (r6.s(0) == false) goto L6;
        setBackgroundDrawable(r6.g(0));
    L6:
        if (r6.s(1) == false) goto L8;
        setDivider(r6.g(1));
    L8:
        r6.w();
    }

    @Override // androidx.appcompat.view.menu.f.b
    public boolean a(h r3) {
        return this.a.performItemAction(r3, 0);
    }

    public int getWindowAnimations() {
        return this.b;
    }

    @Override // androidx.appcompat.view.menu.m
    public void initialize(f r1) {
        this.a = r1;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView r1, View r2, int r3, long r4) {
        a((h) getAdapter().getItem(r3));
    }
}
