package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter;

import android.database.Cursor;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.a0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h<VH extends RecyclerView.a0> extends RecyclerView.Adapter<VH> {
    private Cursor i;
    private int j;
    protected int k;

    h(Cursor r2) {
        setHasStableIds(true);
        v(r2);
    }

    private void r(int r4) {
        int r0 = this.k;
        if (r0 != 2) goto L5;
        int r2 = r4 - 1;
    L6:
        if (r0 != 2) goto L10;
        if (r4 != 0) goto L10;
        return;
    L10:
        if (this.i.moveToPosition(r2) == false) goto L13;
        return;
    L13:
        throw new IllegalStateException("Could not move cursor to position " + r4 + " when trying to get an item id");
    L5:
        r2 = r4;
        goto L6
    }

    private boolean t(Cursor r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.isClosed() == true) goto L6;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (t(this.i) == true) goto L5;
        return 0;
    L5:
        if (this.k != 2) goto L9;
        return this.i.getCount() + 1;
    L9:
        return this.i.getCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        if (t(this.i) == false) goto L12;
        r(r3);
        if (this.k != 2) goto L10;
        if (r3 != 0) goto L10;
        return r3;
    L10:
        return this.i.getLong(this.j);
    L12:
        throw new IllegalStateException("Cannot lookup item id when cursor is in invalid state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r3) {
        if (this.k != 2) goto L7;
        if (r3 != 0) goto L7;
        return 3;
    L7:
        r(r3);
        return s(r3, this.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH r1, int r2) {
        r(r2);
        u(r1, this.i);
    }

    protected abstract int s(int r1, Cursor r2);

    protected abstract void u(VH r1, Cursor r2);

    public void v(Cursor r2) {
        if (r2 != this.i) goto L5;
        return;
    L5:
        if (r2 == null) goto L7;
        this.i = r2;
        this.j = r2.getColumnIndexOrThrow("_id");
        notifyDataSetChanged();
        return;
    L7:
        notifyItemRangeRemoved(0, getItemCount());
        this.i = null;
        this.j = -1;
    }
}
