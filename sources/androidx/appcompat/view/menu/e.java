package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class e extends BaseAdapter {
    f a;
    private int b;
    private boolean c;
    private final boolean d;
    private final LayoutInflater f;
    private final int g;

    public e(f r2, LayoutInflater r3, boolean r4, int r5) {
        this.b = -1;
        this.d = r4;
        this.f = r3;
        this.a = r2;
        this.g = r5;
        a();
    }

    void a() {
        h r0 = this.a.getExpandedItem();
        if (r0 == null) goto L11;
        ArrayList<h> r1 = this.a.getNonActionItems();
        int r2 = r1.size();
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L11;
        if (r1.get(r3) == r0) goto L8;
        r3 = r3 + 1;
        goto L5
    L8:
        this.b = r3;
        return;
    L11:
        this.b = -1;
    }

    public f b() {
        return this.a;
    }

    public h c(int r3) {
        if (this.d == false) goto L5;
        ArrayList<h> r0 = this.a.getNonActionItems();
    L6:
        int r1 = this.b;
        if (r1 < 0) goto L11;
        if (r3 < r1) goto L11;
        r3 = r3 + 1;
    L11:
        return r0.get(r3);
    L5:
        r0 = this.a.getVisibleItems();
        goto L6
    }

    public void d(boolean r1) {
        this.c = r1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.d == false) goto L5;
        ArrayList<h> r0 = this.a.getNonActionItems();
    L6:
        int r1 = this.b;
        int r2 = r0.size();
        if (r1 >= 0) goto L10;
        return r2;
    L10:
        return r2 - 1;
    L5:
        r0 = this.a.getVisibleItems();
        goto L6
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int r1) {
        return c(r1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    public View getView(int r6, View r7, ViewGroup r8) {
        if (r7 != null) goto L5;
        r7 = this.f.inflate(this.g, r8, false);
    L5:
        int r9 = c(r6).getGroupId();
        int r1 = r6 - 1;
        if (r1 < 0) goto L8;
        int r2 = c(r1).getGroupId();
    L9:
        ListMenuItemView r3 = (ListMenuItemView) r7;
        if (this.a.isGroupDividerEnabled() == false) goto L13;
        if (r9 == r2) goto L13;
        boolean r10 = true;
    L14:
        r3.setGroupDividerEnabled(r10);
        m.a r11 = (m.a) r7;
        if (this.c == false) goto L17;
        r3.setForceShowIcon(true);
    L17:
        r11.initialize(c(r6), 0);
        return r7;
    L13:
        r10 = false;
        goto L14
    L8:
        r2 = r9;
        goto L9
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
