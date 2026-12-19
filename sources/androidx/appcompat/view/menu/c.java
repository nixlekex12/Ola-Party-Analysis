package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
abstract class c {
    final Context a;
    private androidx.collection.h<androidx.core.internal.view.b, MenuItem> b;
    private androidx.collection.h<androidx.core.internal.view.c, SubMenu> c;

    c(Context r1) {
        this.a = r1;
    }

    final MenuItem c(MenuItem r3) {
        if ((r3 instanceof androidx.core.internal.view.b) == false) goto L11;
        androidx.core.internal.view.b r0 = (androidx.core.internal.view.b) r3;
        if (this.b != null) goto L7;
        this.b = new androidx.collection.h();
    L7:
        MenuItem r4 = this.b.get(r3);
        if (r4 != null) goto L12;
        i r5 = new i(this.a, r0);
        this.b.put(r0, r5);
        return r5;
    L12:
        return r4;
    L11:
        return r3;
    }

    final SubMenu d(SubMenu r3) {
        if ((r3 instanceof androidx.core.internal.view.c) == false) goto L11;
        androidx.core.internal.view.c r4 = (androidx.core.internal.view.c) r3;
        if (this.c != null) goto L7;
        this.c = new androidx.collection.h();
    L7:
        SubMenu r0 = this.c.get(r4);
        if (r0 != null) goto L12;
        r r1 = new r(this.a, r4);
        this.c.put(r4, r1);
        return r1;
    L12:
        return r0;
    L11:
        return r3;
    }

    final void e() {
        androidx.collection.h<androidx.core.internal.view.b, MenuItem> r0 = this.b;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        androidx.collection.h<androidx.core.internal.view.c, SubMenu> r1 = this.c;
        if (r1 == null) goto L9;
        r1.clear();
        return;
    }

    final void f(int r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.b.size()) goto L12;
        if (this.b.l(r0).getGroupId() != r3) goto L11;
        this.b.n(r0);
        r0 = r0 - 1;
    L11:
        r0 = r0 + 1;
        goto L7
    }

    final void g(int r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.b.size()) goto L15;
        if (this.b.l(r0).getItemId() == r3) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        this.b.n(r0);
        return;
    }
}
