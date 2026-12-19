package com.yy.hiyo.user.profile.widget.oftenplaylayout;

import androidx.recyclerview.widget.GridLayoutManager;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends GridLayoutManager.b {
    final /* synthetic */ OftenPlayLayout a;

    f(OftenPlayLayout r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.b
    public int getSpanSize(int r3) {
        if (r3 == (OftenPlayLayout.gc(this.a).getItemCount() - 1)) goto L5;
        return 1;
    L5:
        return OftenPlayLayout.hc(this.a);
    }
}
