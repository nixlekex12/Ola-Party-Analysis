package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEvent;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbrb extends zzbre {
    private static final zzbti zza = null;

    static {
        zza = new zzbti();
    }

    public zzbrb() {
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final zzbri zzb(String r5) throws RemoteException {
        Class<?> r1 = Class.forName(r5, false, zzbrb.class.getClassLoader());     // Catch: Throwable -> L11
        if (MediationAdapter.class.isAssignableFrom(r1) == false) goto L7;
        return new zzbsg((MediationAdapter) r1.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
    L7:
        if (Adapter.class.isAssignableFrom(r1) == true) goto L26;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not instantiate mediation adapter: " + r5 + " (not a valid adapter).");     // Catch: Throwable -> L11
        throw new RemoteException();     // Catch: Throwable -> L11
    L26:
        return new zzbsg((Adapter) r1.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
    L11:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Reflection failed, retrying using direct instantiation");     // Catch: Throwable -> L18
        if ("com.google.ads.mediation.admob.AdMobAdapter".equals(r5) == false) goto L15;
        zzbsg r2 = new zzbsg(new AdMobAdapter());     // Catch: Throwable -> L18
    L23:
        return r2;
    L15:
        if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(r5) == false) goto L21;
        r2 = new zzbsg(new CustomEventAdapter());     // Catch: Throwable -> L18
    L21:
        throw new RemoteException();
    L18:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not instantiate mediation adapter: " + r5 + ". ", th);
        goto L21
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final zzbte zzc(String r3) throws RemoteException {
        return new zzbtr((RtbAdapter) Class.forName(r3, false, zzbti.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
    L5:
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final boolean zzd(String r4) throws RemoteException {
        return Adapter.class.isAssignableFrom(Class.forName(r4, false, zzbrb.class.getClassLoader()));
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not load custom event implementation class as Adapter: " + r4 + ", assuming old custom event implementation.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final boolean zze(String r4) throws RemoteException {
        return CustomEvent.class.isAssignableFrom(Class.forName(r4, false, zzbrb.class.getClassLoader()));
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not load custom event implementation class: " + r4 + ", trying Adapter implementation class.");
        return false;
    }
}
