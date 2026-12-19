package com.google.android.gms.common.internal;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes2.dex */
final class zae extends zag {
    final /* synthetic */ Intent zaa;
    final /* synthetic */ Fragment zab;
    final /* synthetic */ int zac;

    zae(Intent r1, Fragment r2, int r3) {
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
