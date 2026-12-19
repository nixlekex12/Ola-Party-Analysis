package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.zzau;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzh extends RelativeLayout {

    @VisibleForTesting
    final zzau zza;

    @VisibleForTesting
    boolean zzb;

    public zzh(Context r2, String r3, String r4, String r5) {
        super(r2);
        zzau r0 = new zzau(r2, r3);
        this.zza = r0;
        r0.zzo(r4);
        r0.zzn(r5);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r2) {
        if (this.zzb == true) goto L7;
        this.zza.zzm(r2);
        return false;
    L7:
        return false;
    }
}
