package com.yy.hiyo.wallet.base.revenue.gift.event;

import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes9.dex */
public class h implements f {
    public h() {
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.f
    public void a(com.yy.hiyo.wallet.base.revenue.prop.e r3) {
        Object[] r0 = new Object[1];
        if (r3 != null) goto L5;
        Object r4 = "null";
    L6:
        r0[0] = r4;
        m.l("SimpleGiftLifecycle", "onStart %s", r0);
        return;
    L5:
        r4 = Integer.valueOf(r3.hashCode());
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.f
    public void b(com.yy.hiyo.wallet.base.revenue.prop.e r3) {
        Object[] r0 = new Object[1];
        if (r3 != null) goto L5;
        Object r4 = "null";
    L6:
        r0[0] = r4;
        m.l("SimpleGiftLifecycle", "onDestroy %s", r0);
        return;
    L5:
        r4 = Integer.valueOf(r3.hashCode());
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.f
    public void c(com.yy.hiyo.wallet.base.revenue.prop.e r3) {
        Object[] r0 = new Object[1];
        if (r3 != null) goto L5;
        Object r4 = "null";
    L6:
        r0[0] = r4;
        m.l("SimpleGiftLifecycle", "onCreate %s", r0);
        return;
    L5:
        r4 = Integer.valueOf(r3.hashCode());
        goto L6
    }
}
