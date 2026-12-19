package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, androidx.cursoradapter.widget.b.a {

    @RestrictTo
    protected boolean a;

    @RestrictTo
    protected boolean b;

    @RestrictTo
    protected Cursor c;

    @RestrictTo
    protected Context d;

    @RestrictTo
    protected int f;

    @RestrictTo
    protected C0052a g;

    @RestrictTo
    protected DataSetObserver h;

    @RestrictTo
    protected androidx.cursoradapter.widget.b i;

    /* JADX INFO: renamed from: androidx.cursoradapter.widget.a$a, reason: collision with other inner class name */
    private class C0052a extends ContentObserver {
        final /* synthetic */ a a;

        C0052a(a r1) {
            this.a = r1;
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean r1) {
            this.a.h();
        }
    }

    private class b extends DataSetObserver {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a r0 = this.a;
            r0.a = true;
            r0.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a r0 = this.a;
            r0.a = false;
            r0.notifyDataSetInvalidated();
        }
    }

    public a(Context r1, Cursor r2, boolean r3) {
        if (r3 == false) goto L5;
        int r4 = 1;
    L6:
        e(r1, r2, r4);
        return;
    L5:
        r4 = 2;
        goto L6
    }

    public void a(Cursor r1) {
        Cursor r2 = i(r1);
        if (r2 == null) goto L6;
        r2.close();
        return;
    }

    @Override // androidx.cursoradapter.widget.b.a
    public Cursor b() {
        return this.c;
    }

    public abstract CharSequence convertToString(Cursor r1);

    public abstract void d(View r1, Context r2, Cursor r3);

    void e(Context r4, Cursor r5, int r6) {
        boolean r1 = false;
        if ((r6 & 1) != 1) goto L5;
        r6 = r6 | 2;
        this.b = true;
    L6:
        if (r5 == null) goto L8;
        r1 = true;
    L8:
        this.c = r5;
        this.a = r1;
        this.d = r4;
        if (r1 == false) goto L11;
        int r7 = r5.getColumnIndexOrThrow("_id");
    L12:
        this.f = r7;
        if ((r6 & 2) != 2) goto L15;
        this.g = new C0052a(this);
        b r8 = new b(this);
    L16:
        this.h = r8;
        if (r1 == false) goto L25;
        C0052a r9 = this.g;
        if (r9 == null) goto L21;
        r5.registerContentObserver(r9);
    L21:
        DataSetObserver r10 = this.h;
        if (r10 == null) goto L26;
        r5.registerDataSetObserver(r10);
        return;
    L26:
        return;
    L25:
        return;
    L15:
        r8 = null;
        this.g = null;
        goto L16
    L11:
        r7 = -1;
        goto L12
    L5:
        this.b = false;
        goto L6
    }

    public abstract View f(Context r1, Cursor r2, ViewGroup r3);

    public abstract View g(Context r1, Cursor r2, ViewGroup r3);

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.a == false) goto L8;
        Cursor r0 = this.c;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getCount();
    L8:
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int r2, View r3, ViewGroup r4) {
        if (this.a == false) goto L9;
        this.c.moveToPosition(r2);
        if (r3 != null) goto L7;
        r3 = f(this.d, this.c, r4);
    L7:
        d(r3, this.d, this.c);
        return r3;
    L9:
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.i != null) goto L6;
        this.i = new androidx.cursoradapter.widget.b(this);
    L6:
        return this.i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int r2) {
        if (this.a == false) goto L8;
        Cursor r0 = this.c;
        if (r0 == null) goto L10;
        r0.moveToPosition(r2);
        return this.c;
    L10:
        return null;
    L8:
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int r4) {
        if (this.a == false) goto L10;
        Cursor r0 = this.c;
        if (r0 == null) goto L10;
        if (r0.moveToPosition(r4) == false) goto L10;
        return this.c.getLong(this.f);
    L10:
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int r2, View r3, ViewGroup r4) {
        if (this.a == false) goto L13;
        if (this.c.moveToPosition(r2) == false) goto L11;
        if (r3 != null) goto L8;
        r3 = g(this.d, this.c, r4);
    L8:
        d(r3, this.d, this.c);
        return r3;
    L11:
        throw new IllegalStateException("couldn't move cursor to position " + r2);
    L13:
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    protected void h() {
        if (this.b == false) goto L10;
        Cursor r0 = this.c;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isClosed() == true) goto L12;
        this.a = this.c.requery();
        return;
    L12:
        return;
    }

    public Cursor i(Cursor r3) {
        Cursor r0 = this.c;
        if (r3 != r0) goto L6;
        return null;
    L6:
        if (r0 == null) goto L13;
        C0052a r1 = this.g;
        if (r1 == null) goto L10;
        r0.unregisterContentObserver(r1);
    L10:
        DataSetObserver r2 = this.h;
        if (r2 == null) goto L13;
        r0.unregisterDataSetObserver(r2);
    L13:
        this.c = r3;
        if (r3 == null) goto L22;
        C0052a r4 = this.g;
        if (r4 == null) goto L18;
        r3.registerContentObserver(r4);
    L18:
        DataSetObserver r5 = this.h;
        if (r5 == null) goto L21;
        r3.registerDataSetObserver(r5);
    L21:
        this.f = r3.getColumnIndexOrThrow("_id");
        this.a = true;
        notifyDataSetChanged();
    L23:
        return r0;
    L22:
        this.f = -1;
        this.a = false;
        notifyDataSetInvalidated();
        goto L23
    }
}
