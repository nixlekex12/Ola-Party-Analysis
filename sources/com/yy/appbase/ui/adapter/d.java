package com.yy.appbase.ui.adapter;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import me.drakeet.multitype.f;

/* JADX INFO: loaded from: classes5.dex */
public class d extends f {
    public d() {
        super(new CopyOnWriteArrayList());
    }

    public d(@NonNull List<?> r1) {
        super(r1);
    }

    public void A(List<?> r3) {
        if (s() != null) goto L5;
    L6:
        y(new CopyOnWriteArrayList());
    L7:
        List<?> r0 = s();
        r0.clear();
        if (r3 == null) goto L10;
        r0.addAll(r3);
    L10:
        notifyDataSetChanged();
        return;
    L5:
        if (s() != Collections.emptyList()) goto L7;
        goto L6
    }

    public void z(List<?> r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (s() != null) goto L7;
    L8:
        y(new CopyOnWriteArrayList());
    L9:
        List<?> r0 = s();
        int r1 = r0.size();
        int r2 = r4.size();
        r0.addAll(r4);
        notifyItemRangeInserted(r1, r2);
        return;
    L7:
        if (s() != Collections.emptyList()) goto L9;
        goto L8
    }
}
