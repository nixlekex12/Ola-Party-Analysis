package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpd extends zzfpg {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfpd zzb = null;

    static {
        zzb = new zzfpd();
    }

    private zzfpd() {
    }

    public static zzfpd zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfpg
    public final void zzb(boolean r3) {
        Iterator r0 = zzfpe.zza().zzc().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((zzfon) r0.next()).zzg().zzk(r3);
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzfpg
    public final boolean zzc() {
        Iterator r0 = zzfpe.zza().zzb().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        View r1 = ((zzfon) r0.next()).zzf();
        if (r1 == null) goto L4;
        if (r1.hasWindowFocus() == false) goto L4;
        return true;
    L11:
        return false;
    }
}
