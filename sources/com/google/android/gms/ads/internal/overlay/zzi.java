package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzchd;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zzi {
    public final int zza;
    public final ViewGroup.LayoutParams zzb;
    public final ViewGroup zzc;
    public final Context zzd;

    public zzi(zzchd r3) throws zzg {
        this.zzb = r3.getLayoutParams();
        ViewParent r0 = r3.getParent();
        this.zzd = r3.zzE();
        if (r0 == null) goto L9;
        if ((r0 instanceof ViewGroup) == false) goto L9;
        ViewGroup r1 = (ViewGroup) r0;
        this.zzc = r1;
        this.zza = r1.indexOfChild(r3.zzF());
        r1.removeView(r3.zzF());
        r3.zzaq(true);
        return;
    L9:
        throw new zzg("Could not get the parent of the WebView for an overlay.");
    }
}
