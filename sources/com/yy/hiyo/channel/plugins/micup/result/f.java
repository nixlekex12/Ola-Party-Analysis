package com.yy.hiyo.channel.plugins.micup.result;

import androidx.annotation.NonNull;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class f extends androidx.recyclerview.widget.h.b {
    private final List<com.yy.hiyo.channel.plugins.micup.bean.d> a;
    private final List<com.yy.hiyo.channel.plugins.micup.bean.d> b;

    public f(@NonNull List<com.yy.hiyo.channel.plugins.micup.bean.d> r1, @NonNull List<com.yy.hiyo.channel.plugins.micup.bean.d> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areContentsTheSame(int r4, int r5) {
        com.yy.hiyo.channel.plugins.micup.bean.d r6 = this.a.get(r4);
        com.yy.hiyo.channel.plugins.micup.bean.d r7 = this.b.get(r5);
        if (p1.k(r6.c, r7.c) == true) goto L6;
        return false;
    L6:
        if (p1.k(r6.d, r7.d) == true) goto L9;
        return false;
    L9:
        if (r6.e == r7.e) goto L12;
        return false;
    L12:
        if (r6.f == r7.f) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areItemsTheSame(int r4, int r5) {
        com.yy.hiyo.channel.plugins.micup.bean.d r6 = this.a.get(r4);
        com.yy.hiyo.channel.plugins.micup.bean.d r7 = this.b.get(r5);
        if (r6.a != r7.a) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getNewListSize() {
        if (r.f(this.b) == false) goto L6;
        return 0;
    L6:
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getOldListSize() {
        if (r.f(this.a) == false) goto L6;
        return 0;
    L6:
        return this.a.size();
    }
}
