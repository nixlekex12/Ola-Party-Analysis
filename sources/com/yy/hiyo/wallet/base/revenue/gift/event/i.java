package com.yy.hiyo.wallet.base.revenue.gift.event;

import androidx.annotation.NonNull;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes9.dex */
public class i implements g {
    public i() {
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.g
    public void a(com.yy.hiyo.wallet.base.revenue.prop.e r3) {
        Object[] r0 = new Object[1];
        if (r3 != null) goto L5;
        Object r4 = "null";
    L6:
        r0[0] = r4;
        m.l("SimpleGiftListener", "onComboShow %s", r0);
        return;
    L5:
        r4 = Integer.valueOf(r3.hashCode());
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.g
    public void b(com.yy.hiyo.wallet.base.revenue.prop.e r3) {
        Object[] r0 = new Object[1];
        if (r3 != null) goto L5;
        Object r4 = "null";
    L6:
        r0[0] = r4;
        m.l("SimpleGiftListener", "onComboHide %s", r0);
        return;
    L5:
        r4 = Integer.valueOf(r3.hashCode());
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.g
    public void c(com.yy.hiyo.wallet.base.revenue.prop.e r3) {
        Object[] r0 = new Object[1];
        if (r3 != null) goto L5;
        Object r4 = "null";
    L6:
        r0[0] = r4;
        m.l("SimpleGiftListener", "onGiftPanelHidden %s", r0);
        return;
    L5:
        r4 = Integer.valueOf(r3.hashCode());
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.g
    public void d(com.yy.hiyo.wallet.base.revenue.prop.e r3) {
        Object[] r0 = new Object[1];
        if (r3 != null) goto L5;
        Object r4 = "null";
    L6:
        r0[0] = r4;
        m.l("SimpleGiftListener", "onGiftPanelShown %s", r0);
        return;
    L5:
        r4 = Integer.valueOf(r3.hashCode());
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.g
    public void e(com.yy.hiyo.wallet.base.revenue.prop.e r3, @NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r4) {
        Object[] r0 = new Object[2];
        if (r3 != null) goto L5;
        Object r5 = "null";
    L6:
        r0[0] = r5;
        Object r6 = r4;
        if (com.yy.base.g.f == true) goto L10;
        r6 = Integer.valueOf(r4.hashCode());
    L10:
        r0[1] = r6;
        m.l("SimpleGiftListener", "onGiftBroadcast %s, GiftBroResult: %s", r0);
        return;
    L5:
        r5 = Integer.valueOf(r3.hashCode());
        goto L6
    }
}
