package com.google.android.gms.ads.internal.client;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzbhk;
import com.google.android.gms.internal.ads.zzbit;
import com.google.android.gms.internal.ads.zzbiw;
import com.google.android.gms.internal.ads.zzbiz;
import com.google.android.gms.internal.ads.zzbjc;
import com.google.android.gms.internal.ads.zzbjg;
import com.google.android.gms.internal.ads.zzbjj;
import com.google.android.gms.internal.ads.zzbnz;
import com.google.android.gms.internal.ads.zzboi;

/* JADX INFO: loaded from: classes2.dex */
public interface zzbq extends IInterface {
    zzbn zze() throws RemoteException;

    void zzf(zzbit r1) throws RemoteException;

    void zzg(zzbiw r1) throws RemoteException;

    void zzh(String r1, zzbjc r2, @Nullable zzbiz r3) throws RemoteException;

    void zzi(zzboi r1) throws RemoteException;

    void zzj(zzbjg r1, zzq r2) throws RemoteException;

    void zzk(zzbjj r1) throws RemoteException;

    void zzl(zzbh r1) throws RemoteException;

    void zzm(AdManagerAdViewOptions r1) throws RemoteException;

    void zzn(zzbnz r1) throws RemoteException;

    void zzo(zzbhk r1) throws RemoteException;

    void zzp(PublisherAdViewOptions r1) throws RemoteException;

    void zzq(zzcf r1) throws RemoteException;
}
