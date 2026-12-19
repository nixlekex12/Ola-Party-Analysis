package com.google.android.gms.ads.internal;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
final class zzo implements View.OnTouchListener {
    final /* synthetic */ zzt zza;

    zzo(zzt r1) {
        this.zza = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r2, MotionEvent r3) {
        zzt r4 = this.zza;
        if (zzt.zzf(r4) == null) goto L7;
        zzt.zzf(r4).zzd(r3);
        return false;
    L7:
        return false;
    }
}
