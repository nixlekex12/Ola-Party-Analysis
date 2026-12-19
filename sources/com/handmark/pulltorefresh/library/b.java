package com.handmark.pulltorefresh.library;

import android.graphics.drawable.Drawable;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class b implements a {
    private final HashSet<com.handmark.pulltorefresh.library.internal.d> a;

    b() {
        this.a = new HashSet();
    }

    public void a(com.handmark.pulltorefresh.library.internal.d r2) {
        if (r2 == null) goto L5;
        this.a.add(r2);
        return;
    }

    @Override // com.handmark.pulltorefresh.library.a
    @Deprecated
    public void setLastUpdatedLabel(CharSequence r3) {
        Iterator<com.handmark.pulltorefresh.library.internal.d> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setLastUpdatedLabel(r3);
        goto L4
    }

    @Override // com.handmark.pulltorefresh.library.a
    @Deprecated
    public void setLoadingDrawable(Drawable r3) {
        Iterator<com.handmark.pulltorefresh.library.internal.d> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setLoadingDrawable(r3);
        goto L4
    }

    @Override // com.handmark.pulltorefresh.library.a
    @Deprecated
    public void setPullLabel(CharSequence r3) {
        Iterator<com.handmark.pulltorefresh.library.internal.d> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setPullLabel(r3);
        goto L4
    }

    @Override // com.handmark.pulltorefresh.library.a
    @Deprecated
    public void setRefreshingLabel(CharSequence r3) {
        Iterator<com.handmark.pulltorefresh.library.internal.d> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setRefreshingLabel(r3);
        goto L4
    }

    @Override // com.handmark.pulltorefresh.library.a
    @Deprecated
    public void setReleaseLabel(CharSequence r3) {
        Iterator<com.handmark.pulltorefresh.library.internal.d> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setReleaseLabel(r3);
        goto L4
    }
}
