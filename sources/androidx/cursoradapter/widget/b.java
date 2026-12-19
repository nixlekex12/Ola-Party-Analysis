package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: loaded from: classes.dex */
class b extends Filter {
    a a;

    interface a {
        void a(Cursor r1);

        Cursor b();

        Cursor c(CharSequence r1);

        CharSequence convertToString(Cursor r1);
    }

    b(a r1) {
        this.a = r1;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object r2) {
        return this.a.convertToString((Cursor) r2);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence r3) {
        Cursor r4 = this.a.c(r3);
        Filter.FilterResults r0 = new Filter.FilterResults();
        if (r4 == null) goto L5;
        r0.count = r4.getCount();
    L6:
        r0.values = r4;
        return r0;
    L5:
        r0.count = 0;
        r4 = null;
        goto L6
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence r1, Filter.FilterResults r2) {
        Cursor r3 = this.a.b();
        Object r4 = r2.values;
        if (r4 == null) goto L7;
        if (r4 == r3) goto L8;
        this.a.a((Cursor) r4);
        return;
    L8:
        return;
    }
}
