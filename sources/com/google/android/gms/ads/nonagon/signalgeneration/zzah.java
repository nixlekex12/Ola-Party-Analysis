package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbvv;
import com.google.android.gms.internal.ads.zzfoe;
import com.google.android.gms.internal.ads.zzgfp;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes2.dex */
final class zzah implements zzgfp {
    final /* synthetic */ zzbvv zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzaj zzc;

    zzah(zzaj r1, zzbvv r2, boolean r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r4) {
        this.zza.zze("Internal error: " + r4.getMessage());     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(@Nonnull Object r6) {
        List r7 = (List) r6;
        zzaj.zzH(this.zzc, r7);     // Catch: RemoteException -> L19
        this.zza.zzf(r7);     // Catch: RemoteException -> L19
        if (zzaj.zzM(this.zzc) == false) goto L6;
    L7:
        Iterator r8 = r7.iterator();     // Catch: RemoteException -> L19
    L8:
        if (r8.hasNext() == false) goto L30;
        Uri r0 = (Uri) r8.next();     // Catch: RemoteException -> L19
        if (this.zzc.zzO(r0) == true) goto L12;
        zzbeg r1 = zzbep.zzhG;     // Catch: RemoteException -> L19
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L8;
        zzfoe r2 = zzaj.zzs(this.zzc);     // Catch: RemoteException -> L19
        String r3 = r0.toString();     // Catch: RemoteException -> L19
    L13:
        r2.zzc(r3, null);     // Catch: RemoteException -> L19
        goto L8
    L12:
        zzaj r4 = this.zzc;     // Catch: RemoteException -> L19
        Uri r5 = zzaj.zzd(r4, r0, zzaj.zzx(r4), "1");     // Catch: RemoteException -> L19
        r2 = zzaj.zzs(this.zzc);     // Catch: RemoteException -> L19
        r3 = r5.toString();     // Catch: RemoteException -> L19
        goto L13
    L30:
        return;
    L6:
        if (this.zzb == true) goto L7;
        return;
    L19:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }
}
