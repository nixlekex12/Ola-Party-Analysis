package com.yy.hiyo.wallet.prop.common.pannel;

import androidx.annotation.NonNull;
import com.yy.base.utils.p1;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b0 extends androidx.recyclerview.widget.h.b {
    private final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> a;
    private final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> b;

    public b0(@NonNull List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r1, @NonNull List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areContentsTheSame(int r4, int r5) {
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = this.b;
        if (r0 != null) goto L9;
        if (this.a != null) goto L9;
        return true;
    L9:
        if (r0 == null) goto L33;
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r1 = this.a;
        if (r1 == null) goto L33;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r6 = r1.get(r4);
        com.yy.hiyo.wallet.base.revenue.gift.param.b r7 = this.b.get(r5);
        if (r6.e() == r7.e()) goto L17;
        return false;
    L17:
        if (r6.getIndex() == r7.getIndex()) goto L20;
        return false;
    L20:
        if (r6.c().sex == r7.c().sex) goto L23;
        return false;
    L23:
        if (p1.k(r6.c().avatar, r7.c().avatar) == true) goto L26;
        return false;
    L26:
        if (r6.g() == r7.g()) goto L29;
        return false;
    L29:
        if (r6.f() == r7.f()) goto L32;
        return false;
    L32:
        return p1.k(r6.c().avatar3d, r7.c().avatar3d);
    L33:
        return false;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areItemsTheSame(int r8, int r9) {
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = this.b;
        if (r0 != null) goto L8;
        if (this.a != null) goto L8;
        return true;
    L8:
        if (r0 == null) goto L24;
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r1 = this.a;
        if (r1 == null) goto L24;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r10 = r1.get(r8);
        com.yy.hiyo.wallet.base.revenue.gift.param.b r11 = this.b.get(r9);
        if (r10 != r11) goto L16;
        return true;
    L16:
        if (r10.c().uid == r11.c().uid) goto L18;
    L22:
        return false;
    L18:
        if (r10.g() != r11.g()) goto L22;
        if (r10.f() != r11.f()) goto L22;
        return true;
    L24:
        return false;
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getNewListSize() {
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = this.b;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getOldListSize() {
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }
}
