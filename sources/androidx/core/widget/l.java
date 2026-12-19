package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class l extends a {
    private final ListView t;

    public l(@NonNull ListView r1) {
        super(r1);
        this.t = r1;
    }

    @Override // androidx.core.widget.a
    public boolean a(int r1) {
        return false;
    }

    @Override // androidx.core.widget.a
    public boolean b(int r8) {
        ListView r0 = this.t;
        int r1 = r0.getCount();
        if (r1 != 0) goto L5;
        return false;
    L5:
        int r3 = r0.getChildCount();
        int r4 = r0.getFirstVisiblePosition();
        int r5 = r4 + r3;
        if (r8 <= 0) goto L11;
        if (r5 >= r1) goto L9;
    L16:
        return true;
    L9:
        if (r0.getChildAt(r3 - 1).getBottom() > r0.getHeight()) goto L16;
        return false;
    L11:
        if (r8 >= 0) goto L17;
        if (r4 > 0) goto L16;
        if (r0.getChildAt(0).getTop() < 0) goto L16;
        return false;
    L17:
        return false;
    }

    @Override // androidx.core.widget.a
    public void j(int r1, int r2) {
        m.b(this.t, r2);
    }
}
