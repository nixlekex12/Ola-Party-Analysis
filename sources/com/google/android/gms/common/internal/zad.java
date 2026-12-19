package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
final class zad extends zag {
    final /* synthetic */ Intent zaa;
    final /* synthetic */ Activity zab;
    final /* synthetic */ int zac;

    zad(Intent r1, Activity r2, int r3) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void zaa() {
        Intent r0 = this.zaa;
        if (r0 == null) goto L6;
        this.zab.startActivityForResult(r0, this.zac);
        return;
    }
}
