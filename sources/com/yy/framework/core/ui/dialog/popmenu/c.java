package com.yy.framework.core.ui.dialog.popmenu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class c extends BaseAdapter {
    private Context a;
    private String[] b;
    private int[] c;

    public c(Context r1, String[] r2, int[] r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int r2) {
        return this.b[r2];
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    public View getView(int r3, View r4, ViewGroup r5) {
        if (r4 != null) goto L4;
        r4 = LayoutInflater.from(this.a).inflate(R.layout.layout_items_view, r5, false);
    L4:
        TextView r6 = (TextView) r4.findViewById(R.id.textview);
        r6.setText(this.b[r3]);
        int[] r0 = this.c;
        if (r0 == null) goto L10;
        if (r3 < 0) goto L10;
        if (r3 >= r0.length) goto L10;
        r6.setTextColor(r0[r3]);
    L10:
        return r4;
    }
}
