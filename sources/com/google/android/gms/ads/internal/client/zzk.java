package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbwj;
import com.google.android.gms.internal.ads.zzbwl;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk extends RemoteCreator {
    private zzbwl zza;

    @VisibleForTesting
    public zzk() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        if ((r0 instanceof zzbv) == false) goto L8;
        return (zzbv) r0;
    L8:
        return new zzbv(r3);
    }

    @Nullable
    public final zzbu zza(Context r11, zzq r12, String r13, zzbrf r14, int r15) {
        zzbep.zza(r11);
        zzbeg r0 = zzbep.zzkI;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L35;
        IObjectWrapper r4 = ObjectWrapper.wrap(r11);     // Catch: RemoteCreator.RemoteCreatorException -> L29 Throwable -> L31
        IBinder r16 = ((zzbv) getRemoteCreatorInstance(r11)).zze(r4, r12, r13, r14, 241806000, r15);     // Catch: RemoteCreator.RemoteCreatorException -> L29 Throwable -> L31
        if (r16 == null) goto L38;
        IInterface r17 = r16.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");     // Catch: RemoteCreator.RemoteCreatorException -> L29 Throwable -> L31
        if ((r17 instanceof zzbu) == false) goto L26;
        zzbu r18 = (zzbu) r17;     // Catch: RemoteCreator.RemoteCreatorException -> L29 Throwable -> L31
    L39:
        return r18;
    L26:
        r18 = new zzbs(r16);     // Catch: RemoteCreator.RemoteCreatorException -> L29 Throwable -> L31
        goto L39
    L38:
        return null;
    L31:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Could not create remote AdManager.", e);
        return null;
    L35:
        IObjectWrapper r5 = ObjectWrapper.wrap(r11);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        IBinder r19 = ((zzbv) com.google.android.gms.ads.internal.util.client.zzq.zzb(r11, "com.google.android.gms.ads.ChimeraAdManagerCreatorImpl", new zzj())).zze(r5, r12, r13, r14, 241806000, r15);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        if (r19 == null) goto L28;
        IInterface r110 = r19.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        if ((r110 instanceof zzbu) == false) goto L11;
        zzbu r111 = (zzbu) r110;     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
    L36:
        return r111;
    L11:
        r111 = new zzbs(r19);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        goto L36
    L28:
        return null;
    L17:
        e = move-exception;
        zzbwl r112 = zzbwj.zza(r11);
        this.zza = r112;
        r112.zzh(e, "AdManagerCreator.newAdManagerByDynamiteLoader");
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return null;
    }
}
