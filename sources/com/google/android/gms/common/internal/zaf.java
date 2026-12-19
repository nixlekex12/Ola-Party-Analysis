package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* JADX INFO: loaded from: classes2.dex */
final class zaf extends zag {
    final /* synthetic */ Intent zaa;
    final /* synthetic */ LifecycleFragment zab;

    zaf(Intent r1, LifecycleFragment r2, int r3) {
        this.zaa = r1;
        this.zab = r2;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void zaa() {
        Intent r0 = this.zaa;
        if (r0 == null) goto L6;
        this.zab.startActivityForResult(r0, 2);
        return;
    }
}
