package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc extends zzh implements zze {
    zzc(IBinder r2) {
        super(r2, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final int zza(int r2, String r3, String r4) throws RemoteException {
        Parcel r5 = zzn();
        r5.writeInt(3);
        r5.writeString(r3);
        r5.writeString(r4);
        Parcel r6 = zzo(5, r5);
        int r7 = r6.readInt();
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final int zzc(int r2, String r3, String r4, Bundle r5) throws RemoteException {
        Parcel r0 = zzn();
        r0.writeInt(r2);
        r0.writeString(r3);
        r0.writeString(r4);
        zzj.zzb(r0, r5);
        Parcel r6 = zzo(10, r0);
        int r7 = r6.readInt();
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzd(int r2, String r3, String r4, Bundle r5) throws RemoteException {
        Parcel r6 = zzn();
        r6.writeInt(9);
        r6.writeString(r3);
        r6.writeString(r4);
        zzj.zzb(r6, r5);
        Parcel r7 = zzo(902, r6);
        Bundle r8 = (Bundle) zzj.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zze(int r2, String r3, String r4, Bundle r5) throws RemoteException {
        Parcel r6 = zzn();
        r6.writeInt(9);
        r6.writeString(r3);
        r6.writeString(r4);
        zzj.zzb(r6, r5);
        Parcel r7 = zzo(12, r6);
        Bundle r8 = (Bundle) zzj.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzf(int r1, String r2, String r3, String r4, String r5) throws RemoteException {
        Parcel r6 = zzn();
        r6.writeInt(3);
        r6.writeString(r2);
        r6.writeString(r3);
        r6.writeString(r4);
        r6.writeString(null);
        Parcel r7 = zzo(3, r6);
        Bundle r8 = (Bundle) zzj.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzg(int r1, String r2, String r3, String r4, String r5, Bundle r6) throws RemoteException {
        Parcel r7 = zzn();
        r7.writeInt(r1);
        r7.writeString(r2);
        r7.writeString(r3);
        r7.writeString(r4);
        r7.writeString(null);
        zzj.zzb(r7, r6);
        Parcel r8 = zzo(8, r7);
        Bundle r9 = (Bundle) zzj.zza(r8, Bundle.CREATOR);
        r8.recycle();
        return r9;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzh(int r2, String r3, String r4, String r5, Bundle r6) throws RemoteException {
        Parcel r7 = zzn();
        r7.writeInt(6);
        r7.writeString(r3);
        r7.writeString(r4);
        r7.writeString(r5);
        zzj.zzb(r7, r6);
        Parcel r8 = zzo(9, r7);
        Bundle r9 = (Bundle) zzj.zza(r8, Bundle.CREATOR);
        r8.recycle();
        return r9;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzi(int r2, String r3, String r4, String r5) throws RemoteException {
        Parcel r6 = zzn();
        r6.writeInt(3);
        r6.writeString(r3);
        r6.writeString(r4);
        r6.writeString(r5);
        Parcel r7 = zzo(4, r6);
        Bundle r8 = (Bundle) zzj.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzj(int r2, String r3, String r4, String r5, Bundle r6) throws RemoteException {
        Parcel r0 = zzn();
        r0.writeInt(r2);
        r0.writeString(r3);
        r0.writeString(r4);
        r0.writeString(r5);
        zzj.zzb(r0, r6);
        Parcel r7 = zzo(11, r0);
        Bundle r8 = (Bundle) zzj.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzk(int r2, String r3, String r4, Bundle r5) throws RemoteException {
        Parcel r6 = zzn();
        r6.writeInt(3);
        r6.writeString(r3);
        r6.writeString(r4);
        zzj.zzb(r6, r5);
        Parcel r7 = zzo(2, r6);
        Bundle r8 = (Bundle) zzj.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final Bundle zzl(int r2, String r3, String r4, Bundle r5, Bundle r6) throws RemoteException {
        Parcel r0 = zzn();
        r0.writeInt(r2);
        r0.writeString(r3);
        r0.writeString(r4);
        zzj.zzb(r0, r5);
        zzj.zzb(r0, r6);
        Parcel r7 = zzo(901, r0);
        Bundle r8 = (Bundle) zzj.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.zze
    public final void zzm(int r2, String r3, Bundle r4, zzg r5) throws RemoteException {
        Parcel r6 = zzn();
        r6.writeInt(12);
        r6.writeString(r3);
        zzj.zzb(r6, r4);
        r6.writeStrongBinder(r5);
        zzp(1201, r6);
    }

    @Override // com.google.android.gms.internal.play_billing.zze
    public final int zzq(int r2, String r3, String r4) throws RemoteException {
        Parcel r0 = zzn();
        r0.writeInt(r2);
        r0.writeString(r3);
        r0.writeString(r4);
        Parcel r5 = zzo(1, r0);
        int r6 = r5.readInt();
        r5.recycle();
        return r6;
    }
}
