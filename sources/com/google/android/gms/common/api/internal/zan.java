package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: loaded from: classes2.dex */
final class zan extends zabw {
    final /* synthetic */ Dialog zaa;
    final /* synthetic */ zao zab;

    zan(zao r1, Dialog r2) {
        this.zab = r1;
        this.zaa = r2;
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    public final void zaa() {
        zap.zag(this.zab.zaa);
        if (this.zaa.isShowing() == false) goto L6;
        this.zaa.dismiss();
        return;
    }
}
