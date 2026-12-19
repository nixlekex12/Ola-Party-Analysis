package com.facebook.ads.redexgen.X;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class QL extends ContentObserver {
    public final QS A00;

    public QL(Handler r1, QS r2) {
        super(r1);
        this.A00 = r2;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r2) {
        this.A00.A0a();
    }
}
