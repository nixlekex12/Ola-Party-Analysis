package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {
    private int j;
    private int k;
    private LayoutInflater l;

    @Deprecated
    public c(Context r1, int r2, Cursor r3, boolean r4) {
        super(r1, r3, r4);
        this.k = r2;
        this.j = r2;
        this.l = (LayoutInflater) r1.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.a
    public View f(Context r2, Cursor r3, ViewGroup r4) {
        return this.l.inflate(this.k, r4, false);
    }

    @Override // androidx.cursoradapter.widget.a
    public View g(Context r2, Cursor r3, ViewGroup r4) {
        return this.l.inflate(this.j, r4, false);
    }
}
